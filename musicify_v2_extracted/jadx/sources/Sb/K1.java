package Sb;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p291o1.C5571k;
import p291o1.C5583s;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19599b;

    public /* synthetic */ K1(Object obj, int i10) {
        this.f19598a = i10;
        this.f19599b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController;
        boolean z10 = false;
        Object obj2 = this.f19599b;
        switch (this.f19598a) {
            case 0:
                X0.e onDrawBehind = (X0.e) obj;
                kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                X0.e.J1(onDrawBehind, (V0.Z) obj2, 0L, 0L, 0.0f, null, null, 0, 126);
                return Unit.f62964a;
            case 1:
                return U.B.F((U.t) obj2, ((Integer) obj).intValue());
            case 2:
                int i10 = AlbumFragment.f38618a0;
                ((AlbumFragment) obj2).reload();
                return Unit.f62964a;
            case 3:
                String newVal = (String) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(newVal, "newVal");
                ((PlaylistEditCoverFragment) obj2).x1().setTitleToShow(newVal);
                return Unit.f62964a;
            case 4:
                return PlaylistFragment.s1((PlaylistFragment) obj2, (androidx.paging.T) obj);
            case 5:
                int i11 = MainActivity.f40503n1;
                M9.p.d((MainActivity) obj2, R.id.action_account_settings, null, 6);
                return Unit.f62964a;
            case 6:
                int[] gradientToUse = (int[]) obj;
                kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                ArrayList arrayList = new ArrayList();
                int length = gradientToUse.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (gradientToUse[i12] != ((com.apple.android.music.player.A) obj2).f45834Y[0]) {
                        arrayList.add(Integer.valueOf(i12));
                    }
                }
                return arrayList;
            case 7:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i13 = Search2LibraryFragment.f48885o0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (searchLibraryTopHintsEpoxyController = ((Search2LibraryFragment) obj2).f48889i0) != null) {
                    searchLibraryTopHintsEpoxyController.onPersistentIdUpdated(mediaEntity);
                }
                return Unit.f62964a;
            case 8:
                P9.a appEvent = (P9.a) obj;
                int i14 = SocialProfileFragment.f50066g;
                kotlin.jvm.internal.l.g(appEvent, "appEvent");
                com.apple.android.music.viewmodel.e eVar = com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED;
                com.apple.android.music.viewmodel.e eVar2 = appEvent.f15327a;
                if (eVar2 == eVar || eVar2 == com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_FOLLOWER_REMOVED) {
                    ((SocialProfileFragment) obj2).t1().reload(true);
                }
                return Unit.f62964a;
            case 9:
                return WebViewHolderImpl$createAndInitWebView$1$1.onParticipantsAdded$lambda$3((List) obj2, (WebViewHolder.Listener) obj);
            case 10:
                ((InterfaceC6996r0) obj2).f((int) (((O1.l) obj).f14406a & 4294967295L));
                return Unit.f62964a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p290o0.o oVar = (p290o0.o) obj2;
                o0.o.a aVar = oVar.f66415g0;
                if (aVar != null) {
                    p308oi.l<? super o0.o.a, Unit> lVar = oVar.f66411c0;
                    if (lVar != null) {
                        lVar.invoke(aVar);
                    }
                    o0.o.a aVar2 = oVar.f66415g0;
                    if (aVar2 != null) {
                        aVar2.f66418c = zBooleanValue;
                    }
                    C5571k.g(oVar).Q();
                    C5571k.g(oVar).P();
                    C5583s.a(oVar);
                    z10 = true;
                }
                return Boolean.valueOf(z10);
        }
    }
}
