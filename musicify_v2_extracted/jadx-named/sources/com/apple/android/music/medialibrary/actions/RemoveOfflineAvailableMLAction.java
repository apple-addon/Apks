package com.apple.android.music.medialibrary.actions;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import p046C2.C0480f;
import p046C2.C0481g;
import p075D9.AbstractC0840q;
import p075D9.C0835l;
import p075D9.C0836m;
import p075D9.C0837n;
import p083Dh.InterfaceC0873e;
import p097E9.C1040b;
import p118F9.C1369o;
import p195J3.C2446B;
import p259M6.C3651d;
import p603dc.C18088c;
import p870s8.C23128j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoveOfflineAvailableMLAction extends AbstractC0840q {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f46646m = 0;

    /* JADX INFO: renamed from: g */
    public final BaseContentItem f46647g;

    /* JADX INFO: renamed from: h */
    public final String f46648h;

    /* JADX INFO: renamed from: i */
    public final boolean f46649i;

    /* JADX INFO: renamed from: j */
    public final int f46650j;

    /* JADX INFO: renamed from: k */
    public final boolean f46651k;

    /* JADX INFO: renamed from: l */
    public final String f46652l;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveOfflineAvailableFailedMLEvent extends C1040b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C13328a extends C1040b {
    }

    public RemoveOfflineAvailableMLAction(BaseContentItem baseContentItem, boolean z10, boolean z11, boolean z12, MediaLibrary.EnumC10500e enumC10500e, int i10, long j10) {
        this.f2833c = false;
        this.f2834d = false;
        this.f2836f = -1;
        this.f2835e = z10;
        this.f46647g = baseContentItem;
        boolean z13 = baseContentItem.getPersistentId() > 0;
        this.f46649i = z13;
        this.f46648h = z13 ? String.valueOf(baseContentItem.getPersistentId()) : baseContentItem.getId();
        int contentType = baseContentItem.getContentType();
        this.f46650j = contentType;
        this.f2807a = z11;
        this.f46651k = z12;
        this.f46652l = "RemoveOfflineAvailableMLAction type " + contentType + " DownloadProxyCallback:" + z11 + " InLibraryMode:" + z12 + " contentType: " + enumC10500e + " playlistEntityChangedEvent: " + i10 + " entityPID: " + j10 + " title: " + baseContentItem.getTitle();
    }

    @Override // p075D9.AbstractC0840q, p075D9.AbstractC0828e
    /* JADX INFO: renamed from: a */
    public final void mo1477a() {
        super.mo1477a();
        m16893q(this.f46647g, "RemoveOfflineAvailableMLAction9 ERROR while removing an entity ");
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: e */
    public final void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e) {
        try {
            boolean z10 = this.f46649i;
            int i10 = this.f46650j;
            String str = this.f46648h;
            if (!z10) {
                C1369o.m2316m(i10, str).m32295j(new C0480f(this), new C0481g(this));
                return;
            }
            C23128j.m29421b(this.f2808b, Long.parseLong(str), i10, this.f46652l, new C0837n(this));
        } catch (Exception unused) {
            mo1477a();
        }
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: f */
    public final Object mo1481f() {
        BaseContentItem baseContentItem = this.f46647g;
        baseContentItem.setLoading(false);
        baseContentItem.setProgress(-1.0f);
        baseContentItem.setDownloaded(true);
        boolean z10 = this.f46649i;
        String str = this.f46648h;
        if (!z10) {
            return new C13328a(baseContentItem.getContentType(), 0L, str);
        }
        return new RemoveOfflineAvailableFailedMLEvent(baseContentItem.getContentType(), Long.valueOf(str).longValue(), null);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: g */
    public final Object mo1482g() {
        boolean z10 = this.f2807a;
        BaseContentItem baseContentItem = this.f46647g;
        if (!z10) {
            baseContentItem.setLoading(true);
        }
        boolean z11 = this.f46649i;
        String str = this.f46648h;
        if (!z11) {
            return new C13328a(baseContentItem.getContentType(), 0L, str);
        }
        return new C13328a(baseContentItem.getContentType(), Long.valueOf(str).longValue(), null);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: h */
    public final Object mo1483h() {
        RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent;
        BaseContentItem baseContentItem = this.f46647g;
        baseContentItem.setLoading(false);
        baseContentItem.setProgress(-1.0f);
        baseContentItem.setDownloaded(false);
        boolean z10 = this.f46649i;
        String str = this.f46648h;
        if (z10) {
            String id2 = baseContentItem.getId();
            removeOfflineAvailableSuccessMLEvent = new RemoveOfflineAvailableSuccessMLEvent(baseContentItem.getContentType(), Long.valueOf(str).longValue(), id2);
        } else {
            removeOfflineAvailableSuccessMLEvent = new RemoveOfflineAvailableSuccessMLEvent(str);
        }
        baseContentItem.getCollectionPersistentId();
        return removeOfflineAvailableSuccessMLEvent;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: i */
    public final int mo1484i() {
        return 37;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: j */
    public final int mo1485j() {
        return 43;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: k */
    public final int mo1486k() {
        return 44;
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: n */
    public final int mo1487n() {
        int contentType = this.f46647g.getContentType();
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

    /* JADX INFO: renamed from: p */
    public final void m16892p(C3651d c3651d, boolean z10) {
        MediaLibrary.EnumC10499d enumC10499d = MediaLibrary.EnumC10499d.SourceLibraryPage;
        int i10 = this.f46650j;
        if ((i10 == 3 || i10 == 5) && !this.f46651k) {
            enumC10499d = MediaLibrary.EnumC10499d.SourceStorePage;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            ((C10503a) mediaLibraryM15114d0).mo15097u(c3651d, enumC10499d).m32295j(new C0835l(this, z10, c3651d), new C0836m(this, c3651d));
            return;
        }
        mo1477a();
        m16893q(this.f46647g, "RemoveOfflineAvailableMLAction clearItemDownloadState skipped: MediaLibrary instance is null for entity with type " + c3651d.m5648c());
    }

    /* JADX INFO: renamed from: q */
    public final void m16893q(BaseContentItem baseContentItem, String str) {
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
        C2446B.m3849c(sb2, " pid ", persistentId, " downloaded: ");
        sb2.append(z10);
        sb2.append(" reason: ");
        sb2.append(this.f46652l);
        C18088c.m24078e(sb2.toString());
    }
}
