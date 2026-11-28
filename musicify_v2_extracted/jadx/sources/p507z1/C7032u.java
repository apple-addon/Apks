package p507z1;

import F9.g;
import H.C1151a;
import I.W;
import Nj.C1727u0;
import U0.d;
import p425ui.j;

/* JADX INFO: renamed from: z1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7032u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7014b f86410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f86415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f86416g;

    public C7032u(C7014b c7014b, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f86410a = c7014b;
        this.f86411b = i10;
        this.f86412c = i11;
        this.f86413d = i12;
        this.f86414e = i13;
        this.f86415f = f10;
        this.f86416g = f11;
    }

    public final d a(d dVar) {
        return dVar.k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f86415f)) & 4294967295L));
    }

    public final long b(long j10, boolean z10) {
        if (z10) {
            long j11 = W.f86327b;
            if (W.c(j10, j11)) {
                return j11;
            }
        }
        int i10 = W.f86328c;
        int i11 = this.f86411b;
        return C1727u0.d(((int) (j10 >> 32)) + i11, ((int) (j10 & 4294967295L)) + i11);
    }

    public final d c(d dVar) {
        float f10 = -this.f86415f;
        return dVar.k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
    }

    public final int d(int i10) {
        int i11 = this.f86412c;
        int i12 = this.f86411b;
        return j.h(i10, i12, i11) - i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7032u)) {
            return false;
        }
        C7032u c7032u = (C7032u) obj;
        return this.f86410a.equals(c7032u.f86410a) && this.f86411b == c7032u.f86411b && this.f86412c == c7032u.f86412c && this.f86413d == c7032u.f86413d && this.f86414e == c7032u.f86414e && Float.compare(this.f86415f, c7032u.f86415f) == 0 && Float.compare(this.f86416g, c7032u.f86416g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f86416g) + g.b(this.f86415f, W.a(this.f86414e, W.a(this.f86413d, W.a(this.f86412c, W.a(this.f86411b, this.f86410a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f86410a);
        sb2.append(", startIndex=");
        sb2.append(this.f86411b);
        sb2.append(", endIndex=");
        sb2.append(this.f86412c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f86413d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f86414e);
        sb2.append(", top=");
        sb2.append(this.f86415f);
        sb2.append(", bottom=");
        return C1151a.e(sb2, this.f86416g, ')');
    }
}
