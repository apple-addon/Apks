package p377S;

import ai.C8537n;
import p108F.C1213h;
import p170I.C2084W;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20547u;

/* JADX INFO: renamed from: S.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5564W {

    /* JADX INFO: renamed from: a */
    public final AbstractC5558T.a f18924a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20506Z f18925b;

    /* JADX INFO: renamed from: c */
    public AbstractC20556y0 f18926c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20506Z f18927d;

    /* JADX INFO: renamed from: e */
    public AbstractC20556y0 f18928e;

    /* JADX INFO: renamed from: f */
    public C1213h f18929f;

    /* JADX INFO: renamed from: g */
    public C1213h f18930g;

    /* JADX INFO: renamed from: S.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18931a;

        static {
            int[] iArr = new int[AbstractC5558T.a.values().length];
            try {
                iArr[AbstractC5558T.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC5558T.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC5558T.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC5558T.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f18931a = iArr;
        }
    }

    public C5564W(AbstractC5558T.a aVar) {
        this.f18924a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final C1213h m8161a(int i10, int i11, boolean z10) {
        int i12 = a.f18931a[this.f18924a.ordinal()];
        if (i12 == 1 || i12 == 2) {
            return null;
        }
        if (i12 == 3) {
            if (z10) {
                return this.f18929f;
            }
            return null;
        }
        if (i12 != 4) {
            throw new C8537n();
        }
        if (z10) {
            return this.f18929f;
        }
        if (i10 + 1 < 0 || i11 < 0) {
            return null;
        }
        return this.f18930g;
    }

    /* JADX INFO: renamed from: b */
    public final void m8162b(InterfaceC20547u interfaceC20547u, InterfaceC20547u interfaceC20547u2, long j10) {
        long jM8137b = C5540J0.m8137b(j10, EnumC5639w0.Horizontal);
        if (interfaceC20547u != null) {
            int iM6452g = C4287a.m6452g(jM8137b);
            int i10 = C5556S.f18907a;
            int iMo27068v = interfaceC20547u.mo27068v(iM6452g);
            this.f18929f = new C1213h(C1213h.m2113a(iMo27068v, interfaceC20547u.mo27067o(iMo27068v)));
            this.f18925b = interfaceC20547u instanceof InterfaceC20506Z ? (InterfaceC20506Z) interfaceC20547u : null;
            this.f18926c = null;
        }
        if (interfaceC20547u2 != null) {
            int iM6452g2 = C4287a.m6452g(jM8137b);
            int i11 = C5556S.f18907a;
            int iMo27068v2 = interfaceC20547u2.mo27068v(iM6452g2);
            this.f18930g = new C1213h(C1213h.m2113a(iMo27068v2, interfaceC20547u2.mo27067o(iMo27068v2)));
            this.f18927d = interfaceC20547u2 instanceof InterfaceC20506Z ? (InterfaceC20506Z) interfaceC20547u2 : null;
            this.f18928e = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5564W) {
            return this.f18924a == ((C5564W) obj).f18924a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + C2084W.m3470a(0, this.f18924a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + this.f18924a + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
