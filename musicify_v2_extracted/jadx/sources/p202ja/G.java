package p202ja;

import com.apple.android.music.download.g;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadStorageLocationBlocking$1", f = "DownloadPreferencesManager.kt", l = {BR.repeatActionAllowed}, m = "invokeSuspend")
public final class G extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f60468b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(g gVar, Continuation<? super G> continuation) {
        super(2, continuation);
        this.f60468b = gVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new G(this.f60468b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((G) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60467a;
        if (i10 == 0) {
            r.b(obj);
            J j10 = J.f60481a;
            this.f60467a = 1;
            j10.getClass();
            if (J.j(this.f60468b, this) == aVar) {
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
