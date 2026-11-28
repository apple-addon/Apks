package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ja.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManagerBridge$getBoolean$1", m24904f = "PreferencesManagerBridge.kt", m24905l = {112}, m24906m = "invokeSuspend")
public final class C19376F0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62038a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4310e.a<Boolean> f62039b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19376F0(AbstractC4310e.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f62039b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C19376F0(this.f62039b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((C19376F0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62038a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19382I0.f62053a.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C19374E0 c19374e0M15187e = AppleMusicApplication.C10541a.m15195c().m15187e();
        Boolean bool = Boolean.FALSE;
        this.f62038a = 1;
        Object objM25680e = c19374e0M15187e.m25680e(this.f62039b, bool, this);
        return objM25680e == enumC18475a ? enumC18475a : objM25680e;
    }
}
