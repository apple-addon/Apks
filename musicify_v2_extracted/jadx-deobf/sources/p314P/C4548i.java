package p314P;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p170I.C2126l0;
import p170I.InterfaceC2164y;
import p210Ji.C2932d;
import p212K.C2992a;
import p292Nj.C4101g;
import p293O.C4177R0;
import p293O.C4220i1;
import p293O.InterfaceC4259v1;
import p300O6.C4398a;
import p363R6.C5033b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: P.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4548i implements InterfaceC4259v1 {

    /* JADX INFO: renamed from: a */
    public final C4542c f15409a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2164y<Float> f15410b;

    /* JADX INFO: renamed from: c */
    public final C2126l0 f15411c;

    /* JADX INFO: renamed from: d */
    public final C4177R0.a f15412d = C4177R0.f14024c;

    public C4548i(C4542c c4542c, InterfaceC2164y interfaceC2164y, C2126l0 c2126l0) {
        this.f15409a = c4542c;
        this.f15410b = interfaceC2164y;
        this.f15411c = c2126l0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX INFO: renamed from: c */
    public static final Object m6854c(C4548i c4548i, C4220i1.a aVar, float f10, float f11, C2992a c2992a, AbstractC18775c abstractC18775c) {
        C4547h c4547h;
        c4548i.getClass();
        if (abstractC18775c instanceof C4547h) {
            c4547h = (C4547h) abstractC18775c;
            int i10 = c4547h.f15408c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4547h.f15408c = i10 - Integer.MIN_VALUE;
            } else {
                c4547h = new C4547h(c4548i, abstractC18775c);
            }
        } else {
            c4547h = new C4547h(c4548i, abstractC18775c);
        }
        C4547h c4547h2 = c4547h;
        Object objMo4753a = c4547h2.f15406a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4547h2.f15408c;
        if (i11 == 0) {
            C8541r.m11034b(objMo4753a);
            if (Math.abs(f10) == 0.0f || Math.abs(f11) == 0.0f) {
                return C1725p.m2942b(f10, f11, 28);
            }
            c4547h2.f15408c = 1;
            InterfaceC2164y<Float> interfaceC2164y = c4548i.f15410b;
            InterfaceC4541b c2932d = Math.abs(C5033b.m7329e(interfaceC2164y, 0.0f, f11)) >= Math.abs(f10) ? new C2932d(interfaceC2164y) : new C4398a(c4548i.f15411c);
            float f12 = C4553n.f15432a;
            objMo4753a = c2932d.mo4753a(aVar, new Float(f10), new Float(f11), c2992a, c4547h2);
            if (objMo4753a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo4753a);
        }
        return ((C4540a) objMo4753a).f15386b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p293O.InterfaceC4259v1
    /* JADX INFO: renamed from: b */
    public final Object mo6420b(C4220i1.a aVar, float f10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) throws Throwable {
        C4546g c4546g;
        if (abstractC18775c instanceof C4546g) {
            c4546g = (C4546g) abstractC18775c;
            int i10 = c4546g.f15405c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4546g.f15405c = i10 - Integer.MIN_VALUE;
            } else {
                c4546g = new C4546g(this, abstractC18775c);
            }
        } else {
            c4546g = new C4546g(this, abstractC18775c);
        }
        Object objM6855d = c4546g.f15403a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4546g.f15405c;
        if (i11 == 0) {
            C8541r.m11034b(objM6855d);
            c4546g.f15405c = 1;
            objM6855d = m6855d(aVar, f10, interfaceC21233l, c4546g);
            if (objM6855d == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM6855d);
        }
        C4540a c4540a = (C4540a) objM6855d;
        return new Float(c4540a.f15385a.floatValue() != 0.0f ? ((Number) c4540a.f15386b.m3511d()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m6855d(C4220i1.a aVar, float f10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) throws Throwable {
        C4543d c4543d;
        InterfaceC21233l interfaceC21233l2;
        if (abstractC18775c instanceof C4543d) {
            c4543d = (C4543d) abstractC18775c;
            int i10 = c4543d.f15393d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4543d.f15393d = i10 - Integer.MIN_VALUE;
            } else {
                c4543d = new C4543d(this, abstractC18775c);
            }
        } else {
            c4543d = new C4543d(this, abstractC18775c);
        }
        Object objM6224f = c4543d.f15391b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4543d.f15393d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C4177R0.a aVar2 = this.f15412d;
            C4545f c4545f = new C4545f(this, f10, interfaceC21233l, aVar, null);
            c4543d.f15390a = interfaceC21233l;
            c4543d.f15393d = 1;
            objM6224f = C4101g.m6224f(aVar2, c4545f, c4543d);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
            interfaceC21233l2 = interfaceC21233l;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC21233l2 = c4543d.f15390a;
            C8541r.m11034b(objM6224f);
        }
        C4540a c4540a = (C4540a) objM6224f;
        interfaceC21233l2.invoke(new Float(0.0f));
        return c4540a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4548i)) {
            return false;
        }
        C4548i c4548i = (C4548i) obj;
        return c4548i.f15411c.equals(this.f15411c) && C19981l.m26521c(c4548i.f15410b, this.f15410b) && c4548i.f15409a.equals(this.f15409a);
    }

    public final int hashCode() {
        return this.f15409a.hashCode() + ((this.f15410b.hashCode() + (this.f15411c.hashCode() * 31)) * 31);
    }
}
