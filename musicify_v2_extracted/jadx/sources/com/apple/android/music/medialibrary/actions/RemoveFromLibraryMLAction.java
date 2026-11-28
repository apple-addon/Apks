package com.apple.android.music.medialibrary.actions;

import D9.f;
import D9.q;
import Dh.e;
import E9.b;
import F9.o;
import M6.d;
import Mh.l;
import android.view.View;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RemoveFromLibraryMLAction extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f45401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BaseContentItem f45402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f45403i;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveFromLibraryStartMLEvent extends b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseContentItem baseContentItem = RemoveFromLibraryMLAction.this.f45402h;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            o.a(baseContentItem, AppleMusicApplication.a.a());
        }
    }

    public RemoveFromLibraryMLAction(BaseContentItem baseContentItem) {
        this.f45402h = baseContentItem;
        this.f45403i = baseContentItem.getPersistentId();
    }

    @Override // D9.e
    public final void e(e<SVMediaError> eVar) {
        BaseContentItem baseContentItem = this.f45402h;
        if (baseContentItem.getContentType() == 8 || baseContentItem.getContentType() == 5 || baseContentItem.getContentType() == 7) {
            p().j(eVar, new D0().a());
        } else {
            p().j(eVar, new C2.b(this, 1));
        }
    }

    @Override // D9.e
    public final Object f() {
        BaseContentItem baseContentItem = this.f45402h;
        baseContentItem.setLoading(false);
        if (baseContentItem.getPersistentId() == 0) {
            baseContentItem.setPersistentId(this.f45403i);
        }
        return new RemoveFromLibraryFailedMLEvent(baseContentItem.getId(), baseContentItem.getPersistentId());
    }

    @Override // D9.e
    public final Object g() {
        BaseContentItem baseContentItem = this.f45402h;
        baseContentItem.setLoading(true);
        String id2 = baseContentItem.getId();
        return new RemoveFromLibraryStartMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
    }

    @Override // D9.e
    public final Object h() {
        BaseContentItem baseContentItem = this.f45402h;
        String id2 = baseContentItem.getId();
        RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = new RemoveFromLibrarySuccessMLEvent(baseContentItem.getContentType(), baseContentItem.getPersistentId(), id2);
        removeFromLibrarySuccessMLEvent.f45413d = -1;
        baseContentItem.getArtistPersistentId();
        removeFromLibrarySuccessMLEvent.f45413d = this.f2834f;
        baseContentItem.setInLibrary(false);
        baseContentItem.setPersistentId(0L);
        baseContentItem.setDownloaded(false);
        baseContentItem.setLoading(false);
        return removeFromLibrarySuccessMLEvent;
    }

    @Override // D9.e
    public final int i() {
        return 39;
    }

    @Override // D9.e
    public final int j() {
        return 42;
    }

    @Override // D9.e
    public final int k() {
        return 29;
    }

    @Override // D9.q
    public View.OnClickListener l() {
        return new a();
    }

    @Override // D9.q
    public final int n() {
        int contentType = this.f45402h.getContentType();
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

    public final l p() {
        BaseContentItem baseContentItem = this.f45402h;
        d dVarJ = o.j(baseContentItem);
        baseContentItem.setInLibrary(false);
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).m(dVarJ, this.f2834f >= 0).h(new f());
    }
}
