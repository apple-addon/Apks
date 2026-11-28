package A6;

import I6.C1310f;
import I6.V;
import Oh.o;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.music.collection.mediaapi.viewmodel.v;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Dh.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.medialibrary.library.a f336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M6.d f338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f340e;

    public /* synthetic */ h(com.apple.android.medialibrary.library.a aVar, v vVar, M6.d dVar, List list, String str) {
        this.f336a = aVar;
        this.f337b = vVar;
        this.f338c = dVar;
        this.f339d = list;
        this.f340e = str;
    }

    @Override // Dh.i
    public final Object get() {
        p522zh.m mVarE;
        final com.apple.android.medialibrary.library.a aVar = this.f336a;
        PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin = aVar.f37770C;
        final v vVar = this.f337b;
        if (!playlistDialogJNIConnectorKotlin.tryAcquire(vVar)) {
            return m.a("addItemsToPlaylist: another add-with-dialog is already in progress");
        }
        if (aVar.isReady()) {
            int i10 = C1310f.f7292k;
            SVMediaLibrary.SVMediaLibraryPtr library = aVar.f37778g;
            kotlin.jvm.internal.l.g(library, "library");
            M6.d playlist = this.f338c;
            kotlin.jvm.internal.l.g(playlist, "playlist");
            List list = this.f339d;
            E6.a operationManager = aVar.f37775d;
            kotlin.jvm.internal.l.g(operationManager, "operationManager");
            E5.b idGenerator = aVar.f37776e;
            kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
            C1310f c1310f = new C1310f(library, playlist, list, aVar, ((AtomicInteger) idGenerator.f3194a).getAndIncrement(), this.f340e);
            ExecutorService executorService = V.f7270e;
            o oVar = Wh.a.f25060a;
            mVarE = new Mh.g(new Mh.d(new Mh.f(c1310f.l(new Oh.d(executorService)), new G6.i(c1310f, operationManager)), new G6.h(c1310f, operationManager)), new G6.j(c1310f, operationManager));
        } else {
            mVarE = p522zh.m.e(new b("addItemToPlaylist error, state = " + aVar.f37779h));
        }
        return new Mh.c(mVarE, new Dh.a() { // from class: A6.l
            @Override // Dh.a
            public final void run() {
                aVar.f37770C.release(vVar);
            }
        });
    }
}
