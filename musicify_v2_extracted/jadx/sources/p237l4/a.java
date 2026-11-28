package p237l4;

import C3.K;
import J3.C;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p509z3.A;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f63427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f63428h;

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f63421a = i10;
        this.f63422b = str;
        this.f63423c = str2;
        this.f63424d = i11;
        this.f63425e = i12;
        this.f63426f = i13;
        this.f63427g = i14;
        this.f63428h = bArr;
    }

    public static a b(K k10) {
        int iM = k10.m();
        String strN = A.n(k10.y(k10.m(), StandardCharsets.US_ASCII));
        String strY = k10.y(k10.m(), StandardCharsets.UTF_8);
        int iM2 = k10.m();
        int iM3 = k10.m();
        int iM4 = k10.m();
        int iM5 = k10.m();
        int iM6 = k10.m();
        byte[] bArr = new byte[iM6];
        k10.k(bArr, 0, iM6);
        return new a(iM, strN, strY, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // z3.z.a
    public final void a(y.a aVar) {
        aVar.a(this.f63421a, this.f63428h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f63421a == aVar.f63421a && this.f63422b.equals(aVar.f63422b) && this.f63423c.equals(aVar.f63423c) && this.f63424d == aVar.f63424d && this.f63425e == aVar.f63425e && this.f63426f == aVar.f63426f && this.f63427g == aVar.f63427g && Arrays.equals(this.f63428h, aVar.f63428h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f63428h) + ((((((((C.a(C.a((527 + this.f63421a) * 31, 31, this.f63422b), 31, this.f63423c) + this.f63424d) * 31) + this.f63425e) * 31) + this.f63426f) * 31) + this.f63427g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f63422b + ", description=" + this.f63423c;
    }
}
