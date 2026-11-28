package p744l4;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p047C3.C0497K;
import p195J3.C2448C;
import p987z3.C25700A;
import p987z3.C25746y;
import p987z3.C25747z;

/* JADX INFO: renamed from: l4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20126a implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final int f65045a;

    /* JADX INFO: renamed from: b */
    public final String f65046b;

    /* JADX INFO: renamed from: c */
    public final String f65047c;

    /* JADX INFO: renamed from: d */
    public final int f65048d;

    /* JADX INFO: renamed from: e */
    public final int f65049e;

    /* JADX INFO: renamed from: f */
    public final int f65050f;

    /* JADX INFO: renamed from: g */
    public final int f65051g;

    /* JADX INFO: renamed from: h */
    public final byte[] f65052h;

    public C20126a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f65045a = i10;
        this.f65046b = str;
        this.f65047c = str2;
        this.f65048d = i11;
        this.f65049e = i12;
        this.f65050f = i13;
        this.f65051g = i14;
        this.f65052h = bArr;
    }

    /* JADX INFO: renamed from: b */
    public static C20126a m26665b(C0497K c0497k) {
        int iM894m = c0497k.m894m();
        String strM32069n = C25700A.m32069n(c0497k.m906y(c0497k.m894m(), StandardCharsets.US_ASCII));
        String strM906y = c0497k.m906y(c0497k.m894m(), StandardCharsets.UTF_8);
        int iM894m2 = c0497k.m894m();
        int iM894m3 = c0497k.m894m();
        int iM894m4 = c0497k.m894m();
        int iM894m5 = c0497k.m894m();
        int iM894m6 = c0497k.m894m();
        byte[] bArr = new byte[iM894m6];
        c0497k.m892k(bArr, 0, iM894m6);
        return new C20126a(iM894m, strM32069n, strM906y, iM894m2, iM894m3, iM894m4, iM894m5, bArr);
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        aVar.m32173a(this.f65045a, this.f65052h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20126a.class == obj.getClass()) {
            C20126a c20126a = (C20126a) obj;
            if (this.f65045a == c20126a.f65045a && this.f65046b.equals(c20126a.f65046b) && this.f65047c.equals(c20126a.f65047c) && this.f65048d == c20126a.f65048d && this.f65049e == c20126a.f65049e && this.f65050f == c20126a.f65050f && this.f65051g == c20126a.f65051g && Arrays.equals(this.f65052h, c20126a.f65052h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f65052h) + ((((((((C2448C.m3853a(C2448C.m3853a((527 + this.f65045a) * 31, 31, this.f65046b), 31, this.f65047c) + this.f65048d) * 31) + this.f65049e) * 31) + this.f65050f) * 31) + this.f65051g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f65046b + ", description=" + this.f65047c;
    }
}
