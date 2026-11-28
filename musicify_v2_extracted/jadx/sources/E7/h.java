package E7;

import Nj.G;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionPlaybackHelper$playInAddMusicMode$1", f = "CollectionPlaybackHelper.kt", l = {90}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J9.a f3222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity[] f3223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Album f3224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(J9.a aVar, MediaEntity[] mediaEntityArr, Album album, Continuation continuation) {
        super(2, continuation);
        this.f3222b = aVar;
        this.f3223c = mediaEntityArr;
        this.f3224d = album;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.f3222b, this.f3223c, this.f3224d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3221a;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                J9.a aVar2 = this.f3222b;
                ArrayList arrayListP0 = p042bi.n.p0(this.f3223c);
                Album album = this.f3224d;
                this.f3221a = 1;
                if (aVar2.m(arrayListP0, album, false, -1, -1, true, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
        }
        return Unit.f62964a;
    }
}
