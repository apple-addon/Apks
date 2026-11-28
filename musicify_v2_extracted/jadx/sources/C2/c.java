package C2;

import C3.C1004w;
import C3.InterfaceC0997o;
import C3.K;
import I6.N;
import I6.V;
import J4.C1391e1;
import J4.C1441o1;
import J4.n4;
import Nj.C1699g;
import Nj.Y;
import Oh.o;
import Z3.C2798f;
import android.content.Context;
import android.os.RemoteException;
import android.text.format.Formatter;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.i0;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.I;
import com.apple.android.music.L;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.settings.services.DownloadManagerMigrationStepService;
import com.apple.android.music.utils.B0;
import gk.C5006d;
import gk.r;
import gk.z;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p202ja.H;
import p202ja.J;
import p509z3.F;
import p509z3.W;
import p509z3.y;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Ve.g, Dh.c, C1004w.a, C1391e1.c, InterfaceC0997o, Dh.e, b0, i0, D3.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1597b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f1596a = i10;
        this.f1597b = obj;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) throws Throwable {
        File file;
        m mVarE;
        Object obj2 = this.f1597b;
        switch (this.f1596a) {
            case 5:
                ((n4) obj).E((y) obj2);
                return;
            case 6:
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                int i10 = DownloadManagerMigrationStepService.f49216c;
                DownloadManagerMigrationStepService downloadManagerMigrationStepService = (DownloadManagerMigrationStepService) obj2;
                if (lVar.getItemCount() <= 0) {
                    downloadManagerMigrationStepService.f49217a = true;
                    return;
                }
                downloadManagerMigrationStepService.f49218b = new File(downloadManagerMigrationStepService.getApplicationContext().getCacheDir(), "downloaded_asset_file_size_migration.json");
                Context context = downloadManagerMigrationStepService.getApplicationContext();
                r rVar = B0.f51059a;
                kotlin.jvm.internal.l.g(context, "context");
                int itemCount = lVar.getItemCount();
                gk.e eVar = new gk.e();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    CollectionItemView itemAtIndex = lVar.getItemAtIndex(i11);
                    if (itemAtIndex instanceof PlaybackItem) {
                        PlaybackItem playbackItem = (PlaybackItem) itemAtIndex;
                        int contentType = playbackItem.getContentType();
                        com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                        File file2 = (contentType == 2 || contentType == 30 || contentType == 27) ? new File(com.apple.android.music.download.a.b(context), A.c.d(playbackItem.getId(), ".m4v")) : com.apple.android.music.download.a.a(context, playbackItem);
                        if (file2 == null || !file2.exists()) {
                            playbackItem.getId();
                            playbackItem.getPersistentId();
                            playbackItem.getContentType();
                        } else {
                            playbackItem.getId();
                            playbackItem.getPersistentId();
                            playbackItem.getContentType();
                            file2.getName();
                            Formatter.formatFileSize(context, file2.length());
                            z zVar = new z();
                            zVar.b(gk.m.c(String.valueOf(playbackItem.getPersistentId())), "item_pid");
                            zVar.b(gk.m.c(String.valueOf(file2.length() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE))), "file_size");
                            eVar.a(zVar.a());
                        }
                    } else {
                        itemAtIndex.getId();
                        itemAtIndex.getPersistentId();
                        itemAtIndex.getContentType();
                    }
                }
                C5006d c5006dB = eVar.b();
                z zVar2 = new z();
                zVar2.b(c5006dB, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
                String string = zVar2.a().toString();
                try {
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(downloadManagerMigrationStepService.f49218b));
                        bufferedWriter.write(string);
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        downloadManagerMigrationStepService.f49217a = true;
                        break;
                    } catch (IOException e10) {
                        e10.getMessage();
                        downloadManagerMigrationStepService.f49217a = false;
                        break;
                    }
                    lVar.release();
                    boolean z10 = downloadManagerMigrationStepService.f49217a;
                    if (!z10 || (file = downloadManagerMigrationStepService.f49218b) == null) {
                        if (z10) {
                            J j10 = J.f60481a;
                            Xj.c cVar = Y.f13596a;
                            C1699g.d(Xj.b.f26480b, new H(true, null));
                            return;
                        }
                        return;
                    }
                    file.getAbsolutePath();
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 == null) {
                        return;
                    }
                    String absolutePath = downloadManagerMigrationStepService.f49218b.getAbsolutePath();
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.isReady()) {
                        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar2.f37778g;
                        N n10 = new N(((AtomicInteger) aVar2.f37776e.f3194a).getAndIncrement(), "N", aVar2);
                        n10.f7254f = sVMediaLibraryPtr;
                        n10.f7255g = absolutePath;
                        ExecutorService executorService = V.f7270e;
                        o oVar = Wh.a.f25060a;
                        Mh.o oVarL = n10.l(new Oh.d(executorService));
                        E6.a aVar3 = aVar2.f37775d;
                        mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(n10, aVar3)), new G6.h(n10, aVar3)), new G6.j(n10, aVar3));
                    } else {
                        mVarE = m.e(new A6.b("updateEntitiesMetadata error, state = " + aVar2.f37779h));
                    }
                    mVarE.j(new F9.b(4), Fh.a.f4432e);
                    return;
                } catch (Throwable th2) {
                    lVar.release();
                    throw th2;
                }
            default:
                ((LibraryCollectionPlaybackQueueItemProvider) obj2).lambda$resolveCloudAlbumIds$1((Throwable) obj);
                return;
        }
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        F8.h hVar;
        H8.b queueItem = (H8.b) obj;
        p514z8.f assetDownloadable = (p514z8.f) obj2;
        kotlin.jvm.internal.l.g(queueItem, "queueItem");
        kotlin.jvm.internal.l.g(assetDownloadable, "assetDownloadable");
        ArrayList arrayList = new ArrayList();
        p514z8.d dVar = assetDownloadable instanceof p514z8.d ? (p514z8.d) assetDownloadable : null;
        p514z8.a aVar = dVar != null ? dVar.f87267y : null;
        if (aVar == null || (hVar = aVar.f87258m) == null) {
            hVar = F8.h.STORE_ERROR;
        }
        F8.h hVar2 = hVar;
        if ((aVar != null ? aVar.f87253g : null) != null) {
            arrayList.add(assetDownloadable);
            String str = aVar.f87253g;
        } else {
            Objects.toString(hVar2);
        }
        return new p514z8.h(queueItem, arrayList, (p379s8.a) this.f1597b, hVar2, aVar != null ? aVar.f87259n : null);
    }

    @Override // D3.j.b
    public void b(long j10, K k10) {
        C2798f.a(j10, k10, ((p394t4.d) this.f1597b).f75922J);
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.X2(((C1391e1) this.f1597b).f8499c, i10);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$20((AlbumPageController) this.f1597b, (L) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f1596a) {
            case 2:
                cVar.onVideoSizeChanged((W) this.f1597b);
                break;
            default:
                cVar.onPlayWhenReadyChanged(((C1441o1.c) this.f1597b).f8863a.f8817v, 4);
                break;
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        CollaboratorsEpoxyController.buildModels$lambda$14$lambda$13((CollaboratorsEpoxyController) this.f1597b, (I) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30545c;
        ((j) this.f1597b).invoke(obj);
    }
}
