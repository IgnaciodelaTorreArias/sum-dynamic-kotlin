program.c is a simple C code that calls the sum function.
program.c is meant to be implicitly linked with the following commands:

```bash
RUSTFLAGS="-C linker=clang-20 -C link-arg=--target=x86_64-linux-gnu -C link-arg=-fuse-ld=lld-20" cargo build --release --target x86_64-unknown-linux-gnu;
clang-20 -fuse-ld=lld-20 ./program.c -o program -Ltarget/x86_64-unknown-linux-gnu/release/ -lfunction -Wl,-rpath,'$ORIGIN';
cp ./target/x86_64-unknown-linux-gnu/release/libfunction.so .;
```

```powershell
cargo build --release --target x86_64-pc-windows-msvc;
cl .\program.c /Fe:program.exe /link /LIBPATH:".\target\x86_64-pc-windows-msvc\release" function.dll.lib;
Copy-Item .\target\x86_64-pc-windows-msvc\release\function.dll .;
```
