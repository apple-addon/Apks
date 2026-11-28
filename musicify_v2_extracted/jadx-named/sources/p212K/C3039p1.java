package p212K;

import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p010Aa.C0100f;
import p032Ba.C0278A;
import p048C4.C0558f;
import p170I.C2097b1;
import p234L0.C3428u;
import p253M0.AbstractC3574g;
import p293O.C4149D;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p335Q.C4710l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25506A0;
import p984z0.C25538M;

/* JADX INFO: renamed from: K.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3039p1 implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: j */
    public static final C3428u f9870j = new C3428u(new C3036o1(0), new C2097b1(1));

    /* JADX INFO: renamed from: a */
    public final C25506A0 f9871a;

    /* JADX INFO: renamed from: f */
    public float f9876f;

    /* JADX INFO: renamed from: h */
    public final C25538M f9878h;

    /* JADX INFO: renamed from: i */
    public final C25538M f9879i;

    /* JADX INFO: renamed from: b */
    public final C25506A0 f9872b = new C25506A0(0);

    /* JADX INFO: renamed from: c */
    public final C25506A0 f9873c = new C25506A0(0);

    /* JADX INFO: renamed from: d */
    public final C4710l f9874d = new C4710l();

    /* JADX INFO: renamed from: e */
    public final C25506A0 f9875e = new C25506A0(Log.LOG_LEVEL_OFF);

    /* JADX INFO: renamed from: g */
    public final C4149D f9877g = new C4149D(new C3033n1(this, 0));

    public C3039p1(int i10) {
        this.f9871a = new C25506A0(i10);
        int i11 = 2;
        this.f9878h = C0558f.m1091f(new C0100f(this, i11));
        this.f9879i = C0558f.m1091f(new C0278A(this, i11));
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        Object objMo4863a = this.f9877g.mo4863a(enumC2970O0, interfaceC21237p, continuation);
        return objMo4863a == EnumC18475a.COROUTINE_SUSPENDED ? objMo4863a : Unit.f64582a;
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return this.f9877g.mo4864b();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: c */
    public final boolean mo4865c() {
        return ((Boolean) this.f9879i.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: d */
    public final boolean mo4866d() {
        return ((Boolean) this.f9878h.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f9877g.mo4867e(f10);
    }

    /* JADX INFO: renamed from: f */
    public final void m4868f(int i10) {
        C25506A0 c25506a0 = this.f9871a;
        this.f9875e.mo31949f(i10);
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            if (c25506a0.mo31950p() > i10) {
                c25506a0.mo31949f(i10);
            }
            Unit unit = Unit.f64582a;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }
}
