package p920w0;

import bb.C9907a;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import p170I.C2042A0;
import p170I.C2128m;
import p170I.InterfaceC2049E;
import p170I.InterfaceC2125l;
import p212K.EnumC2970O0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p941x0.C24841v;
import p941x0.InterfaceC24794V;

/* JADX INFO: renamed from: w0.n4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24154n4 {

    /* JADX INFO: renamed from: a */
    public final boolean f81233a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<EnumC24162o4, Boolean> f81234b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2125l<Float> f81235c;

    /* JADX INFO: renamed from: d */
    public final C24841v<EnumC24162o4> f81236d;

    /* JADX INFO: renamed from: e */
    public InterfaceC2049E<Float> f81237e;

    /* JADX INFO: renamed from: f */
    public InterfaceC2049E<Float> f81238f;

    public C24154n4(boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, EnumC24162o4 enumC24162o4, InterfaceC21233l interfaceC21233l) {
        this.f81233a = z10;
        this.f81234b = interfaceC21233l;
        if (z10 && enumC24162o4 == EnumC24162o4.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        this.f81235c = C24130k4.f81135b;
        this.f81236d = new C24841v<>(enumC24162o4, new C9907a(interfaceC21222a, 7), interfaceC21222a2, new C2042A0(this, 17), interfaceC21233l);
        this.f81237e = C2128m.m3507d();
        this.f81238f = C2128m.m3507d();
    }

    /* JADX INFO: renamed from: a */
    public static Object m30407a(C24154n4 c24154n4, EnumC24162o4 enumC24162o4, InterfaceC2049E interfaceC2049E, AbstractC18781i abstractC18781i) {
        float fMo31756a = c24154n4.f81236d.f84566k.mo31756a();
        c24154n4.getClass();
        Object objM30888b = c24154n4.f81236d.m30888b(enumC24162o4, EnumC2970O0.Default, new C24146m4(c24154n4, fMo31756a, interfaceC2049E, null), abstractC18781i);
        return objM30888b == EnumC18475a.COROUTINE_SUSPENDED ? objM30888b : Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m30408b(AbstractC18781i abstractC18781i) {
        EnumC24162o4 enumC24162o4 = EnumC24162o4.Expanded;
        if (!this.f81234b.invoke(enumC24162o4).booleanValue()) {
            return Unit.f64582a;
        }
        Object objM30407a = m30407a(this, enumC24162o4, this.f81237e, abstractC18781i);
        return objM30407a == EnumC18475a.COROUTINE_SUSPENDED ? objM30407a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m30409c(AbstractC18781i abstractC18781i) {
        EnumC24162o4 enumC24162o4 = EnumC24162o4.Hidden;
        if (!this.f81234b.invoke(enumC24162o4).booleanValue()) {
            return Unit.f64582a;
        }
        Object objM30407a = m30407a(this, enumC24162o4, this.f81238f, abstractC18781i);
        return objM30407a == EnumC18475a.COROUTINE_SUSPENDED ? objM30407a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m30410d() {
        return this.f81236d.f84562g.getValue() != EnumC24162o4.Hidden;
    }

    /* JADX INFO: renamed from: e */
    public final Object m30411e(AbstractC18781i abstractC18781i) {
        if (this.f81233a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        EnumC24162o4 enumC24162o4 = EnumC24162o4.PartiallyExpanded;
        if (!this.f81234b.invoke(enumC24162o4).booleanValue()) {
            return Unit.f64582a;
        }
        Object objM30407a = m30407a(this, enumC24162o4, this.f81238f, abstractC18781i);
        return objM30407a == EnumC18475a.COROUTINE_SUSPENDED ? objM30407a : Unit.f64582a;
    }

    /* JADX INFO: renamed from: f */
    public final Object m30412f(AbstractC18781i abstractC18781i) {
        InterfaceC24794V<EnumC24162o4> interfaceC24794VM30891e = this.f81236d.m30891e();
        EnumC24162o4 enumC24162o4 = EnumC24162o4.PartiallyExpanded;
        if (!interfaceC24794VM30891e.mo30881f(enumC24162o4)) {
            enumC24162o4 = EnumC24162o4.Expanded;
        }
        if (!this.f81234b.invoke(enumC24162o4).booleanValue()) {
            return Unit.f64582a;
        }
        Object objM30407a = m30407a(this, enumC24162o4, this.f81237e, abstractC18781i);
        return objM30407a == EnumC18475a.COROUTINE_SUSPENDED ? objM30407a : Unit.f64582a;
    }
}
