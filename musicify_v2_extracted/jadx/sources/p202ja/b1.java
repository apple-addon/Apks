package p202ja;

import O2.a;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$applyMusicStatus$2", f = "SubscriptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class b1 extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1.a f60704b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(a1.a aVar, Continuation<? super b1> continuation) {
        super(2, continuation);
        this.f60704b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b1 b1Var = new b1(this.f60704b, continuation);
        b1Var.f60703a = obj;
        return b1Var;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((b1) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60703a;
        O2.e.a<String> aVar3 = a1.f60653D;
        a1.a aVar4 = this.f60704b;
        aVar2.h(aVar3, aVar4.f60683a.name());
        MusicReason musicReason = aVar4.f60684b;
        if (musicReason != null) {
            aVar2.h(a1.f60650A, musicReason.name());
        } else {
            aVar2.g(a1.f60650A);
        }
        MusicSource musicSource = aVar4.f60685c;
        if (musicSource != null) {
            aVar2.h(a1.f60652C, musicSource.name());
        } else {
            aVar2.g(a1.f60652C);
        }
        aVar2.h(a1.f60666h, Boolean.valueOf(aVar4.f60686d));
        String str = aVar4.f60687e;
        if (str != null) {
            aVar2.h(a1.f60682z, str);
        } else {
            aVar2.g(a1.f60682z);
        }
        aVar2.h(a1.f60669k, Boolean.valueOf(aVar4.f60688f));
        aVar2.h(a1.f60680x, Boolean.valueOf(aVar4.f60689g));
        Boolean bool = aVar4.f60690h;
        if (bool != null) {
            aVar2.h(a1.f60679v, bool);
        }
        Boolean bool2 = aVar4.f60691i;
        if (bool2 != null) {
            aVar2.h(a1.f60678u, bool2);
        }
        SubscriptionStatusFamily subscriptionStatusFamily = aVar4.f60692j;
        if (subscriptionStatusFamily != null) {
            aVar2.h(a1.f60677t, new Gson().toJson(subscriptionStatusFamily));
        }
        Boolean bool3 = aVar4.f60693k;
        if (bool3 != null) {
            aVar2.h(a1.w, bool3);
        }
        return Unit.f62964a;
    }
}
