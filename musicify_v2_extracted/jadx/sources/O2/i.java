package O2;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {BR.releaseDate}, m = "invokeSuspend")
public final class i extends p150gi.i implements p<e, Continuation<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14427c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(p<? super a, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super i> continuation) {
        super(2, continuation);
        this.f14427c = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        i iVar = new i(this.f14427c, continuation);
        iVar.f14426b = obj;
        return iVar;
    }

    @Override // p308oi.p
    public final Object invoke(e eVar, Continuation<? super e> continuation) {
        return ((i) create(eVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14425a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) this.f14426b;
            r.b(obj);
            return aVar2;
        }
        r.b(obj);
        a aVarD = ((e) this.f14426b).d();
        this.f14426b = aVarD;
        this.f14425a = 1;
        return this.f14427c.invoke(aVarD, this) == aVar ? aVar : aVarD;
    }
}
