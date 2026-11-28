package p389Sb;

import androidx.paging.AbstractC9299T;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p262M9.C3671p;
import p295O1.C4298l;
import p324P9.C4589a;
import p418U.AbstractC6499B;
import p418U.C6534t;
import p438V0.C6979Z;
import p478X0.InterfaceC7568e;
import p785o0.C20945o;
import p786o1.C21008k;
import p786o1.C21024s;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: Sb.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5894K1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19853b;

    public /* synthetic */ C5894K1(Object obj, int i10) {
        this.f19852a = i10;
        this.f19853b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        boolean z10 = false;
        Object obj2 = this.f19853b;
        switch (this.f19852a) {
            case 0:
                InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                InterfaceC7568e.m10037J1(onDrawBehind, (C6979Z) obj2, 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f64582a;
            case 1:
                return AbstractC6499B.m8741F((C6534t) obj2, ((Integer) obj).intValue());
            case 2:
                int i10 = AlbumFragment.f39787a0;
                ((AlbumFragment) obj2).reload();
                return Unit.f64582a;
            case 3:
                String newVal = (String) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(newVal, "newVal");
                ((PlaylistEditCoverFragment) obj2).m15511x1().setTitleToShow(newVal);
                return Unit.f64582a;
            case 4:
                return PlaylistFragment.m15528s1((PlaylistFragment) obj2, (AbstractC9299T) obj);
            case 5:
                int i11 = MainActivity.f41689n1;
                C3671p.m5687d((MainActivity) obj2, R.id.action_account_settings, null, 6);
                return Unit.f64582a;
            case 6:
                int[] gradientToUse = (int[]) obj;
                C19981l.m26525g(gradientToUse, "gradientToUse");
                ArrayList arrayList = new ArrayList();
                int length = gradientToUse.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (gradientToUse[i12] != ((C13583A) obj2).f47095Y[0]) {
                        arrayList.add(Integer.valueOf(i12));
                    }
                }
                return arrayList;
            case 7:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i13 = Search2LibraryFragment.f50250o0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchLibraryTopHintsEpoxyController = ((Search2LibraryFragment) obj2).f50254i0) != null) {
                    searchLibraryTopHintsEpoxyController.onPersistentIdUpdated(mediaEntity);
                }
                return Unit.f64582a;
            case 8:
                C4589a appEvent = (C4589a) obj;
                int i14 = SocialProfileFragment.f51437g;
                C19981l.m26525g(appEvent, "appEvent");
                EnumC15618e enumC15618e = EnumC15618e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED;
                EnumC15618e enumC15618e2 = appEvent.f15516a;
                if (enumC15618e2 == enumC15618e || enumC15618e2 == EnumC15618e.SOCIAL_PROFILE_FOLLOWER_REMOVED) {
                    ((SocialProfileFragment) obj2).m19142t1().reload(true);
                }
                return Unit.f64582a;
            case 9:
                return WebViewHolderImpl$createAndInitWebView$1$1.onParticipantsAdded$lambda$3((List) obj2, (WebViewHolder.Listener) obj);
            case 10:
                ((InterfaceC25617r0) obj2).mo31949f((int) (((C4298l) obj).f14589a & 4294967295L));
                return Unit.f64582a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C20945o c20945o = (C20945o) obj2;
                C20945o.a aVar = c20945o.f68084g0;
                if (aVar != null) {
                    InterfaceC21233l<? super C20945o.a, Unit> interfaceC21233l = c20945o.f68080c0;
                    if (interfaceC21233l != null) {
                        interfaceC21233l.invoke(aVar);
                    }
                    C20945o.a aVar2 = c20945o.f68084g0;
                    if (aVar2 != null) {
                        aVar2.f68087c = zBooleanValue;
                    }
                    C21008k.m27770g(c20945o).m27572Q();
                    C21008k.m27770g(c20945o).m27571P();
                    C21024s.m27795a(c20945o);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
        }
    }
}
