package J3;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.X0;
import J4.n4;
import R3.C1867q;
import R3.C1869t;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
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
import p202ja.C5141t0;

/* JADX INFO: renamed from: J3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1364v implements C1004w.a, InterfaceC0997o, Dh.e, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7974a;

    public /* synthetic */ C1364v(int i10) {
        this.f7974a = i10;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f7974a) {
            case 1:
                ((n4) obj).w();
                break;
            case 2:
                AccountNotificationsStateResponse accountNotificationsStateResponse = (AccountNotificationsStateResponse) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (accountNotificationsStateResponse != null) {
                    C5141t0 c5141t0 = C5141t0.f60939a;
                    C5141t0.a().h(C5141t0.f60941c, Boolean.TRUE);
                }
                break;
            default:
                boolean z10 = TopNavigationActivity.f41292a1;
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        p522zh.m mVarG;
        com.apple.android.music.common.O o10 = (com.apple.android.music.common.O) obj;
        if (!o10.f40604h) {
            o10.f40604h = true;
            CollectionItemView collectionItemView = o10.f40600d;
            ArtworkVariantType artworkVariantType = o10.f40599c;
            if (!p338q8.G0.h(collectionItemView.getImageUrl(artworkVariantType), collectionItemView)) {
                com.apple.android.music.common.K k10 = new com.apple.android.music.common.K();
                collectionItemView.getId();
                k10.f40494h = artworkVariantType;
                boolean zIsRepresentingMediaType = Album.isRepresentingMediaType(collectionItemView, 4);
                boolean z10 = Album.isRepresentingMediaType(collectionItemView, 1) || zIsRepresentingMediaType;
                if (collectionItemView.getContentType() == 1 || collectionItemView.getContentType() == 36) {
                    k10.f40487a = collectionItemView.getCollectionPersistentId();
                    k10.f40488b = collectionItemView.getPersistentId();
                    k10.f40489c = 3;
                } else if (z10) {
                    Object item = collectionItemView instanceof Delegator ? ((Delegator) collectionItemView).getItem() : collectionItemView;
                    if (item instanceof AlbumCollectionItem) {
                        k10.f40487a = ((AlbumCollectionItem) item).getRepresentativeItemPersistentID();
                    }
                    k10.f40489c = zIsRepresentingMediaType ? 30 : 2;
                } else {
                    k10.f40487a = collectionItemView.getPersistentId();
                    k10.f40489c = collectionItemView.getContentType();
                }
                int i10 = k10.f40489c;
                ArrayList arrayList = o10.f40601e;
                if (i10 == 27) {
                    k10.f40491e = true;
                    arrayList.add(k10);
                    return o10;
                }
                if (i10 == 33 || i10 == 26) {
                    arrayList.add(k10);
                    return o10;
                }
                if (collectionItemView.getArtworkToken() != null || (z10 && k10.f40487a != 0)) {
                    collectionItemView.getTitle();
                    collectionItemView.getContentType();
                    collectionItemView.getArtworkToken();
                    arrayList.add(k10);
                    return o10;
                }
                if (collectionItemView.getContentType() == 6) {
                    arrayList.add(k10);
                    return o10;
                }
                collectionItemView.getTitle();
                collectionItemView.getContentType();
                collectionItemView.setImageUrl("error url", k10.f40494h);
                return o10;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            M6.d dVarJ = F9.o.j(collectionItemView);
            List<M6.d> listSingletonList = Collections.singletonList(dVarJ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!F9.o.t() || listSingletonList == null || listSingletonList.isEmpty()) {
                mVarG = p522zh.m.g(linkedHashMap);
            } else {
                mVarG = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).w(listSingletonList, MediaLibrary.c.Unknown, false).h(new F9.n(listSingletonList, linkedHashMap));
            }
            mVarG.j(new X0(o10, 2, countDownLatch), Fh.a.f4432e);
            try {
                countDownLatch.await();
                dVarJ.d();
                return o10;
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        return o10;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ C1364v(InterfaceC1328b.a aVar, C1867q c1867q, C1869t c1869t, int i10) {
        this.f7974a = 0;
    }
}
