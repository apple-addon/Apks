package p389Sb;

import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.music.viewmodel.EnumC15621h;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import dk.AbstractC18181i;
import dk.C18173a;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18566o0;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p347Qb.C4777a;
import p457W.C7321d0;
import p517Z.C8037k;
import p558b0.EnumC9597F0;
import p569bk.C10095g;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p807p0.C21313Q;
import p807p0.C21314S;
import p807p0.EnumC21312P;
import p807p0.InterfaceC21356r;
import p920w0.DialogC24168p2;
import p921w1.InterfaceC24253L;
import p984z0.C25549S;

/* JADX INFO: renamed from: Sb.F5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5863F5 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19741b;

    public /* synthetic */ C5863F5(Object obj, int i10) {
        this.f19740a = i10;
        this.f19741b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        char c10 = 1;
        Object obj2 = this.f19741b;
        switch (this.f19740a) {
            case 0:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                layout.m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 1:
                ((MediatorLiveData) obj2).setValue(obj);
                return Unit.f64582a;
            case 2:
                ((InterfaceC24253L) obj).mo11527d(C21314S.f69236c, new C21313Q(EnumC9597F0.Cursor, ((InterfaceC21356r) obj2).mo13967a(), EnumC21312P.Middle, true));
                return Unit.f64582a;
            case 3:
                C18173a buildSerialDescriptor = (C18173a) obj;
                C19981l.m26525g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                buildSerialDescriptor.m24194a("type", C18566o0.f59892b, (12 & 8) == 0);
                StringBuilder sb2 = new StringBuilder("kotlinx.serialization.Sealed<");
                C10095g c10095g = (C10095g) obj2;
                sb2.append(c10095g.f36914a.mo26515i());
                sb2.append('>');
                buildSerialDescriptor.m24194a("value", C18180h.m24206c(sb2.toString(), AbstractC18181i.a.f58486a, new InterfaceC18177e[0], new C8037k(c10095g, 3)), (12 & 8) == 0);
                List<? extends Annotation> list = c10095g.f36915b;
                C19981l.m26525g(list, "<set-?>");
                buildSerialDescriptor.f58452b = list;
                return Unit.f64582a;
            case 4:
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = albumFragment.f39804f;
                if (exclusiveViewPoolEpoxyRecyclerView == null) {
                    C19981l.m26531m("recyclerView");
                    throw null;
                }
                RecyclerView.AbstractC9413n layoutManager = exclusiveViewPoolEpoxyRecyclerView.getLayoutManager();
                albumFragment.f39791Q = layoutManager != null ? layoutManager.mo13422w0() : null;
                return Unit.f64582a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).m15511x1().playlistPublicStateUpdated(zBooleanValue);
                return Unit.f64582a;
            case 6:
                C25549S DisposableEffect = (C25549S) obj;
                HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ((PlaylistEditFragment) obj2).getFloatingElementsViewModel().setSystemBarAppearance(EnumC15621h.DARK);
                return new PlaylistEditFragment.C10873a();
            case 7:
                String updated = (String) obj;
                C19981l.m26525g(updated, "updated");
                int i10 = ReportConcernFragment.f44140c;
                ((ReportConcernFragment) obj2).m16234t1().setConcernComments(updated);
                return Unit.f64582a;
            case 8:
                MediaEntity unpinItem = (MediaEntity) obj;
                int i11 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(unpinItem, "unpinItem");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getClass();
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                    libraryComposeContentFragment.getLibraryViewModel().unpinItem(unpinItem, libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_PINS, new C5892K(libraryComposeContentFragment, 2, unpinItem));
                } else if (C0001b.m7g()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        C11931r.m16059u0(libraryComposeContentFragment.requireActivity());
                    } else {
                        libraryComposeContentFragment.notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
                    }
                } else {
                    libraryComposeContentFragment.notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
                }
                EnumC13331b.m16922u(libraryComposeContentFragment.requireContext(), ClickEvent.ClickTargetType.pin, ClickEvent.ClickActionType.UNPIN, unpinItem.getId(), null, null, C11663e.m15923x0(unpinItem.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                return Unit.f64582a;
            case 9:
                C13641a c13641a = (C13641a) obj;
                SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = ((Search2LibraryFragment) obj2).f50254i0;
                if (searchLibraryTopHintsEpoxyController != null) {
                    C19981l.m26522d(c13641a);
                    searchLibraryTopHintsEpoxyController.setPlaybackState(c13641a);
                }
                return Unit.f64582a;
            case 10:
                return Boolean.valueOf(CookieStore.setCookieFromHeaderValue$lambda$5$lambda$2((Cookie) obj2, (Cookie) obj));
            case 11:
                return WebViewHolderImpl$createAndInitWebView$1$1.onSessionError$lambda$0((String) obj2, (WebViewHolder.Listener) obj);
            default:
                DialogC24168p2 dialogC24168p2 = (DialogC24168p2) obj2;
                dialogC24168p2.show();
                return new C7321d0(dialogC24168p2, c10 == true ? 1 : 0);
        }
    }
}
