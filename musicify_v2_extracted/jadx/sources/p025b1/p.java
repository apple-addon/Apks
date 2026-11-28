package p025b1;

import F9.g;
import I.W;
import V0.AbstractC2555v;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final float f34967H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2555v f34971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC2555v f34973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f34974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f34975h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f34977k;
    public final float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f34978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f34979y;

    public p() {
        throw null;
    }

    public p(String str, List list, int i10, AbstractC2555v abstractC2555v, float f10, AbstractC2555v abstractC2555v2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        this.f34968a = str;
        this.f34969b = list;
        this.f34970c = i10;
        this.f34971d = abstractC2555v;
        this.f34972e = f10;
        this.f34973f = abstractC2555v2;
        this.f34974g = f11;
        this.f34975h = f12;
        this.f34976j = i11;
        this.f34977k = i12;
        this.l = f13;
        this.f34978x = f14;
        this.f34979y = f15;
        this.f34967H = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return l.c(this.f34968a, pVar.f34968a) && l.c(this.f34971d, pVar.f34971d) && this.f34972e == pVar.f34972e && l.c(this.f34973f, pVar.f34973f) && this.f34974g == pVar.f34974g && this.f34975h == pVar.f34975h && this.f34976j == pVar.f34976j && this.f34977k == pVar.f34977k && this.l == pVar.l && this.f34978x == pVar.f34978x && this.f34979y == pVar.f34979y && this.f34967H == pVar.f34967H && this.f34970c == pVar.f34970c && l.c(this.f34969b, pVar.f34969b);
    }

    public final int hashCode() {
        int iHashCode = (this.f34969b.hashCode() + (this.f34968a.hashCode() * 31)) * 31;
        AbstractC2555v abstractC2555v = this.f34971d;
        int iB = g.b(this.f34972e, (iHashCode + (abstractC2555v != null ? abstractC2555v.hashCode() : 0)) * 31, 31);
        AbstractC2555v abstractC2555v2 = this.f34973f;
        return Integer.hashCode(this.f34970c) + g.b(this.f34967H, g.b(this.f34979y, g.b(this.f34978x, g.b(this.l, W.a(this.f34977k, W.a(this.f34976j, g.b(this.f34975h, g.b(this.f34974g, (iB + (abstractC2555v2 != null ? abstractC2555v2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
