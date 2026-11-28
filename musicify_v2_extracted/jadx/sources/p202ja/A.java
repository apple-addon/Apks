package p202ja;

import O2.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertRecentLocationsSuspend$2", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class A extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONArray f60369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONArray f60370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f60371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f60369b = jSONArray;
        this.f60370c = jSONArray2;
        this.f60371d = jSONArray3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        A a10 = new A(this.f60369b, this.f60370c, this.f60371d, continuation);
        a10.f60368a = obj;
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((A) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60368a;
        aVar2.h(r.f60906f, this.f60369b.toString());
        aVar2.h(r.f60907g, this.f60370c.toString());
        aVar2.h(r.f60908h, this.f60371d.toString());
        return Unit.f62964a;
    }
}
