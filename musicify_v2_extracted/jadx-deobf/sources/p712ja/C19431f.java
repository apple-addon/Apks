package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager$clearAllPreferencesInternal$2", m24904f = "AppStatePreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19431f extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62388a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f62389b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f62390c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f62391d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f62392e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f62393f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f62394g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f62395h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f62396j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19431f(long j10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str, int i10, Continuation<? super C19431f> continuation) {
        super(2, continuation);
        this.f62389b = j10;
        this.f62390c = z10;
        this.f62391d = z11;
        this.f62392e = z12;
        this.f62393f = z13;
        this.f62394g = z14;
        this.f62395h = str;
        this.f62396j = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19431f c19431f = new C19431f(this.f62389b, this.f62390c, this.f62391d, this.f62392e, this.f62393f, this.f62394g, this.f62395h, this.f62396j, continuation);
        c19431f.f62388a = obj;
        return c19431f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19431f) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f62388a;
        c4306a.m6535f();
        c4306a.f14597a.clear();
        c4306a.m6537h(C19422c.f62325h, new Long(this.f62389b));
        c4306a.m6537h(C19422c.f62295K, Boolean.valueOf(this.f62390c));
        c4306a.m6537h(C19422c.f62343y, Boolean.valueOf(this.f62391d));
        c4306a.m6537h(C19422c.f62296L, Boolean.valueOf(this.f62392e));
        C19422c.f62311a.getClass();
        c4306a.m6537h(C19422c.f62294J, Boolean.valueOf(this.f62393f));
        c4306a.m6537h(C19422c.f62338t, Boolean.valueOf(this.f62394g));
        c4306a.m6537h(C19422c.f62328j, this.f62395h);
        C19412Y.f62180a.getClass();
        c4306a.m6537h(C19412Y.f62170F, Integer.valueOf(this.f62396j));
        return Unit.f64582a;
    }
}
