package p418U;

import fi.EnumC18475a;
import kotlin.Unit;
import p048C4.C0558f;
import p128Fj.C1464m;
import p212K.EnumC2970O0;
import p234L0.C3428u;
import p293O.EnumC4150D0;
import p457W.C7349r0;
import p457W.InterfaceC7343o0;
import p921w1.C24263d;
import p984z0.C25538M;

/* JADX INFO: renamed from: U.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6520f implements InterfaceC7343o0 {

    /* JADX INFO: renamed from: a */
    public final C25538M f21932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f21933b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f21934c;

    public C6520f(C6509L c6509l, boolean z10) {
        this.f21933b = c6509l;
        this.f21934c = z10;
        this.f21932a = C0558f.m1091f(new C1464m(c6509l, 3));
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: a */
    public final int mo8774a() {
        C6509L c6509l = this.f21933b;
        return c6509l.m8759j().mo8798f() + c6509l.m8759j().mo8797d();
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: b */
    public final float mo8775b() {
        C6509L c6509l = this.f21933b;
        int iM8757h = c6509l.m8757h();
        int iM8758i = c6509l.m8758i();
        return c6509l.mo4866d() ? (iM8757h * 500) + iM8758i + 100 : (iM8757h * 500) + iM8758i;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: c */
    public final C24263d mo8776c() {
        C25538M c25538m = this.f21932a;
        return this.f21934c ? new C24263d(((Number) c25538m.getValue()).intValue(), 1) : new C24263d(1, ((Number) c25538m.getValue()).intValue());
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: d */
    public final Object mo8777d(int i10, C7349r0.a aVar) {
        C3428u c3428u = C6509L.f21872x;
        C6509L c6509l = this.f21933b;
        c6509l.getClass();
        Object objMo4863a = c6509l.mo4863a(EnumC2970O0.Default, new C6510M(c6509l, i10, 0, null), aVar);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objMo4863a != enumC18475a) {
            objMo4863a = Unit.f64582a;
        }
        return objMo4863a == enumC18475a ? objMo4863a : Unit.f64582a;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: e */
    public final int mo8778e() {
        C6509L c6509l = this.f21933b;
        return (int) (c6509l.m8759j().mo8794a() == EnumC4150D0.Vertical ? c6509l.m8759j().mo8796c() & 4294967295L : c6509l.m8759j().mo8796c() >> 32);
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: f */
    public final float mo8779f() {
        C6509L c6509l = this.f21933b;
        return (c6509l.m8757h() * 500) + c6509l.m8758i();
    }
}
