package S;

import F.C1100h;
import p252m1.InterfaceC5472u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.a f18683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p252m1.Z f18684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p252m1.y0 f18685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p252m1.Z f18686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p252m1.y0 f18687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1100h f18688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1100h f18689g;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18690a;

        static {
            int[] iArr = new int[T.a.values().length];
            try {
                iArr[T.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[T.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f18690a = iArr;
        }
    }

    public W(T.a aVar) {
        this.f18683a = aVar;
    }

    public final C1100h a(int i10, int i11, boolean z10) {
        int i12 = a.f18690a[this.f18683a.ordinal()];
        if (i12 == 1 || i12 == 2) {
            return null;
        }
        if (i12 == 3) {
            if (z10) {
                return this.f18688f;
            }
            return null;
        }
        if (i12 != 4) {
            throw new p020ai.n();
        }
        if (z10) {
            return this.f18688f;
        }
        if (i10 + 1 < 0 || i11 < 0) {
            return null;
        }
        return this.f18689g;
    }

    public final void b(InterfaceC5472u interfaceC5472u, InterfaceC5472u interfaceC5472u2, long j10) {
        long jB = J0.b(j10, EnumC2098w0.Horizontal);
        if (interfaceC5472u != null) {
            int iG = O1.a.g(jB);
            int i10 = S.f18666a;
            int iV = interfaceC5472u.v(iG);
            this.f18688f = new C1100h(C1100h.a(iV, interfaceC5472u.o(iV)));
            this.f18684b = interfaceC5472u instanceof p252m1.Z ? (p252m1.Z) interfaceC5472u : null;
            this.f18685c = null;
        }
        if (interfaceC5472u2 != null) {
            int iG2 = O1.a.g(jB);
            int i11 = S.f18666a;
            int iV2 = interfaceC5472u2.v(iG2);
            this.f18689g = new C1100h(C1100h.a(iV2, interfaceC5472u2.o(iV2)));
            this.f18686d = interfaceC5472u2 instanceof p252m1.Z ? (p252m1.Z) interfaceC5472u2 : null;
            this.f18687e = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof W) {
            return this.f18683a == ((W) obj).f18683a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + I.W.a(0, this.f18683a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + this.f18683a + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
