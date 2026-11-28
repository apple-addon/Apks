package p041bh;

import O2.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
public final class j extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<Object> f36206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f36207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Object obj, O2.e.a<Object> aVar, h hVar, Continuation<? super j> continuation) {
        super(2, continuation);
        this.f36205b = obj;
        this.f36206c = aVar;
        this.f36207d = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j jVar = new j(this.f36205b, this.f36206c, this.f36207d, continuation);
        jVar.f36204a = obj;
        return jVar;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((j) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f36204a;
        Object obj2 = this.f36205b;
        O2.e.a<Object> aVar3 = this.f36206c;
        if (obj2 != null) {
            aVar2.h(aVar3, obj2);
        } else {
            aVar2.g(aVar3);
        }
        h.a(this.f36207d, aVar2);
        return Unit.f62964a;
    }
}
