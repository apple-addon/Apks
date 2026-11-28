package D9;

import I6.B;
import I6.V;
import android.view.View;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BaseContentItem f2811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Hh.f f2812j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E9.b {
    }

    public i(String playlistId, long j10, BaseContentItem item) {
        kotlin.jvm.internal.l.g(playlistId, "playlistId");
        kotlin.jvm.internal.l.g(item, "item");
        this.f2809g = playlistId;
        this.f2810h = j10;
        this.f2811i = item;
    }

    @Override // D9.e
    public final void e(Dh.e<SVMediaError> eVar) {
        p522zh.m mVarE;
        int positionInPlaylist = this.f2811i.getPositionInPlaylist();
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, this.f2810h);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (aVar.isReady()) {
                int i10 = B.f7212i;
                SVMediaLibrary.SVMediaLibraryPtr library = aVar.f37778g;
                kotlin.jvm.internal.l.g(library, "library");
                E6.a operationManager = aVar.f37775d;
                kotlin.jvm.internal.l.g(operationManager, "operationManager");
                E5.b idGenerator = aVar.f37776e;
                kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                B b10 = new B(library, dVar, positionInPlaylist, aVar, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
                ExecutorService executorService = V.f7270e;
                Oh.o oVar = Wh.a.f25060a;
                mVarE = new Mh.g(new Mh.d(new Mh.f(b10.l(new Oh.d(executorService)), new G6.i(b10, operationManager)), new G6.h(b10, operationManager)), new G6.j(b10, operationManager));
            } else {
                mVarE = p522zh.m.e(new A6.b("removeItemFromPlaylist error, state = " + aVar.f37779h));
            }
        } else {
            mVarE = p522zh.m.e(new Throwable("i".concat(" : removeFromPlaylist: MediaLibrary is null")));
        }
        this.f2812j = mVarE.j(eVar, new C2.e(this, 1));
    }

    @Override // D9.e
    public final Object f() {
        Hh.f fVar;
        BaseContentItem baseContentItem = this.f2811i;
        baseContentItem.setLoading(false);
        Hh.f fVar2 = this.f2812j;
        if (fVar2 != null && !fVar2.e() && (fVar = this.f2812j) != null) {
            Eh.b.a(fVar);
        }
        return new E9.c(this.f2809g, baseContentItem.getPersistentId());
    }

    @Override // D9.e
    public final Object g() {
        BaseContentItem baseContentItem = this.f2811i;
        baseContentItem.setLoading(true);
        String id2 = baseContentItem.getId();
        return new a(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
    }

    @Override // D9.e
    public final Object h() {
        Hh.f fVar;
        BaseContentItem baseContentItem = this.f2811i;
        RemoveFromPlaylistSuccessMLEvent removeFromPlaylistSuccessMLEvent = new RemoveFromPlaylistSuccessMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), baseContentItem.getId(), this.f2834f);
        baseContentItem.getCollectionId();
        Hh.f fVar2 = this.f2812j;
        if (fVar2 != null && !fVar2.e() && (fVar = this.f2812j) != null) {
            Eh.b.a(fVar);
        }
        return removeFromPlaylistSuccessMLEvent;
    }

    @Override // D9.e
    public final int i() {
        return 84;
    }

    @Override // D9.e
    public final int j() {
        return 85;
    }

    @Override // D9.e
    public final int k() {
        return 73;
    }

    @Override // D9.q
    public final View.OnClickListener l() {
        return new h(this, 0);
    }

    @Override // D9.q
    public final int n() {
        this.f2811i.getContentType();
        return R.string.snackbar_removed_playlist_default;
    }
}
