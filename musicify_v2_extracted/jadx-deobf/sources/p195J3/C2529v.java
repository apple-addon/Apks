package p195J3;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11510K;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.Delegator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p118F9.C1368n;
import p118F9.C1369o;
import p126Fh.C1434a;
import p196J4.C2654X0;
import p196J4.C2751n4;
import p259M6.C3651d;
import p360R3.C4994q;
import p360R3.C4997t;
import p712ja.C19463t0;
import p829q8.C21972G0;

/* JADX INFO: renamed from: J3.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2529v implements C0549w.a, InterfaceC0540o, InterfaceC0873e, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8065a;

    public /* synthetic */ C2529v(int i10) {
        this.f8065a = i10;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f8065a) {
            case 1:
                ((C2751n4) obj).mo4135w();
                break;
            case 2:
                AccountNotificationsStateResponse accountNotificationsStateResponse = (AccountNotificationsStateResponse) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (accountNotificationsStateResponse != null) {
                    C19463t0 c19463t0 = C19463t0.f62524a;
                    C19463t0.m25817a().m25683h(C19463t0.f62526c, Boolean.TRUE);
                }
                break;
            default:
                boolean z10 = TopNavigationActivity.f42484a1;
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC25927m abstractC25927mM32287g;
        C11557O c11557o = (C11557O) obj;
        if (!c11557o.f41790h) {
            c11557o.f41790h = true;
            CollectionItemView collectionItemView = c11557o.f41786d;
            ArtworkVariantType artworkVariantType = c11557o.f41785c;
            if (!C21972G0.m28617h(collectionItemView.getImageUrl(artworkVariantType), collectionItemView)) {
                C11510K c11510k = new C11510K();
                collectionItemView.getId();
                c11510k.f41680h = artworkVariantType;
                boolean zIsRepresentingMediaType = Album.isRepresentingMediaType(collectionItemView, 4);
                boolean z10 = Album.isRepresentingMediaType(collectionItemView, 1) || zIsRepresentingMediaType;
                if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 36) {
                    c11510k.f41673a = collectionItemView.getCollectionPersistentId();
                    c11510k.f41674b = collectionItemView.getPersistentId();
                    c11510k.f41675c = 3;
                } else if (z10) {
                    Object item = collectionItemView instanceof Delegator ? ((Delegator) collectionItemView).getItem() : collectionItemView;
                    if (item instanceof AlbumCollectionItem) {
                        c11510k.f41673a = ((AlbumCollectionItem) item).getRepresentativeItemPersistentID();
                    }
                    c11510k.f41675c = zIsRepresentingMediaType ? 30 : 2;
                } else {
                    c11510k.f41673a = collectionItemView.getPersistentId();
                    c11510k.f41675c = collectionItemView.getContentType();
                }
                int i10 = c11510k.f41675c;
                ArrayList arrayList = c11557o.f41787e;
                if (i10 == 27) {
                    c11510k.f41677e = true;
                    arrayList.add(c11510k);
                    return c11557o;
                }
                if (i10 == 33 || i10 == 26) {
                    arrayList.add(c11510k);
                    return c11557o;
                }
                if (collectionItemView.getArtworkToken() != null || (z10 && c11510k.f41673a != 0)) {
                    collectionItemView.getTitle();
                    collectionItemView.getContentType();
                    collectionItemView.getArtworkToken();
                    arrayList.add(c11510k);
                    return c11557o;
                }
                if (collectionItemView.getContentType() == 6) {
                    arrayList.add(c11510k);
                    return c11557o;
                }
                collectionItemView.getTitle();
                collectionItemView.getContentType();
                collectionItemView.setImageUrl("error url", c11510k.f41680h);
                return c11557o;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C3651d c3651dM2313j = C1369o.m2313j(collectionItemView);
            List<C3651d> listSingletonList = Collections.singletonList(c3651dM2313j);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!C1369o.m2323t() || listSingletonList == null || listSingletonList.isEmpty()) {
                abstractC25927mM32287g = AbstractC25927m.m32287g(linkedHashMap);
            } else {
                abstractC25927mM32287g = ((C10503a) C10503a.m15114d0()).mo15099w(listSingletonList, MediaLibrary.EnumC10498c.Unknown, false).m32293h(new C1368n(listSingletonList, linkedHashMap));
            }
            abstractC25927mM32287g.m32295j(new C2654X0(c11557o, 2, countDownLatch), C1434a.f4452e);
            try {
                countDownLatch.await();
                c3651dM2313j.m5649d();
                return c11557o;
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        return c11557o;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2529v(InterfaceC2489b.a aVar, C4994q c4994q, C4997t c4997t, int i10) {
        this.f8065a = 0;
    }
}
