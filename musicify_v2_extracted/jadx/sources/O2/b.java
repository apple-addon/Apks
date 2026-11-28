package O2;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
public final class b extends p150gi.i implements p<e, Continuation<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<e, Continuation<? super e>, Object> f14419c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super e, ? super Continuation<? super e>, ? extends Object> pVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f14419c = pVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.f14419c, continuation);
        bVar.f14418b = obj;
        return bVar;
    }

    @Override // p308oi.p
    public final Object invoke(e eVar, Continuation<? super e> continuation) {
        return ((b) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14417a;
        if (i10 == 0) {
            r.b(obj);
            e eVar = (e) this.f14418b;
            this.f14417a = 1;
            obj = this.f14419c.invoke(eVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        e eVar2 = (e) obj;
        l.e(eVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) ((a) eVar2).f14415b.f5051a).set(true);
        return eVar2;
    }
}
