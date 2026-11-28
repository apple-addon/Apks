package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ja.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManagerBridge$getString$1", m24904f = "PreferencesManagerBridge.kt", m24905l = {C13449BR.hasProfile}, m24906m = "invokeSuspend")
public final class C19378G0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62042a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4310e.a<String> f62043b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19378G0(AbstractC4310e.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f62043b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C19378G0(this.f62043b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((C19378G0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62042a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19382I0.f62053a.getClass();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C19374E0 c19374e0M15187e = AppleMusicApplication.C10541a.m15195c().m15187e();
            this.f62042a = 1;
            obj = c19374e0M15187e.m25681f(this.f62043b, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        return str;
    }
}
