package p196J4;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.search.C14662f;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kg.C19945f;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0876h;
import p112F3.C1255m;
import p230Kh.C3328i;
import p253M0.C3586s;
import p289Ng.C3995e;
import p289Ng.InterfaceC3996f;
import p452Ve.InterfaceC7197g;
import p458W0.C7370e;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p493Xg.InterfaceC7844g;
import p524Z6.C8237d;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import pg.C21659u;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: J4.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2628S implements C0549w.a, BinderC2820z1.a, InterfaceC21642d, InterfaceC7374i, InterfaceC7197g, InterfaceC0876h, InterfaceC0875g, InterfaceC10419e0, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8348a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8349b;

    public /* synthetic */ C2628S(int i10, PendingIntent pendingIntent) {
        this.f8348a = 2;
        this.f8349b = pendingIntent;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        String str = PlayerSongViewFragment.f47959t0;
        C19981l.m26525g(collectionItemView, "collectionItemView");
        PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) this.f8349b;
        ?? r10 = playerSongViewFragment.f48090c;
        if (r10 != 0) {
            if ((r10.getPersistentId() == 0 || playerSongViewFragment.f48090c.getPersistentId() != collectionItemView.getPersistentId()) && (playerSongViewFragment.f48090c.getId() == null || !C19981l.m26521c(playerSongViewFragment.f48090c.getId(), collectionItemView.getId()))) {
                return;
            }
            BaseContentItem baseContentItem = playerSongViewFragment.f48090c;
            if (baseContentItem == null) {
                baseContentItem = null;
            }
            if (baseContentItem != null) {
                baseContentItem.overwriteLibraryDataFrom((BaseContentItem) collectionItemView);
            }
            playerSongViewFragment.f48090c.setProgress(-1.0f);
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        String str;
        int i10 = LibraryDetailsPageFragment.f45021w0;
        LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) this.f8349b;
        String strTrim = ((C14662f.a) obj).f50200a.trim();
        if (TextUtils.isEmpty(strTrim) && (str = libraryDetailsPageFragment.f45045n0) != null && str.length() > 0) {
            C8237d c8237d = libraryDetailsPageFragment.f45026U;
            if (c8237d != null) {
                c8237d.f28609j = 0;
            }
            libraryDetailsPageFragment.f45036e0.setForceReloadData(true);
        }
        libraryDetailsPageFragment.f45045n0 = strTrim;
        libraryDetailsPageFragment.f45036e0.setSearchWordFilter(strTrim);
        return C3328i.f11205a;
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return new C3995e((Context) c21660v.mo28302a(Context.class), ((C19945f) c21660v.mo28302a(C19945f.class)).m26418d(), c21660v.mo28304c(C21659u.m28317a(InterfaceC3996f.class)), c21660v.mo28307f(InterfaceC7844g.class), (Executor) c21660v.mo28306e((C21659u) this.f8349b));
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        if (c2694e1.mo4184k()) {
            PendingIntent pendingIntent = c2694e1.f8609r;
            PendingIntent pendingIntent2 = (PendingIntent) this.f8349b;
            if (Objects.equals(pendingIntent, pendingIntent2)) {
                return;
            }
            c2694e1.f8609r = pendingIntent2;
            C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
            c2544bMo4350t0.getClass();
            C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
            c2544bMo4350t0.f8088d.getClass();
        }
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9827c((C7381p) this.f8349b, d10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$14$lambda$13$lambda$7((LibraryMainContentEpoxyController) this.f8349b, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f8348a) {
            case 0:
                cVar.onPlaylistMetadataChanged((C25746y) this.f8349b);
                break;
            default:
                C2745m4 c2745m4 = (C2745m4) this.f8349b;
                cVar.onDeviceVolumeChanged(c2745m4.f8918t, c2745m4.f8919u);
                break;
        }
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C3586s) this.f8349b).invoke(obj);
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        List list = (List) obj;
        ((EnumC11551N) this.f8349b).getClass();
        boolean zIsEmpty = list.isEmpty();
        boolean z10 = !zIsEmpty;
        if (!zIsEmpty) {
            list.isEmpty();
        }
        return z10;
    }

    public /* synthetic */ C2628S(Object obj, int i10) {
        this.f8348a = i10;
        this.f8349b = obj;
    }
}
