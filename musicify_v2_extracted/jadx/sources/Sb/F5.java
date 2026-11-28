package Sb;

import W.C2636d0;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p446w0.DialogC6473p2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19489b;

    public /* synthetic */ F5(Object obj, int i10) {
        this.f19488a = i10;
        this.f19489b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        char c10 = 1;
        Object obj2 = this.f19489b;
        switch (this.f19488a) {
            case 0:
                m1.y0.a layout = (m1.y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                layout.h((p252m1.y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 1:
                ((MediatorLiveData) obj2).setValue(obj);
                return Unit.f62964a;
            case 2:
                ((p447w1.L) obj).d(p311p0.S.f67556c, new p311p0.Q(p024b0.F0.Cursor, ((p311p0.r) obj2).a(), p311p0.P.Middle, true));
                return Unit.f62964a;
            case 3:
                p088dk.a buildSerialDescriptor = (p088dk.a) obj;
                kotlin.jvm.internal.l.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.a("type", fk.o0.f58341b, (12 & 8) == 0);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Sealed<");
                p044bk.g gVar = (p044bk.g) obj2;
                sb2.append(gVar.f36350a.i());
                sb2.append('>');
                buildSerialDescriptor.a("value", p088dk.h.c(sb2.toString(), dk.i.a.f56974a, new p088dk.e[0], new Z.k(gVar, 3)), (12 & 8) == 0);
                List<? extends Annotation> list = gVar.f36351b;
                kotlin.jvm.internal.l.g(list, "<set-?>");
                buildSerialDescriptor.f56941b = list;
                return Unit.f62964a;
            case 4:
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = albumFragment.f38635f;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    kotlin.jvm.internal.l.m("recyclerView");
                    throw null;
                }
                RecyclerView.n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                albumFragment.f38622Q = layoutManager != null ? layoutManager.w0() : null;
                return Unit.f62964a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).x1().playlistPublicStateUpdated(zBooleanValue);
                return Unit.f62964a;
            case 6:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ((PlaylistEditFragment) obj2).getFloatingElementsViewModel().setSystemBarAppearance(com.apple.android.music.viewmodel.h.DARK);
                return new PlaylistEditFragment.a();
            case 7:
                String updated = (String) obj;
                kotlin.jvm.internal.l.g(updated, "updated");
                int i10 = ReportConcernFragment.f42932c;
                ((ReportConcernFragment) obj2).t1().setConcernComments(updated);
                return Unit.f62964a;
            case 8:
                MediaEntity unpinItem = (MediaEntity) obj;
                int i11 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(unpinItem, "unpinItem");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getClass();
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                    libraryComposeContentFragment.getLibraryViewModel().unpinItem(unpinItem, libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_PINS, new K(libraryComposeContentFragment, 2, unpinItem));
                } else if (A.b.g()) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.j()) {
                        com.apple.android.music.common.r.u0(libraryComposeContentFragment.requireActivity());
                    } else {
                        libraryComposeContentFragment.notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
                    }
                } else {
                    libraryComposeContentFragment.notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
                }
                com.apple.android.music.metrics.b.u(libraryComposeContentFragment.requireContext(), ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.UNPIN, unpinItem.getId(), null, null, C3413e.x0(unpinItem.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                return Unit.f62964a;
            case 9:
                C3882a c3882a = (C3882a) obj;
                SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = ((Search2LibraryFragment) obj2).f48889i0;
                if (searchLibraryTopHintsEpoxyController != null) {
                    kotlin.jvm.internal.l.d(c3882a);
                    searchLibraryTopHintsEpoxyController.setPlaybackState(c3882a);
                }
                return Unit.f62964a;
            case 10:
                return Boolean.valueOf(CookieStore.setCookieFromHeaderValue$lambda$5$lambda$2((Cookie) obj2, (Cookie) obj));
            case 11:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionError$lambda$0((String) obj2, (WebViewHolder.Listener) obj);
            default:
                DialogC6473p2 dialogC6473p2 = (DialogC6473p2) obj2;
                dialogC6473p2.show();
                return new C2636d0(dialogC6473p2, c10 == true ? 1 : 0);
        }
    }
}
