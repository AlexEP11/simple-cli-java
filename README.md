# CLI Installation Guide (Windows)

This guide explains how to install the CLI from a GitHub release using a `.zip` package that includes a `.bat` launcher.

---

## Package Contents

After downloading and extracting the release, you will see:

```bash
yan.bat
yan.jar
```

> You should always run the CLI using `yan`, not `java -jar`.

---

## 1. Download the Release

1. Go to the [Releases](https://github.com/AlexEP11/simple-cli-java/releases) section
2. Download:

    ```
    yan-cli.zip
    ```

---

## 2. Extract Files

Extract the contents into:

```bash
C:\tools\yan
```

Result:

```bash
C:\tools\yan\yan.bat
C:\tools\yan\yan.jar
```

---

## 3. Add to PATH

1. Press `Win + S` → search for `environment variables`
2. Open **Edit the system environment variables**
3. Click **Environment Variables**
4. Under **System variables**, select `Path` → Edit
5. Add:

```bash
C:\tools\yan
```

6. Save changes

---

## 4. Verify Installation

Open a new terminal and run:

```bash
yan --help
```

If installed correctly, you should see the CLI help output.

---

## Requirements

- Java must be installed (Java 17+ recommended)

Check with:

```bash
java -version
```

---

## Common Issues

### `'yan' is not recognized`

- Make sure `C:\tools\yan` is in your `PATH`
- Restart your terminal

---

### Java not found

If you see an error related to Java:

- Install Java
- Ensure `java` is available in your `PATH`

---

## Notes

- The `.bat` file acts as a wrapper for the `.jar`
- Do not rename or separate the files
- Both files must stay in the same directory

---

## Example Usage

```bash
yan organize C:\Users\YourUser\Downloads
```
