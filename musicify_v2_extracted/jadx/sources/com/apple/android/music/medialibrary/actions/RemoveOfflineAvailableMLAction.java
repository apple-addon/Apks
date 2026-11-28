package com.apple.android.music.medialibrary.actions;

import C2.f;
import C2.g;
import D9.l;
import D9.m;
import D9.n;
import D9.q;
import Dh.e;
import E9.b;
import F9.o;
import J3.B;
import M6.d;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import p080dc.c;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoveOfflineAvailableMLAction extends q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f45405m = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BaseContentItem f45406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f45409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f45410k;
    public final String l;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveOfflineAvailableFailedMLEvent extends b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {
    }

    public RemoveOfflineAvailableMLAction(BaseContentItem baseContentItem, boolean z10, boolean z11, boolean z12, MediaLibrary.e eVar, int i10, long j10) {
        this.f2831c = false;
        this.f2832d = false;
        this.f2834f = -1;
        this.f2833e = z10;
        this.f45406g = baseContentItem;
        boolean z13 = baseContentItem.getPersistentId() > 0;
        this.f45408i = z13;
        this.f45407h = z13 ? String.valueOf(baseContentItem.getPersistentId()) : baseContentItem.getId();
        int contentType = baseContentItem.getContentType();
        this.f45409j = contentType;
        this.f2805a = z11;
        this.f45410k = z12;
        this.l = "RemoveOfflineAvailableMLAction type " + contentType + " DownloadProxyCallback:" + z11 + " InLibraryMode:" + z12 + " contentType: " + eVar + " playlistEntityChangedEvent: " + i10 + " entityPID: " + j10 + " title: " + baseContentItem.getTitle();
    }

    @Override // D9.q, D9.e
    public final void a() {
        super.a();
        q(this.f45406g, "RemoveOfflineAvailableMLAction9 ERROR while removing an entity ");
    }

    @Override // D9.e
    public final void e(e<SVMediaError> eVar) {
        try {
            boolean z10 = this.f45408i;
            int i10 = this.f45409j;
            String str = this.f45407h;
            if (!z10) {
                o.m(i10, str).j(new f(this), new g(this));
                return;
            }
            j.b(this.f2806b, Long.parseLong(str), i10, this.l, new n(this));
        } catch (Exception unused) {
            a();
        }
    }

    @Override // D9.e
    public final Object f() {
        BaseContentItem baseContentItem = this.f45406g;
        baseContentItem.setLoading(false);
        baseContentItem.setProgress(-1.0f);
        baseContentItem.setDownloaded(true);
        boolean z10 = this.f45408i;
        String str = this.f45407h;
        if (!z10) {
            return new a(baseContentItem.getContentType(), 0L, str);
        }
        return new RemoveOfflineAvailableFailedMLEvent(baseContentItem.getContentType(), Long.valueOf(str).longValue(), null);
    }

    @Override // D9.e
    public final Object g() {
        boolean z10 = this.f2805a;
        BaseContentItem baseContentItem = this.f45406g;
        if (!z10) {
            baseContentItem.setLoading(true);
        }
        boolean z11 = this.f45408i;
        String str = this.f45407h;
        if (!z11) {
            return new a(baseContentItem.getContentType(), 0L, str);
        }
        return new a(baseContentItem.getContentType(), Long.valueOf(str).longValue(), null);
    }

    @Override // D9.e
    public final Object h() {
        RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent;
        BaseContentItem baseContentItem = this.f45406g;
        baseContentItem.setLoading(false);
        baseContentItem.setProgress(-1.0f);
        baseContentItem.setDownloaded(false);
        boolean z10 = this.f45408i;
        String str = this.f45407h;
        if (z10) {
            String id2 = baseContentItem.getId();
            removeOfflineAvailableSuccessMLEvent = new RemoveOfflineAvailableSuccessMLEvent(baseContentItem.getContentType(), Long.valueOf(str).longValue(), id2);
        } else {
            removeOfflineAvailableSuccessMLEvent = new RemoveOfflineAvailableSuccessMLEvent(str);
        }
        baseContentItem.getCollectionPersistentId();
        return removeOfflineAvailableSuccessMLEvent;
    }

    @Override // D9.e
    public final int i() {
        return 37;
    }

    @Override // D9.e
    public final int j() {
        return 43;
    }

    @Override // D9.e
    public final int k() {
        return 44;
    }

    @Override // D9.q
    public final int n() {
        int contentType = this.f45406g.getContentType();
        if (contentType == 1) {
            return R.string.snackbar_removed_from_device_song;
        }
        if (contentType == 2) {
            return R.string.snackbar_removed_from_device_music_video;
        }
        if (contentType == 3) {
            return R.string.snackbar_removed_from_device_album;
        }
        if (contentType == 4) {
            return R.string.snackbar_removed_from_device_playlist;
        }
        if (contentType == 5) {
            return R.string.snackbar_removed_from_device_album;
        }
        if (contentType == 26) {
            return R.string.snackbar_removed_from_device_tv_show;
        }
        if (contentType == 27) {
            return R.string.snackbar_removed_from_device_tv_episode;
        }
        if (contentType != 30) {
            return contentType != 33 ? R.string.snackbar_removed_from_device_default : R.string.snackbar_removed_from_device_tv_show;
        }
        return R.string.snackbar_removed_from_device_movie;
    }

    public final void p(d dVar, boolean z10) {
        MediaLibrary.d dVar2 = MediaLibrary.d.SourceLibraryPage;
        int i10 = this.f45409j;
        if ((i10 == 3 || i10 == 5) && !this.f45410k) {
            dVar2 = MediaLibrary.d.SourceStorePage;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).u(dVar, dVar2).j(new l(this, z10, dVar), new m(this, dVar));
            return;
        }
        a();
        q(this.f45406g, "RemoveOfflineAvailableMLAction clearItemDownloadState skipped: MediaLibrary instance is null for entity with type " + dVar.c());
    }

    public final void q(BaseContentItem baseContentItem, String str) {
        String title = baseContentItem != null ? baseContentItem.getTitle() : "";
        String id2 = baseContentItem != null ? baseContentItem.getId() : "";
        long persistentId = baseContentItem != null ? baseContentItem.getPersistentId() : -1L;
        boolean z10 = baseContentItem != null && baseContentItem.isDownloaded();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", Title: ");
        sb2.append(title);
        sb2.append(" id: ");
        sb2.append(id2);
        B.c(sb2, " pid ", persistentId, " downloaded: ");
        sb2.append(z10);
        sb2.append(" reason: ");
        sb2.append(this.l);
        c.e(sb2.toString());
    }
}
