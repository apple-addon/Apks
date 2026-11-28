package hk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19009o {

    /* JADX INFO: renamed from: a */
    public final C18975H f60927a;

    /* JADX INFO: renamed from: b */
    public boolean f60928b = true;

    public C19009o(C18975H c18975h) {
        this.f60927a = c18975h;
    }

    /* JADX INFO: renamed from: a */
    public void mo25235a() {
        this.f60928b = true;
    }

    /* JADX INFO: renamed from: b */
    public void mo25236b() {
        this.f60928b = false;
    }

    /* JADX INFO: renamed from: c */
    public void mo25237c() {
        this.f60928b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo25238d(byte b10) {
        this.f60927a.m25178c(b10);
    }

    /* JADX INFO: renamed from: e */
    public final void m25239e(char c10) {
        C18975H c18975h = this.f60927a;
        c18975h.m25176a(c18975h.f60834b, 1);
        char[] cArr = c18975h.f60833a;
        int i10 = c18975h.f60834b;
        c18975h.f60834b = i10 + 1;
        cArr[i10] = c10;
    }

    /* JADX INFO: renamed from: f */
    public void mo25240f(int i10) {
        this.f60927a.m25178c(i10);
    }

    /* JADX INFO: renamed from: g */
    public void mo25241g(long j10) {
        this.f60927a.m25178c(j10);
    }

    /* JADX INFO: renamed from: h */
    public final void m25242h(String v9) {
        C19981l.m26525g(v9, "v");
        this.f60927a.m25177b(v9);
    }

    /* JADX INFO: renamed from: i */
    public void mo25243i(short s10) {
        this.f60927a.m25178c(s10);
    }

    /* JADX INFO: renamed from: j */
    public void mo25244j(String value) {
        byte b10;
        C19981l.m26525g(value, "value");
        C18975H c18975h = this.f60927a;
        c18975h.m25176a(c18975h.f60834b, value.length() + 2);
        char[] cArr = c18975h.f60833a;
        int i10 = c18975h.f60834b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c10 = cArr[i13];
            byte[] bArr = C18991Y.f60891b;
            if (c10 < bArr.length && bArr[c10] != 0) {
                int length2 = value.length();
                for (int i14 = i13 - i11; i14 < length2; i14++) {
                    c18975h.m25176a(i13, 2);
                    char cCharAt = value.charAt(i14);
                    byte[] bArr2 = C18991Y.f60891b;
                    if (cCharAt >= bArr2.length || (b10 = bArr2[cCharAt]) == 0) {
                        int i15 = i13 + 1;
                        c18975h.f60833a[i13] = cCharAt;
                        i13 = i15;
                    } else if (b10 == 1) {
                        String str = C18991Y.f60890a[cCharAt];
                        C19981l.m26522d(str);
                        c18975h.m25176a(i13, str.length());
                        str.getChars(0, str.length(), c18975h.f60833a, i13);
                        int length3 = str.length() + i13;
                        c18975h.f60834b = length3;
                        i13 = length3;
                    } else {
                        char[] cArr2 = c18975h.f60833a;
                        cArr2[i13] = '\\';
                        cArr2[i13 + 1] = (char) b10;
                        i13 += 2;
                        c18975h.f60834b = i13;
                    }
                }
                c18975h.m25176a(i13, 1);
                c18975h.f60833a[i13] = '\"';
                c18975h.f60834b = i13 + 1;
                return;
            }
            i13++;
        }
        cArr[i12] = '\"';
        c18975h.f60834b = i12 + 1;
    }

    /* JADX INFO: renamed from: k */
    public void mo25245k() {
    }

    /* JADX INFO: renamed from: l */
    public void mo25246l() {
    }
}
