package I9;

import Nj.G;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectItem$1", f = "MediaApiPlaylistSessionImpl.kt", l = {BR.lyrics}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f7534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f7535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f7536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d dVar, MediaEntity mediaEntity, MediaEntity mediaEntity2, boolean z10, int i10, Continuation continuation) {
        super(2, continuation);
        this.f7534b = dVar;
        this.f7535c = mediaEntity;
        this.f7536d = mediaEntity2;
        this.f7537e = z10;
        this.f7538f = i10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new v(this.f7534b, this.f7535c, this.f7536d, this.f7537e, this.f7538f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7533a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            ArrayList arrayListP = p042bi.o.p(this.f7535c);
            this.f7533a = 1;
            if (this.f7534b.m(arrayListP, this.f7536d, this.f7537e, this.f7538f, -1, true, this) == aVar) {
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
