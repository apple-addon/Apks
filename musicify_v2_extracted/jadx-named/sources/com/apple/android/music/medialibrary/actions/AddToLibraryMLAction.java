package com.apple.android.music.medialibrary.actions;

import android.annotation.SuppressLint;
import android.view.View;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.C11497D0;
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
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p075D9.AbstractC0840q;
import p075D9.C0824a;
import p075D9.C0827d;
import p083Dh.InterfaceC0873e;
import p097E9.C1040b;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p436Uj.C6877d;
import p465W7.C7422d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p734kb.C19898l;
import p753lh.C20390b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AddToLibraryMLAction extends AbstractC0840q {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f46633i = 0;

    /* JADX INFO: renamed from: g */
    public BaseContentItem f46634g;

    /* JADX INFO: renamed from: h */
    public final C6877d f46635h;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;", "LE9/b;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AddToLibraryStartMLEvent extends C1040b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13325a<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46637b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0827d f46638c;

        public C13325a(String str, C0827d c0827d) {
            this.f46637b = str;
            this.f46638c = c0827d;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Map response = (Map) obj;
            C19981l.m26525g(response, "response");
            Object obj2 = response.get(this.f46637b);
            Album album = obj2 instanceof Album ? (Album) obj2 : null;
            AddToLibraryMLAction addToLibraryMLAction = AddToLibraryMLAction.this;
            addToLibraryMLAction.f46634g = album;
            addToLibraryMLAction.m16890p(this.f46638c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13326b<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46640b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0827d f46641c;

        public C13326b(String str, C0827d c0827d) {
            this.f46640b = str;
            this.f46641c = c0827d;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Map response = (Map) obj;
            C19981l.m26525g(response, "response");
            Object obj2 = response.get(this.f46640b);
            Playlist playlist = obj2 instanceof Playlist ? (Playlist) obj2 : null;
            AddToLibraryMLAction addToLibraryMLAction = AddToLibraryMLAction.this;
            addToLibraryMLAction.f46634g = playlist;
            addToLibraryMLAction.m16890p(this.f46641c);
        }
    }

    public AddToLibraryMLAction(BaseContentItem baseContentItem) {
        this.f46634g = baseContentItem;
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        this.f46635h = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
    }

    @Override // p075D9.AbstractC0840q, p075D9.AbstractC0828e
    /* JADX INFO: renamed from: c */
    public final void mo1479c() {
        BaseContentItem baseContentItem;
        super.mo1479c();
        if (m1491m() != -1 || (baseContentItem = this.f46634g) == null) {
            C20390b.m26863b().m26867f(new SnackBarEvent(0, m1491m(), (View.OnClickListener) null));
        } else {
            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.ADD_TO_LIBRARY, baseContentItem.getContentType()));
        }
    }

    @Override // p075D9.AbstractC0828e
    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: e */
    public final void mo1480e(InterfaceC0873e<SVMediaError> interfaceC0873e) {
        String id2;
        BaseContentItem baseContentItem = this.f46634g;
        if (baseContentItem == null || (id2 = baseContentItem.getId()) == null) {
            id2 = "";
        }
        BaseContentItem baseContentItem2 = this.f46634g;
        if (baseContentItem2 != null && (baseContentItem2 instanceof AlbumCollectionItem) && (!(baseContentItem2 instanceof Album) || ((Album) baseContentItem2).getChildren().isEmpty())) {
            C19898l.m26355c(C0354c.m568l(id2), "product", 4).m32295j(new C13325a(id2, (C0827d) interfaceC0873e), new C11497D0().m15767a());
            return;
        }
        BaseContentItem baseContentItem3 = this.f46634g;
        if (!(baseContentItem3 instanceof PlaylistCollectionItem) || (baseContentItem3 instanceof Playlist)) {
            m16890p((C0827d) interfaceC0873e);
        } else {
            C19898l.m26355c(C0354c.m568l(id2), LookupType.PLAYLIST_PRODUCT, 4).m32295j(new C13326b(id2, (C0827d) interfaceC0873e), new C11497D0().m15767a());
        }
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: f */
    public final Object mo1481f() {
        BaseContentItem baseContentItem = this.f46634g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(false);
        return new AddToLibraryFailedMLEvent(baseContentItem.getId());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: g */
    public final Object mo1482g() {
        BaseContentItem baseContentItem = this.f46634g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(true);
        return new AddToLibraryStartMLEvent(baseContentItem.getId());
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: h */
    public final Object mo1483h() {
        BaseContentItem baseContentItem = this.f46634g;
        if (baseContentItem == null) {
            return null;
        }
        baseContentItem.setLoading(false);
        baseContentItem.setInLibrary(true);
        AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = new AddToLibrarySuccessMLEvent(baseContentItem.getId(), baseContentItem.getContentType());
        baseContentItem.getArtistId();
        return addToLibrarySuccessMLEvent;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: i */
    public final int mo1484i() {
        return 41;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: j */
    public final int mo1485j() {
        return 40;
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: k */
    public final int mo1486k() {
        return 27;
    }

    @Override // p075D9.AbstractC0840q
    /* JADX INFO: renamed from: n */
    public final int mo1487n() {
        return 0;
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: p */
    public final void m16890p(C0827d c0827d) {
        C4101g.m6221c(this.f46635h, null, null, new C0824a(this, c0827d, null), 3);
    }
}
