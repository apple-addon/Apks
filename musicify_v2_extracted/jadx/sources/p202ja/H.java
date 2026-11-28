package p202ja;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadedAssetMetadataMigrationCompletedBlocking$1", f = "DownloadPreferencesManager.kt", l = {192}, m = "invokeSuspend")
public final class H extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f60472b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(boolean z10, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f60472b = z10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H(this.f60472b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60471a;
        if (i10 == 0) {
            r.b(obj);
            J.f60481a.getClass();
            E0 e0G = J.g();
            O2.e.a<Boolean> aVar2 = J.f60485e;
            Boolean boolValueOf = Boolean.valueOf(this.f60472b);
            this.f60471a = 1;
            if (e0G.g(aVar2, boolValueOf, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
