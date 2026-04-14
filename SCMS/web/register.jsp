<form>
    <select name="program" onchange="updateRole(this.value)">
        <option value="program1">Program 1</option>
        <option value="program2">Program 2</option>
        <option value="program3">Program 3</option>
    </select>
    <input type="hidden" name="role" id="role" value="" />
    <button type="submit">Submit</button>
</form>

<script>
function updateRole(program) {
    // Logic to set the role based on the selected program
    var role = '';
    switch (program) {
        case 'program1':
            role = 'Role 1';
            break;
        case 'program2':
            role = 'Role 2';
            break;
        case 'program3':
            role = 'Role 3';
            break;
    }
    document.getElementById('role').value = role;
}
</script>
