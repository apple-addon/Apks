package com.apple.android.medialibrary.operations.work;

import Dh.e;
import G8.t;
import H6.b;
import H6.c;
import Hh.i;
import M6.d;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.library.a;
import com.apple.android.music.model.Playlist;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateSubscriptionPlaylistsWorker extends Worker implements e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f37803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f37804b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateSubscriptionPlaylistsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.g(context, "context");
        l.g(workerParameters, "workerParameters");
        this.f37804b = new CountDownLatch(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g() throws InterruptedException {
        com.apple.android.medialibrary.results.l lVar;
        MediaLibrary mediaLibraryD0 = a.d0();
        int i10 = 0;
        if (mediaLibraryD0 == null) {
            lVar = null;
        } else {
            Semaphore semaphore = new Semaphore(0);
            F f10 = new F();
            N6.i.a aVar = new N6.i.a();
            aVar.b(N6.i.b.APPLE_MUSIC_PLAYLISTS);
            aVar.f13197p = true;
            ((a) mediaLibraryD0).R(aVar.a()).i(Wh.a.f25062c).j(new b(f10, 0, semaphore), new t(semaphore, 1));
            semaphore.acquire();
            lVar = (com.apple.android.medialibrary.results.l) f10.f62969a;
        }
        if (lVar != null && lVar.getItemCount() > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int itemCount = lVar.getItemCount();
            if (itemCount >= 0) {
                while (true) {
                    Playlist playlist = (Playlist) lVar.getItemAtIndex(i10);
                    if (playlist != null && playlist.getPersistentId() != 0 && playlist.isSubscribed()) {
                        playlist.getTitle();
                        d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, playlist.getPersistentId());
                        if (playlist.isDownloaded()) {
                            arrayList2.add(dVar);
                        } else {
                            arrayList.add(dVar);
                        }
                    }
                    if (i10 == itemCount) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            MediaLibrary.g gVar = MediaLibrary.g.SubscribedPlaylistTTL;
            MediaLibrary mediaLibraryD1 = a.d0();
            if (mediaLibraryD1 != null) {
                a aVar2 = (a) mediaLibraryD1;
                if (aVar2.isReady()) {
                    aVar2.w0(arrayList, gVar).j(new c(), new H6.d(0));
                }
            }
            MediaLibrary.g gVar2 = MediaLibrary.g.SubscribedPlaylistManual;
            MediaLibrary mediaLibraryD2 = a.d0();
            if (mediaLibraryD2 != null) {
                a aVar3 = (a) mediaLibraryD2;
                if (aVar3.isReady()) {
                    aVar3.w0(arrayList2, gVar2).j(new c(), new H6.d(0));
                }
            }
        }
    }

    @Override // Dh.e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws InterruptedException {
        MediaLibrary.MediaLibraryState state = mediaLibraryState;
        l.g(state, "state");
        state.name();
        if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
            g();
            i iVar = this.f37803a;
            if (iVar != null) {
                Eh.b.a(iVar);
                return;
            }
            return;
        }
        if (state == MediaLibrary.MediaLibraryState.ERROR) {
            i iVar2 = this.f37803a;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f37804b.countDown();
        }
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() throws InterruptedException {
        MediaLibrary mediaLibraryD0 = a.d0();
        if (mediaLibraryD0 == null) {
            return new androidx.work.c.a.C0408a();
        }
        a aVar = (a) mediaLibraryD0;
        MediaLibrary.MediaLibraryState mediaLibraryState = aVar.f37779h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
            return new androidx.work.c.a.C0408a();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            g();
        } else {
            this.f37803a = aVar.f37786p.l(Wh.a.f25062c).j(this, Fh.a.f4432e);
        }
        return new androidx.work.c.a.C0409c();
    }
}
