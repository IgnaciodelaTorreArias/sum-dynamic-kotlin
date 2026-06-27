#[unsafe(no_mangle)]                // evita que el compilador cambie el nombre del símbolo
pub extern "C" fn sum(a: i32, b: i32) -> i32 {
    a + b
}