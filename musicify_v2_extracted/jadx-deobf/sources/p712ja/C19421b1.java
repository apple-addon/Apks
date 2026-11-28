package p712ja;

import ai.C8541r;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$applyMusicStatus$2", m24904f = "SubscriptionPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19421b1 extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19418a1.a f62284b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19421b1(C19418a1.a aVar, Continuation<? super C19421b1> continuation) {
        super(2, continuation);
        this.f62284b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19421b1 c19421b1 = new C19421b1(this.f62284b, continuation);
        c19421b1.f62283a = obj;
        return c19421b1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
        return ((C19421b1) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C4306a c4306a = (C4306a) this.f62283a;
        AbstractC4310e.a<String> aVar = C19418a1.f62231D;
        C19418a1.a aVar2 = this.f62284b;
        c4306a.m6537h(aVar, aVar2.f62263a.name());
        MusicReason musicReason = aVar2.f62264b;
        if (musicReason != null) {
            c4306a.m6537h(C19418a1.f62228A, musicReason.name());
        } else {
            c4306a.m6536g(C19418a1.f62228A);
        }
        MusicSource musicSource = aVar2.f62265c;
        if (musicSource != null) {
            c4306a.m6537h(C19418a1.f62230C, musicSource.name());
        } else {
            c4306a.m6536g(C19418a1.f62230C);
        }
        c4306a.m6537h(C19418a1.f62244h, Boolean.valueOf(aVar2.f62266d));
        String str = aVar2.f62267e;
        if (str != null) {
            c4306a.m6537h(C19418a1.f62262z, str);
        } else {
            c4306a.m6536g(C19418a1.f62262z);
        }
        c4306a.m6537h(C19418a1.f62247k, Boolean.valueOf(aVar2.f62268f));
        c4306a.m6537h(C19418a1.f62260x, Boolean.valueOf(aVar2.f62269g));
        Boolean bool = aVar2.f62270h;
        if (bool != null) {
            c4306a.m6537h(C19418a1.f62258v, bool);
        }
        Boolean bool2 = aVar2.f62271i;
        if (bool2 != null) {
            c4306a.m6537h(C19418a1.f62257u, bool2);
        }
        SubscriptionStatusFamily subscriptionStatusFamily = aVar2.f62272j;
        if (subscriptionStatusFamily != null) {
            c4306a.m6537h(C19418a1.f62256t, new Gson().toJson(subscriptionStatusFamily));
        }
        Boolean bool3 = aVar2.f62273k;
        if (bool3 != null) {
            c4306a.m6537h(C19418a1.f62259w, bool3);
        }
        return Unit.f64582a;
    }
}
