package P7;

import Nj.G;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p299o9.g;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisRefreshWorker$executeAudioAnalysisRefreshTracksSanitizer$1", f = "AudioAnalysisRefreshWorker.kt", l = {42}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15312a;

    public a() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15312a;
        if (i10 == 0) {
            r.b(obj);
            if (p279n9.d.f65794d == null) {
                p279n9.d.f65794d = new p279n9.d();
            }
            l.d(p279n9.d.f65794d);
            List<String> listB = p299o9.d.a().b().b();
            listB.size();
            if (p279n9.d.f65794d == null) {
                p279n9.d.f65794d = new p279n9.d();
            }
            p279n9.d dVar = p279n9.d.f65794d;
            l.d(dVar);
            if (!listB.isEmpty()) {
                g gVar = g.DOWNLOAD;
                this.f15312a = 1;
                if (dVar.b(listB, gVar, true, this) == aVar) {
                    return aVar;
                }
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
