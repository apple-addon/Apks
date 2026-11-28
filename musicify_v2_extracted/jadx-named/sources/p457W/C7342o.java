package p457W;

import ai.C8537n;
import bi.C10086y;
import kotlin.jvm.internal.C19964F;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20519g;
import p757m1.InterfaceC20523i;
import p786o1.C21008k;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: W.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7342o extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC20523i, InterfaceC20519g {

    /* JADX INFO: renamed from: T */
    public static final a f24876T = new a();

    /* JADX INFO: renamed from: L */
    public InterfaceC7344p f24877L;

    /* JADX INFO: renamed from: M */
    public C7334k f24878M;

    /* JADX INFO: renamed from: Q */
    public EnumC4150D0 f24879Q;

    /* JADX INFO: renamed from: W.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20519g.a {
        @Override // p757m1.InterfaceC20519g.a
        /* JADX INFO: renamed from: a */
        public final boolean mo9793a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: W.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24880a;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24880a = iArr;
        }
    }

    /* JADX INFO: renamed from: W.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC20519g.a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19964F<C7334k.a> f24882b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f24883c;

        public c(C19964F<C7334k.a> c19964f, int i10) {
            this.f24882b = c19964f;
            this.f24883c = i10;
        }

        @Override // p757m1.InterfaceC20519g.a
        /* JADX INFO: renamed from: a */
        public final boolean mo9793a() {
            return C7342o.this.m9791r2(this.f24882b.f64587a, this.f24883c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, W.k$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, W.k$a, java.lang.Object] */
    @Override // p757m1.InterfaceC20519g
    /* JADX INFO: renamed from: X0 */
    public final Object mo9790X0(InterfaceC21233l interfaceC21233l, int i10) {
        if (this.f24877L.getItemCount() <= 0 || !this.f24877L.mo8781b() || !this.f14548H) {
            return interfaceC21233l.invoke(f24876T);
        }
        int iMo8783d = m9792s2(i10) ? this.f24877L.mo8783d() : this.f24877L.mo8782c();
        C19964F c19964f = new C19964F();
        C7334k c7334k = this.f24878M;
        c7334k.getClass();
        ?? aVar = new C7334k.a(iMo8783d, iMo8783d);
        c7334k.f24840a.m403e(aVar);
        c19964f.f64587a = aVar;
        int iMo8780a = this.f24877L.mo8780a() * 2;
        int itemCount = this.f24877L.getItemCount();
        if (iMo8780a > itemCount) {
            iMo8780a = itemCount;
        }
        Object objInvoke = null;
        int i11 = 0;
        while (objInvoke == null && m9791r2((C7334k.a) c19964f.f64587a, i10) && i11 < iMo8780a) {
            C7334k.a aVar2 = (C7334k.a) c19964f.f64587a;
            int i12 = aVar2.f24841a;
            boolean zM9792s2 = m9792s2(i10);
            int i13 = aVar2.f24842b;
            if (zM9792s2) {
                i13++;
            } else {
                i12--;
            }
            C7334k c7334k2 = this.f24878M;
            c7334k2.getClass();
            ?? aVar3 = new C7334k.a(i12, i13);
            c7334k2.f24840a.m403e(aVar3);
            this.f24878M.f24840a.m411s((C7334k.a) c19964f.f64587a);
            c19964f.f64587a = aVar3;
            i11++;
            C21008k.m27770g(this).mo27009f();
            objInvoke = interfaceC21233l.invoke(new c(c19964f, i10));
        }
        this.f24878M.f24840a.m411s((C7334k.a) c19964f.f64587a);
        C21008k.m27770g(this).mo27009f();
        return objInvoke;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C7340n(abstractC20556y0Mo27057z, 0));
    }

    /* JADX INFO: renamed from: r2 */
    public final boolean m9791r2(C7334k.a aVar, int i10) {
        if (i10 == 5 || i10 == 6) {
            if (this.f24879Q == EnumC4150D0.Horizontal) {
                return false;
            }
        } else if (i10 == 3 || i10 == 4) {
            if (this.f24879Q == EnumC4150D0.Vertical) {
                return false;
            }
        } else if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (m9792s2(i10)) {
            if (aVar.f24842b >= this.f24877L.getItemCount() - 1) {
                return false;
            }
        } else if (aVar.f24841a <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: s2 */
    public final boolean m9792s2(int i10) {
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 5) {
            return false;
        }
        if (i10 == 6) {
            return true;
        }
        if (i10 == 3) {
            int i11 = b.f24880a[C21008k.m27770g(this).f68152c0.ordinal()];
            if (i11 == 1) {
                return false;
            }
            if (i11 == 2) {
                return true;
            }
            throw new C8537n();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        int i12 = b.f24880a[C21008k.m27770g(this).f68152c0.ordinal()];
        if (i12 == 1) {
            return true;
        }
        if (i12 == 2) {
            return false;
        }
        throw new C8537n();
    }

    @Override // p757m1.InterfaceC20523i
    /* JADX INFO: renamed from: I1 */
    public final C7342o mo9789I1() {
        return this;
    }
}
