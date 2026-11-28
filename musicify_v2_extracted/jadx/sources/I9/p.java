package I9;

import Nj.G;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.utils.P0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryIds$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1590}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<G, Continuation<? super com.apple.android.medialibrary.results.l>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList<M6.d> f7507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N6.f.a f7508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f7509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<String> f7510e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ArrayList<M6.d> arrayList, N6.f.a aVar, d dVar, List<String> list, Continuation<? super p> continuation) {
        super(2, continuation);
        this.f7507b = arrayList;
        this.f7508c = aVar;
        this.f7509d = dVar;
        this.f7510e = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p(this.f7507b, this.f7508c, this.f7509d, this.f7510e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super com.apple.android.medialibrary.results.l> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f7506a;
        d dVar = this.f7509d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                throw new IllegalStateException((dVar.f7402g + " : queryIds: MediaLibrary is null").toString());
            }
            p522zh.m<com.apple.android.medialibrary.results.l> mVarJ0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j0(this.f7507b, new N6.f(this.f7508c));
            this.f7506a = 1;
            obj = P0.a(mVarJ0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        String str = dVar.f7402g;
        lVar.getItemCount();
        this.f7510e.size();
        lVar.j();
        return lVar;
    }
}
