package com.apple.android.medialibrary.operations.work;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.Playlist;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p138G8.C1599t;
import p157H6.C1901b;
import p157H6.C1902c;
import p157H6.C1903d;
import p167Hh.C1976i;
import p259M6.C3651d;
import p280N6.C3921i;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpdateSubscriptionPlaylistsWorker extends Worker implements InterfaceC0873e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a */
    public C1976i f38398a;

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f38399b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateSubscriptionPlaylistsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParameters, "workerParameters");
        this.f38399b = new CountDownLatch(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static void m15146g() throws InterruptedException {
        AbstractC10525l abstractC10525l;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        int i10 = 0;
        if (mediaLibraryM15114d0 == null) {
            abstractC10525l = null;
        } else {
            Semaphore semaphore = new Semaphore(0);
            C19964F c19964f = new C19964F();
            C3921i.a aVar = new C3921i.a();
            aVar.m6013b(C3921i.b.APPLE_MUSIC_PLAYLISTS);
            aVar.f13364p = true;
            ((C10503a) mediaLibraryM15114d0).mo15076R(aVar.mo5990a()).m32294i(C7482a.f25399c).m32295j(new C1901b(c19964f, 0, semaphore), new C1599t(semaphore, 1));
            semaphore.acquire();
            abstractC10525l = (AbstractC10525l) c19964f.f64587a;
        }
        if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int itemCount = abstractC10525l.getItemCount();
            if (itemCount >= 0) {
                while (true) {
                    Playlist playlist = (Playlist) abstractC10525l.getItemAtIndex(i10);
                    if (playlist != null && playlist.getPersistentId() != 0 && playlist.isSubscribed()) {
                        playlist.getTitle();
                        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, playlist.getPersistentId());
                        if (playlist.isDownloaded()) {
                            arrayList2.add(c3651d);
                        } else {
                            arrayList.add(c3651d);
                        }
                    }
                    if (i10 == itemCount) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            MediaLibrary.EnumC10502g enumC10502g = MediaLibrary.EnumC10502g.SubscribedPlaylistTTL;
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            if (mediaLibraryM15114d1 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d1;
                if (c10503a.isReady()) {
                    c10503a.m15141w0(arrayList, enumC10502g).m32295j(new C1902c(), new C1903d(0));
                }
            }
            MediaLibrary.EnumC10502g enumC10502g2 = MediaLibrary.EnumC10502g.SubscribedPlaylistManual;
            MediaLibrary mediaLibraryM15114d2 = C10503a.m15114d0();
            if (mediaLibraryM15114d2 != null) {
                C10503a c10503a2 = (C10503a) mediaLibraryM15114d2;
                if (c10503a2.isReady()) {
                    c10503a2.m15141w0(arrayList2, enumC10502g2).m32295j(new C1902c(), new C1903d(0));
                }
            }
        }
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws InterruptedException {
        MediaLibrary.MediaLibraryState state = mediaLibraryState;
        C19981l.m26525g(state, "state");
        state.name();
        if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m15146g();
            C1976i c1976i = this.f38398a;
            if (c1976i != null) {
                EnumC1101b.m1809a(c1976i);
                return;
            }
            return;
        }
        if (state == MediaLibrary.MediaLibraryState.ERROR) {
            C1976i c1976i2 = this.f38398a;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f38399b.countDown();
        }
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() throws InterruptedException {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return new AbstractC9554c.a.C26114a();
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        MediaLibrary.MediaLibraryState mediaLibraryState = c10503a.f38372h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
            return new AbstractC9554c.a.C26114a();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m15146g();
        } else {
            this.f38398a = c10503a.f38380p.m32280l(C7482a.f25399c).m32279j(this, C1434a.f4452e);
        }
        return new AbstractC9554c.a.c();
    }
}
