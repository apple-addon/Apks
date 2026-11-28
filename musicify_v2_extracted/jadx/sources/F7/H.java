package F7;

import com.apple.android.music.playback.BR;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$trackProgressFlow$1", f = "CollectionLibraryStateMachine.kt", l = {BR.horizontalMarginOverride}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Pj.t<? super Float>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f3979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3980d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f3981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<Float> f3982b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, Pj.t<? super Float> tVar) {
            this.f3981a = j10;
            this.f3982b = tVar;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f3981a);
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            this.f3982b.e(Float.valueOf(f10));
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            kotlin.jvm.internal.l.g(newState, "newState");
            Objects.toString(bVar);
            newState.toString();
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(x xVar, long j10, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f3979c = xVar;
        this.f3980d = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        H h3 = new H(this.f3979c, this.f3980d, continuation);
        h3.f3978b = obj;
        return h3;
    }

    @Override // p308oi.p
    public final Object invoke(Pj.t<? super Float> tVar, Continuation<? super Unit> continuation) {
        return ((H) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3977a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Pj.t tVar = (Pj.t) this.f3978b;
            a aVar2 = new a(this.f3980d, tVar);
            com.apple.android.music.download.controller.a.q(aVar2);
            x xVar = this.f3979c;
            xVar.f4036k.add(aVar2);
            G g10 = new G(xVar, 0, aVar2);
            this.f3977a = 1;
            if (Pj.r.a(tVar, g10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
