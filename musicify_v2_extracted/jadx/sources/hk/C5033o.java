package hk;

/* JADX INFO: renamed from: hk.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5033o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f59365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59366b = true;

    public C5033o(H h3) {
        this.f59365a = h3;
    }

    public void a() {
        this.f59366b = true;
    }

    public void b() {
        this.f59366b = false;
    }

    public void c() {
        this.f59366b = false;
    }

    public void d(byte b10) {
        this.f59365a.c(b10);
    }

    public final void e(char c10) {
        H h3 = this.f59365a;
        h3.a(h3.f59273b, 1);
        char[] cArr = h3.f59272a;
        int i10 = h3.f59273b;
        h3.f59273b = i10 + 1;
        cArr[i10] = c10;
    }

    public void f(int i10) {
        this.f59365a.c(i10);
    }

    public void g(long j10) {
        this.f59365a.c(j10);
    }

    public final void h(String v9) {
        kotlin.jvm.internal.l.g(v9, "v");
        this.f59365a.b(v9);
    }

    public void i(short s10) {
        this.f59365a.c(s10);
    }

    public void j(String value) {
        byte b10;
        kotlin.jvm.internal.l.g(value, "value");
        H h3 = this.f59365a;
        h3.a(h3.f59273b, value.length() + 2);
        char[] cArr = h3.f59272a;
        int i10 = h3.f59273b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c10 = cArr[i13];
            byte[] bArr = Y.f59329b;
            if (c10 < bArr.length && bArr[c10] != 0) {
                int length2 = value.length();
                for (int i14 = i13 - i11; i14 < length2; i14++) {
                    h3.a(i13, 2);
                    char cCharAt = value.charAt(i14);
                    byte[] bArr2 = Y.f59329b;
                    if (cCharAt >= bArr2.length || (b10 = bArr2[cCharAt]) == 0) {
                        int i15 = i13 + 1;
                        h3.f59272a[i13] = cCharAt;
                        i13 = i15;
                    } else if (b10 == 1) {
                        String str = Y.f59328a[cCharAt];
                        kotlin.jvm.internal.l.d(str);
                        h3.a(i13, str.length());
                        str.getChars(0, str.length(), h3.f59272a, i13);
                        int length3 = str.length() + i13;
                        h3.f59273b = length3;
                        i13 = length3;
                    } else {
                        char[] cArr2 = h3.f59272a;
                        cArr2[i13] = '\\';
                        cArr2[i13 + 1] = (char) b10;
                        i13 += 2;
                        h3.f59273b = i13;
                    }
                }
                h3.a(i13, 1);
                h3.f59272a[i13] = '\"';
                h3.f59273b = i13 + 1;
                return;
            }
            i13++;
        }
        cArr[i12] = '\"';
        h3.f59273b = i12 + 1;
    }

    public void k() {
    }

    public void l() {
    }
}
