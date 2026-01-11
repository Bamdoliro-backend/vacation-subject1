public class Main {
    public static void main(String[] args) {

        // TODO-1 할 일 목록 생성
        TodoList todoList = new TodoList();

        // TODO-2 할 일 생성
        Todo t1 = new Todo("자바 공부하기");
        Todo t2 = new Todo("운동하기");
        Todo t3 = new Todo("게임하기");

        // 내용이 비어 있는 할 일 생성
        // "할 일 내용은 비어 있을 수 없습니다." 출력 후 생성되지 않음
        Todo t4 = new Todo("");

        // TODO-3 할 일 추가
        todoList.addTodo(t1);
        todoList.addTodo(t2);

        // TODO-4 중복 할 일 추가
        // "이미 존재하는 할일입니다." 출력 후 생성되지 않음
        todoList.addTodo(t1);

        // TODO-5 할 일 완료
        // "자바 공부하기"가 완료되었다는 메시지와 함께 자바 공부하기가 완료 처리 됨
        todoList.completeTodo("자바 공부하기");

        // TODO-6 할 일 목록 출력
        // 완료되지 않은 할 일 → 완료된 할 일 순으로 출력
        todoList.printTodos();

        // TODO-7 특정 할 일 상태 조회
        // 할일 + 완료되었습니다 또는 완료되지않았습니다 출력
        t1.printStatus();
        t2.printStatus();

        // TODO-8 존재하지 않는 할 일 삭제
        // "게임하기" 삭제 시도 → 없는 할 일은 삭제할 수 없습니다 출력
        todoList.removeTodo(t3);

        // TODO-9 할 일 삭제
        // "운동하기" 삭제
        todoList.removeTodo(t2);

        // TODO-10 삭제 후 목록 출력
        todoList.printTodos();
    }
}
