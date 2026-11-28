package p757m1;

import kotlin.Unit;
import p295O1.C4287a;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.InterfaceC6967M;
import p498Y0.C7880e;
import p786o1.InterfaceC20987Z;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;

/* JADX INFO: renamed from: m1.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20556y0 implements InterfaceC20516e0 {

    /* JADX INFO: renamed from: a */
    public int f66670a;

    /* JADX INFO: renamed from: b */
    public int f66671b;

    /* JADX INFO: renamed from: c */
    public long f66672c;

    /* JADX INFO: renamed from: d */
    public long f66673d = C20558z0.f66679b;

    /* JADX INFO: renamed from: e */
    public long f66674e = 0;

    /* JADX INFO: renamed from: m1.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements InterfaceC4289c {

        /* JADX INFO: renamed from: a */
        public boolean f66675a;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static final void m27085b(a aVar, AbstractC20556y0 abstractC20556y0) {
            aVar.getClass();
            if (abstractC20556y0 instanceof InterfaceC20987Z) {
                ((InterfaceC20987Z) abstractC20556y0).mo27641k(aVar.f66675a);
            }
        }

        /* JADX INFO: renamed from: j */
        public static void m27087j(a aVar, AbstractC20556y0 abstractC20556y0, long j10) {
            aVar.getClass();
            m27085b(aVar, abstractC20556y0);
            abstractC20556y0.mo27070X(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, null);
        }

        /* JADX INFO: renamed from: k */
        public static void m27088k(a aVar, AbstractC20556y0 abstractC20556y0, int i10, int i11) {
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (aVar.mo27020f() == EnumC4300n.Ltr || aVar.mo27021g() == 0) {
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, null);
            } else {
                int iMo27021g = (aVar.mo27021g() - abstractC20556y0.f66670a) - ((int) (j10 >> 32));
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d((((long) iMo27021g) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), abstractC20556y0.f66674e), 0.0f, null);
            }
        }

        /* JADX INFO: renamed from: l */
        public static void m27089l(a aVar, AbstractC20556y0 abstractC20556y0, int i10, int i11) {
            C20558z0.a aVar2 = C20558z0.f66678a;
            long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
            if (aVar.mo27020f() == EnumC4300n.Ltr || aVar.mo27021g() == 0) {
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, aVar2);
            } else {
                int iMo27021g = (aVar.mo27021g() - abstractC20556y0.f66670a) - ((int) (j10 >> 32));
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d((((long) iMo27021g) << 32) | (((long) ((int) (j10 & 4294967295L))) & 4294967295L), abstractC20556y0.f66674e), 0.0f, aVar2);
            }
        }

        /* JADX INFO: renamed from: m */
        public static void m27090m(a aVar, AbstractC20556y0 abstractC20556y0, long j10) {
            C20558z0.a aVar2 = C20558z0.f66678a;
            if (aVar.mo27020f() == EnumC4300n.Ltr || aVar.mo27021g() == 0) {
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, aVar2);
            } else {
                int iMo27021g = (aVar.mo27021g() - abstractC20556y0.f66670a) - ((int) (j10 >> 32));
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27070X(C4296j.m6484d((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iMo27021g) << 32), abstractC20556y0.f66674e), 0.0f, aVar2);
            }
        }

        /* JADX INFO: renamed from: n */
        public static void m27091n(a aVar, AbstractC20556y0 abstractC20556y0, long j10, C7880e c7880e) {
            if (aVar.mo27020f() == EnumC4300n.Ltr || aVar.mo27021g() == 0) {
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27082W(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, c7880e);
            } else {
                int iMo27021g = (aVar.mo27021g() - abstractC20556y0.f66670a) - ((int) (j10 >> 32));
                m27085b(aVar, abstractC20556y0);
                abstractC20556y0.mo27082W(C4296j.m6484d((((long) ((int) (j10 & 4294967295L))) & 4294967295L) | (((long) iMo27021g) << 32), abstractC20556y0.f66674e), 0.0f, c7880e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: p */
        public static /* synthetic */ void m27092p(a aVar, AbstractC20556y0 abstractC20556y0, int i10, int i11, InterfaceC21233l interfaceC21233l, int i12) {
            if ((i12 & 8) != 0) {
                interfaceC21233l = C20558z0.f66678a;
            }
            aVar.m27095o(abstractC20556y0, i10, i11, 0.0f, interfaceC21233l);
        }

        /* JADX INFO: renamed from: q */
        public static void m27093q(a aVar, AbstractC20556y0 abstractC20556y0, long j10) {
            C20558z0.a aVar2 = C20558z0.f66678a;
            aVar.getClass();
            m27085b(aVar, abstractC20556y0);
            abstractC20556y0.mo27070X(C4296j.m6484d(j10, abstractC20556y0.f66674e), 0.0f, aVar2);
        }

        /* JADX INFO: renamed from: d */
        public float mo27055d(AbstractC20469F0 abstractC20469F0) {
            return Float.NaN;
        }

        /* JADX INFO: renamed from: f */
        public abstract EnumC4300n mo27020f();

        /* JADX INFO: renamed from: g */
        public abstract int mo27021g();

        @Override // p295O1.InterfaceC4289c
        public float getDensity() {
            return 1.0f;
        }

        /* JADX INFO: renamed from: h */
        public final void m27094h(AbstractC20556y0 abstractC20556y0, int i10, int i11, float f10) {
            m27085b(this, abstractC20556y0);
            abstractC20556y0.mo27070X(C4296j.m6484d((((long) i11) & 4294967295L) | (((long) i10) << 32), abstractC20556y0.f66674e), f10, null);
        }

        /* JADX INFO: renamed from: o */
        public final void m27095o(AbstractC20556y0 abstractC20556y0, int i10, int i11, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
            m27085b(this, abstractC20556y0);
            abstractC20556y0.mo27070X(C4296j.m6484d((((long) i11) & 4294967295L) | (((long) i10) << 32), abstractC20556y0.f66674e), f10, interfaceC21233l);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public float mo6325y1() {
            return 1.0f;
        }
    }

    public AbstractC20556y0() {
        long j10 = 0;
        this.f66672c = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX INFO: renamed from: Q */
    public int mo27079Q() {
        return (int) (this.f66672c & 4294967295L);
    }

    /* JADX INFO: renamed from: T */
    public int mo27080T() {
        return (int) (this.f66672c >> 32);
    }

    /* JADX INFO: renamed from: V */
    public final void m27081V() {
        this.f66670a = C23539j.m29860h((int) (this.f66672c >> 32), C4287a.m6455j(this.f66673d), C4287a.m6453h(this.f66673d));
        int iM29860h = C23539j.m29860h((int) (this.f66672c & 4294967295L), C4287a.m6454i(this.f66673d), C4287a.m6452g(this.f66673d));
        this.f66671b = iM29860h;
        int i10 = this.f66670a;
        long j10 = this.f66672c;
        this.f66674e = (((long) ((i10 - ((int) (j10 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iM29860h - ((int) (j10 & 4294967295L))) / 2)));
    }

    /* JADX INFO: renamed from: W */
    public void mo27082W(long j10, float f10, C7880e c7880e) {
        mo27070X(j10, f10, null);
    }

    /* JADX INFO: renamed from: X */
    public abstract void mo27070X(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l);

    /* JADX INFO: renamed from: Y */
    public final void m27083Y(long j10) {
        if (C4298l.m6491b(this.f66672c, j10)) {
            return;
        }
        this.f66672c = j10;
        m27081V();
    }

    /* JADX INFO: renamed from: Z */
    public final void m27084Z(long j10) {
        if (C4287a.m6447b(this.f66673d, j10)) {
            return;
        }
        this.f66673d = j10;
        m27081V();
    }
}
