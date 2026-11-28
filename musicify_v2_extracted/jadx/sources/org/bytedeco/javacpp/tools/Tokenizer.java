package org.bytedeco.javacpp.tools;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Tokenizer implements Closeable {
    StringBuilder buffer;
    File file;
    int lastChar;
    int lineNumber;
    String lineSeparator;
    Reader reader;
    String text;

    public Tokenizer(Reader reader, File file, int i10) {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.reader = reader;
        this.file = file;
        this.lineNumber = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.reader.close();
    }

    public void filterLines(String[] strArr, boolean z10) throws IOException {
        int i10;
        String line;
        if (strArr == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Reader reader = this.reader;
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(this.reader);
        while (true) {
            String line2 = bufferedReader.readLine();
            if (line2 == null) {
                this.reader.close();
                this.reader = new StringReader(sb2.toString());
                return;
            }
            int i11 = 0;
            while (i11 < strArr.length && !line2.matches(strArr[i11])) {
                i11 += 2;
            }
            if (i11 < strArr.length) {
                if (!z10) {
                    sb2.append(line2.concat("\n"));
                }
                do {
                    i10 = i11 + 1;
                    if (i10 >= strArr.length || (line = bufferedReader.readLine()) == null) {
                        break;
                    } else if (!z10) {
                        sb2.append(line.concat("\n"));
                    }
                } while (!line.matches(strArr[i10]));
            } else if (z10) {
                sb2.append(line2.concat("\n"));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:198:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:201:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    public Token nextToken() throws IOException {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        Token token = new Token();
        int i14 = readChar();
        int i15 = 0;
        this.buffer.setLength(0);
        int i16 = -1;
        if (Character.isWhitespace(i14)) {
            this.buffer.append((char) i14);
            while (true) {
                i14 = readChar();
                if (i14 == -1 || !Character.isWhitespace(i14)) {
                    break;
                }
                this.buffer.append((char) i14);
            }
        }
        token.file = this.file;
        token.text = this.text;
        token.lineNumber = this.lineNumber;
        token.spacing = this.buffer.toString();
        this.buffer.setLength(0);
        if (Character.isLetter(i14) || i14 == 95) {
            token.type = 5;
            this.buffer.append((char) i14);
            while (true) {
                i10 = readChar();
                if (i10 == -1 || !(Character.isDigit(i10) || Character.isLetter(i10) || i10 == 95)) {
                    break;
                }
                this.buffer.append((char) i10);
            }
            token.value = this.buffer.toString();
            this.lastChar = i10;
            return token;
        }
        char c10 = 3;
        int i17 = 43;
        if (Character.isDigit(i14) || i14 == 46 || i14 == 45 || i14 == 43) {
            if (i14 == 46) {
                int i18 = readChar();
                if (i18 == 46) {
                    int i19 = readChar();
                    if (i19 == 46) {
                        token.type = 6;
                        token.value = "...";
                        return token;
                    }
                    this.lastChar = i19;
                } else {
                    this.lastChar = i18;
                }
            } else if (i14 == 45) {
                int i20 = readChar();
                if (i20 == 62) {
                    token.type = 6;
                    token.value = "->";
                    return token;
                }
                this.lastChar = i20;
            }
            token.type = i14 == 46 ? 2 : 1;
            this.buffer.append((char) i14);
            int i21 = 0;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            while (true) {
                i11 = readChar();
                char c11 = c10;
                if (i11 == i16 || !(Character.isDigit(i11) || i11 == 46 || i11 == 45 || i11 == i17 || ((i11 >= 97 && i11 <= 102) || i11 == 105 || i11 == 108 || i11 == 117 || i11 == 120 || ((i11 >= 65 && i11 <= 70) || i11 == 73 || i11 == 76 || i11 == 85 || i11 == 88)))) {
                    break;
                }
                if (i11 == 46) {
                    token.type = 2;
                } else if (i11 == 69) {
                    z12 = true;
                } else if (i11 == 76) {
                    z13 = true;
                } else if (i11 == 85) {
                    z14 = true;
                } else if (i11 == 88) {
                    z15 = true;
                } else if (i11 == 101) {
                    z12 = true;
                } else if (i11 == 108) {
                    z13 = true;
                } else if (i11 == 117) {
                    z14 = true;
                } else if (i11 == 120) {
                    z15 = true;
                }
                if (i11 != 108 && i11 != 76 && i11 != 117 && i11 != 85) {
                    this.buffer.append((char) i11);
                }
                i21 = i11;
                c10 = c11;
                i16 = -1;
                i17 = 43;
            }
            if (!z15 && (z12 || i21 == 102 || i21 == 70)) {
                token.type = 2;
            }
            if (token.type != 1 || z13) {
                z10 = false;
            } else {
                try {
                    long jLongValue = Long.decode(this.buffer.toString()).longValue();
                    long j10 = jLongValue >> 16;
                    boolean z16 = j10 == 0 || j10 == -1;
                    long j11 = jLongValue >> 32;
                    z13 = (j11 == 0 || j11 == -1) ? false : true;
                    z10 = z16;
                } catch (NumberFormatException unused) {
                    if (this.buffer.length() >= 16) {
                        z13 = true;
                    }
                    z10 = false;
                }
            }
            if (this.buffer.toString().endsWith("i64")) {
                StringBuilder sb2 = this.buffer;
                sb2.setLength(sb2.length() - 3);
                z11 = true;
            } else {
                z11 = z13;
            }
            if (token.type == 1 && (z11 || (z14 && !z15 && !z10))) {
                this.buffer.append('L');
            }
            token.value = this.buffer.toString();
            this.lastChar = i11;
            return token;
        }
        if (i14 == 39) {
            token.type = 1;
            int i22 = readChar();
            if (i22 == 92) {
                i22 = readChar();
                if (i22 == 120) {
                    this.buffer.append('0');
                } else {
                    this.buffer.append('\'');
                    this.buffer.append('\\');
                }
                this.buffer.append((char) i22);
                while (true) {
                    i13 = readChar();
                    if (i13 == -1 || i13 == 39) {
                        break;
                    }
                    this.buffer.append((char) i13);
                    if (i13 == 92) {
                        this.buffer.append((char) readChar());
                    }
                }
                if (i15 != 0) {
                    this.buffer.append('\'');
                }
                token.value = this.buffer.toString();
                return token;
            }
            this.buffer.append('\'');
            i15 = 1;
            this.buffer.append((char) i22);
            while (true) {
                i13 = readChar();
                if (i13 == -1) {
                    break;
                }
                break;
                break;
            }
            if (i15 != 0) {
                this.buffer.append('\'');
            }
            token.value = this.buffer.toString();
            return token;
        }
        if (i14 == 34) {
            token.type = 3;
            this.buffer.append('\"');
            while (true) {
                int i23 = readChar();
                if (i23 == -1 || i23 == 34) {
                    break;
                }
                this.buffer.append((char) i23);
                if (i23 == 92) {
                    this.buffer.append((char) readChar());
                }
            }
            this.buffer.append('\"');
            token.value = this.buffer.toString();
            return token;
        }
        if (i14 == 47) {
            int i24 = readChar();
            if (i24 == 47) {
                token.type = 4;
                StringBuilder sb3 = this.buffer;
                sb3.append('/');
                sb3.append('/');
                while (true) {
                    i12 = readChar();
                    if (i12 == -1 || (i15 != 92 && i12 == 10)) {
                        break;
                    }
                    this.buffer.append((char) i12);
                    i15 = i12;
                }
                token.value = this.buffer.toString();
                this.lastChar = i12;
                return token;
            }
            if (i24 != 42) {
                this.lastChar = i24;
                token.type = 47;
                return token;
            }
            token.type = 4;
            StringBuilder sb4 = this.buffer;
            sb4.append('/');
            sb4.append('*');
            while (true) {
                int i25 = readChar();
                if (i25 == -1 || (i15 == 42 && i25 == 47)) {
                    break;
                }
                this.buffer.append((char) i25);
                i15 = i25;
            }
            this.buffer.append('/');
            token.value = this.buffer.toString();
            return token;
        }
        if (i14 == 58) {
            int i26 = readChar();
            if (i26 == 58) {
                token.type = 6;
                token.value = "::";
                return token;
            }
            token.type = i14;
            this.lastChar = i26;
            return token;
        }
        if (i14 == 38) {
            int i27 = readChar();
            if (i27 == 38) {
                token.type = 6;
                token.value = "&&";
                return token;
            }
            token.type = i14;
            this.lastChar = i27;
            return token;
        }
        if (i14 == 35) {
            int i28 = readChar();
            if (i28 == 35) {
                token.type = 6;
                token.value = "##";
                return token;
            }
            token.type = i14;
            this.lastChar = i28;
            return token;
        }
        if (i14 == 91) {
            int i29 = readChar();
            if (i29 == 91) {
                token.type = 6;
                token.value = "[[";
                return token;
            }
            token.type = i14;
            this.lastChar = i29;
            return token;
        }
        if (i14 == 93) {
            int i30 = readChar();
            if (i30 == 93) {
                token.type = 6;
                token.value = "]]";
                return token;
            }
            token.type = i14;
            this.lastChar = i30;
            return token;
        }
        if (i14 == 60) {
            int i31 = readChar();
            if (i31 == 61) {
                token.type = 6;
                token.value = "<=";
                return token;
            }
            token.type = i14;
            this.lastChar = i31;
            return token;
        }
        if (i14 == 62) {
            int i32 = readChar();
            if (i32 == 61) {
                token.type = 6;
                token.value = ">=";
                return token;
            }
            token.type = i14;
            this.lastChar = i32;
            return token;
        }
        if (i14 == 92) {
            int i33 = readChar();
            if (i33 == 10) {
                token.type = 4;
                token.value = "\n";
                return token;
            }
            this.lastChar = i33;
        }
        token.type = i14;
        return token;
    }

    public int readChar() throws IOException {
        String str;
        int i10 = this.lastChar;
        if (i10 != -1) {
            this.lastChar = -1;
            return i10;
        }
        int i11 = this.reader.read();
        if (i11 != 13 && i11 != 10) {
            return i11;
        }
        if (this.text == null) {
            this.lineNumber++;
        }
        int i12 = i11 == 13 ? this.reader.read() : -1;
        if (this.lineSeparator == null) {
            if (i11 == 13 && i12 == 10) {
                str = "\r\n";
            } else {
                str = i11 == 13 ? "\r" : "\n";
            }
            this.lineSeparator = str;
        }
        if (i12 != 10) {
            this.lastChar = i12;
        }
        return 10;
    }

    public Token[] tokenize() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            try {
                Token tokenNextToken = nextToken();
                if (tokenNextToken.isEmpty()) {
                    return (Token[]) arrayList.toArray(new Token[arrayList.size()]);
                }
                arrayList.add(tokenNextToken);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public Tokenizer(String str, File file, int i10) {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.text = str;
        this.reader = new StringReader(str);
        this.file = file;
        this.lineNumber = i10;
    }

    public Tokenizer(File file) throws IOException {
        this(file, null);
    }

    public Tokenizer(File file, String str) throws IOException {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.file = file;
        FileInputStream fileInputStream = new FileInputStream(file);
        BufferedReader bufferedReader = new BufferedReader(str != null ? new InputStreamReader(fileInputStream, str) : new InputStreamReader(fileInputStream));
        this.reader = bufferedReader;
        bufferedReader.mark(1);
        if (this.reader.read() != 65279) {
            this.reader.reset();
        }
    }
}
