package J4;

import C3.C1004w;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3613k0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements C1004w.a, BinderC1495z1.a, p326pg.d, W0.i, Ve.g, Dh.h, Dh.g, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8256b;

    public /* synthetic */ S(int i10, PendingIntent pendingIntent) {
        this.f8255a = 2;
        this.f8256b = pendingIntent;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // Dh.e
    public void accept(Object obj) {
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        String str = PlayerSongViewFragment.f46687t0;
        kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
        PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f8256b;
        ?? r10 = playerSongViewFragment.f46818c;
        if (r10 != 0) {
            if ((r10.getPersistentId() == 0 || playerSongViewFragment.f46818c.getPersistentId() != collectionItemView.getPersistentId()) && (playerSongViewFragment.f46818c.getId() == null || !kotlin.jvm.internal.l.c(playerSongViewFragment.f46818c.getId(), collectionItemView.getId()))) {
                return;
            }
            BaseContentItem baseContentItem = playerSongViewFragment.f46818c;
            if (baseContentItem == null) {
                baseContentItem = null;
            }
            if (baseContentItem != null) {
                baseContentItem.overwriteLibraryDataFrom((BaseContentItem) collectionItemView);
            }
            playerSongViewFragment.f46818c.setProgress(-1.0f);
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        String str;
        int i10 = LibraryDetailsPageFragment.f43795w0;
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) this.f8256b;
        String strTrim = ((com.apple.android.music.search.f.a) obj).f48836a.trim();
        if (TextUtils.isEmpty(strTrim) && (str = libraryDetailsPageFragment.f43819n0) != null && str.length() > 0) {
            Z6.d dVar = libraryDetailsPageFragment.f43800U;
            if (dVar != null) {
                dVar.f28209j = 0;
            }
            libraryDetailsPageFragment.f43810e0.setForceReloadData(true);
        }
        libraryDetailsPageFragment.f43819n0 = strTrim;
        libraryDetailsPageFragment.f43810e0.setSearchWordFilter(strTrim);
        return Kh.i.f11080a;
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        return new Ng.e((Context) vVar.a(Context.class), ((p229kg.f) vVar.a(p229kg.f.class)).d(), vVar.c(p326pg.u.a(Ng.f.class)), vVar.f(Xg.g.class), (Executor) vVar.e((p326pg.u) this.f8256b));
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        if (c1391e1.k()) {
            PendingIntent pendingIntent = c1391e1.f8513r;
            PendingIntent pendingIntent2 = (PendingIntent) this.f8256b;
            if (Objects.equals(pendingIntent, pendingIntent2)) {
                return;
            }
            c1391e1.f8513r = pendingIntent2;
            B bT0 = c1391e1.t0();
            bT0.getClass();
            F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
            bT0.f7997d.getClass();
        }
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.c((W0.p) this.f8256b, d10);
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$7((LibraryMainContentEpoxyController) this.f8256b, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f8255a) {
            case 0:
                cVar.onPlaylistMetadataChanged((p509z3.y) this.f8256b);
                break;
            default:
                m4 m4Var = (m4) this.f8256b;
                cVar.onDeviceVolumeChanged(m4Var.f8815t, m4Var.f8816u);
                break;
        }
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((M0.s) this.f8256b).invoke(obj);
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        List list = (List) obj;
        ((com.apple.android.music.common.N) this.f8256b).getClass();
        boolean zIsEmpty = list.isEmpty();
        boolean z10 = !zIsEmpty;
        if (!zIsEmpty) {
            list.isEmpty();
        }
        return z10;
    }

    public /* synthetic */ S(Object obj, int i10) {
        this.f8255a = i10;
        this.f8256b = obj;
    }
}
