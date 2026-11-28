package com.apple.android.music.medialibrary.actions;

import D9.d;
import D9.q;
import Dh.e;
import Gj.p;
import Nj.C1699g;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import Xj.c;
import android.annotation.SuppressLint;
import android.view.View;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.D0;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.queue.LookupType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AddToLibraryMLAction extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f45392i = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BaseContentItem f45393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2505d f45394h;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;", "LE9/b;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AddToLibraryStartMLEvent extends E9.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f45397c;

        public a(String str, d dVar) {
            this.f45396b = str;
            this.f45397c = dVar;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Map response = (Map) obj;
            l.g(response, "response");
            Object obj2 = response.get(this.f45396b);
            Album album = obj2 instanceof Album ? (Album) obj2 : null;
            AddToLibraryMLAction addToLibraryMLAction = AddToLibraryMLAction.this;
            addToLibraryMLAction.f45393g = album;
            addToLibraryMLAction.p(this.f45397c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f45400c;

        public b(String str, d dVar) {
            this.f45399b = str;
            this.f45400c = dVar;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Map response = (Map) obj;
            l.g(response, "response");
            Object obj2 = response.get(this.f45399b);
            Playlist playlist = obj2 instanceof Playlist ? (Playlist) obj2 : null;
            AddToLibraryMLAction addToLibraryMLAction = AddToLibraryMLAction.this;
            addToLibraryMLAction.f45393g = playlist;
            addToLibraryMLAction.p(this.f45400c);
        }
    }

    public AddToLibraryMLAction(BaseContentItem baseContentItem) {
        this.f45393g = baseContentItem;
        L0 l0C = p.c();
        c cVar = Y.f13596a;
        this.f45394h = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b));
    }

    @Override // D9.q, D9.e
    public final void c() {
        BaseContentItem baseContentItem;
        super.c();
        if (m() != -1 || (baseContentItem = this.f45393g) == null) {
            p248lh.b.b().f(new SnackBarEvent(0, m(), (View.OnClickListener) null));
        } else {
            p248lh.b.b().f(new SnackBarEvent(W7.d.c.ADD_TO_LIBRARY, baseContentItem.getContentType()));
        }
    }

    @Override // D9.e
    @SuppressLint({"CheckResult"})
    public final void e(e<SVMediaError> eVar) {
        String id2;
        BaseContentItem baseContentItem = this.f45393g;
        if (baseContentItem == null || (id2 = baseContentItem.getId()) == null) {
            id2 = "";
        }
        BaseContentItem baseContentItem2 = this.f45393g;
        if (baseContentItem2 != null && (baseContentItem2 instanceof AlbumCollectionItem) && (!(baseContentItem2 instanceof Album) || ((Album) baseContentItem2).getChildren().isEmpty())) {
            p224kb.l.c(Bd.c.l(id2), "product", 4).j(new a(id2, (d) eVar), new D0().a());
            return;
        }
        BaseContentItem baseContentItem3 = this.f45393g;
        if (!(baseContentItem3 instanceof PlaylistCollectionItem) || (baseContentItem3 instanceof Playlist)) {
            p((d) eVar);
        } else {
            p224kb.l.c(Bd.c.l(id2), LookupType.PLAYLIST_PRODUCT, 4).j(new b(id2, (d) eVar), new D0().a());
        }
    }

    @Override // D9.e
    public final Object f() {
        BaseContentItem baseContentItem = this.f45393g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(false);
        return new AddToLibraryFailedMLEvent(baseContentItem.getId());
    }

    @Override // D9.e
    public final Object g() {
        BaseContentItem baseContentItem = this.f45393g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(true);
        return new AddToLibraryStartMLEvent(baseContentItem.getId());
    }

    @Override // D9.e
    public final Object h() {
        BaseContentItem baseContentItem = this.f45393g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(false);
        baseContentItem.setInLibrary(true);
        AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = new AddToLibrarySuccessMLEvent(baseContentItem.getId(), baseContentItem.getContentType());
        baseContentItem.getArtistId();
        return addToLibrarySuccessMLEvent;
    }

    @Override // D9.e
    public final int i() {
        return 41;
    }

    @Override // D9.e
    public final int j() {
        return 40;
    }

    @Override // D9.e
    public final int k() {
        return 27;
    }

    @Override // D9.q
    public final int n() {
        return 0;
    }

    @SuppressLint({"CheckResult"})
    public final void p(d dVar) {
        C1699g.c(this.f45394h, null, null, new D9.a(this, dVar, null), 3);
    }
}
