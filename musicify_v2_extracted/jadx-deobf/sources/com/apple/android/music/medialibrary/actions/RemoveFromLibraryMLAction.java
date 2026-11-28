package com.apple.android.music.medialibrary.actions;

import android.view.View;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import p046C2.C0476b;
import p075D9.AbstractC0840q;
import p075D9.C0829f;
import p083Dh.InterfaceC0873e;
import p097E9.C1040b;
import p118F9.C1369o;
import p259M6.C3651d;
import p270Mh.C3758l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RemoveFromLibraryMLAction extends AbstractC0840q {

    /* JADX INFO: renamed from: g */
    public String f46642g;

    /* JADX INFO: renamed from: h */
    public final BaseContentItem f46643h;

    /* JADX INFO: renamed from: i */
    public final long f46644i;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveFromLibraryStartMLEvent extends C1040b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC13327a implements View.OnClickListener {
        public ViewOnClickListenerC13327a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseContentItem baseContentItem = RemoveFromLibraryMLAction.this.f46643h;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C1369o.m2304a(baseContentItem, AppleMusicApplication.C10541a.m15193a());
        }
    }

    public RemoveFromLibraryMLAction(BaseContentItem baseContentItem) {
        this.f46643h = baseContentItem;
        this.f46644i = baseContentItem.getPersistentId();
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: e */
    public final void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e) {
        BaseContentItem baseContentItem = this.f46643h;
        if (baseContentItem.getContentType() == 8 || baseContentItem.getContentType() == 5 || baseContentItem.getContentType() == 7) {
            m16891p().m32295j(interfaceC0873e, new C11497D0().m15767a());
        } else {
            m16891p().m32295j(interfaceC0873e, new C0476b(this, 1));
        }
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: f */
    public final Object mo1481f() {
        BaseContentItem baseContentItem = this.f46643h;
        baseContentItem.setLoading(false);
        if (baseContentItem.getPersistentId() == 0) {
            baseContentItem.setPersistentId(this.f46644i);
        }
        return new RemoveFromLibraryFailedMLEvent(baseContentItem.getId(), baseContentItem.getPersistentId());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: g */
    public final Object mo1482g() {
        BaseContentItem baseContentItem = this.f46643h;
        baseContentItem.setLoading(true);
        String id2 = baseContentItem.getId();
        return new RemoveFromLibraryStartMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: h */
    public final Object mo1483h() {
        BaseContentItem baseContentItem = this.f46643h;
        String id2 = baseContentItem.getId();
        RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = new RemoveFromLibrarySuccessMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
        removeFromLibrarySuccessMLEvent.f46655d = -1;
        baseContentItem.getArtistPersistentId();
        removeFromLibrarySuccessMLEvent.f46655d = this.f2836f;
        baseContentItem.setInLibrary(false);
        baseContentItem.setPersistentId(0L);
        baseContentItem.setDownloaded(false);
        baseContentItem.setLoading(false);
        return removeFromLibrarySuccessMLEvent;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: i */
    public final int mo1484i() {
        return 39;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: j */
    public final int mo1485j() {
        return 42;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: k */
    public final int mo1486k() {
        return 29;
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: l */
    public View.OnClickListener mo1471l() {
        return new ViewOnClickListenerC13327a();
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: n */
    public final int mo1487n() {
        int contentType = this.f46643h.getContentType();
        if (contentType == 1) {
            return R.string.snackbar_removed_library_song;
        }
        if (contentType == 2) {
            return R.string.snackbar_removed_library_music_video;
        }
        if (contentType == 3) {
            return R.string.snackbar_removed_library_album;
        }
        if (contentType == 4) {
            return R.string.snackbar_removed_library_playlist;
        }
        if (contentType == 5) {
            return R.string.snackbar_removed_library_album;
        }
        if (contentType == 26) {
            return R.string.snackbar_removed_library_tv_show;
        }
        if (contentType == 27) {
            return R.string.snackbar_removed_library_tv_episode;
        }
        if (contentType != 30) {
            return contentType != 33 ? R.string.snackbar_removed_library_default : R.string.snackbar_removed_library_tv_show;
        }
        return R.string.snackbar_removed_library_movie;
    }

    /* JADX INFO: renamed from: p */
    public final C3758l m16891p() {
        BaseContentItem baseContentItem = this.f46643h;
        C3651d c3651dM2313j = C1369o.m2313j(baseContentItem);
        baseContentItem.setInLibrary(false);
        return ((C10503a) C10503a.m15114d0()).mo15089m(c3651dM2313j, this.f2836f >= 0).m32293h(new C0829f());
    }
}
