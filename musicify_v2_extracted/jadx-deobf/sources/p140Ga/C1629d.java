package p140Ga;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.EditorialItem;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p262M9.C3671p;
import p282N8.C3931c;
import p298O4.C4360Q;

/* JADX INFO: renamed from: Ga.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1629d extends C1630e implements InterfaceC11585S0 {

    /* JADX INFO: renamed from: X */
    public static final /* synthetic */ int f5277X = 0;

    /* JADX INFO: renamed from: W */
    public final RecentlySearchedFragment f5278W;

    public C1629d(RecentlySearchedFragment recentlySearchedFragment) {
        super(recentlySearchedFragment, false);
        this.f5278W = recentlySearchedFragment;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: A */
    public final void mo2716A(MediaEntity item, View view) {
        C19981l.m26525g(item, "item");
        item.toCollectionItemView(null);
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: j */
    public final void mo2719j(MediaEntity item, View view, int i10, Bundle bundle) {
        RecentlySearchedFragment recentlySearchedFragment;
        SearchEvent.ActionType actionType;
        SearchViewModel<Object> searchViewModel;
        SearchEvent.ActionType actionType2;
        String text;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        int contentType = item.getContentType();
        if (contentType == 26 || contentType == 27 || contentType == 30 || contentType == 33 || contentType == 37) {
            recentlySearchedFragment = this.f5278W;
            if (recentlySearchedFragment != null && (searchViewModel = recentlySearchedFragment.f2846c0) != null) {
                searchViewModel.setShowSearchKeyboardAutomatically(Boolean.FALSE);
            }
            actionType = SearchEvent.ActionType.navigate;
            actionType2 = actionType;
        } else {
            if (contentType != 42) {
                if (contentType != 45) {
                    switch (contentType) {
                        case 1:
                        case 2:
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        default:
                            switch (contentType) {
                                case 8:
                                case 10:
                                case 11:
                                case 12:
                                    break;
                                case 9:
                                    break;
                                default:
                                    switch (contentType) {
                                        case 14:
                                            break;
                                        case 15:
                                            break;
                                        case 16:
                                            mo2737z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
                                            break;
                                        default:
                                            item.getContentType();
                                            actionType2 = null;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                recentlySearchedFragment = this.f5278W;
                if (recentlySearchedFragment != null) {
                    searchViewModel.setShowSearchKeyboardAutomatically(Boolean.FALSE);
                }
                actionType = SearchEvent.ActionType.navigate;
                actionType2 = actionType;
            }
            actionType = SearchEvent.ActionType.play;
            actionType2 = actionType;
        }
        if (actionType2 != null) {
            Boolean isFromLibrary = item.getIsFromLibrary();
            Boolean bool = Boolean.TRUE;
            SearchEvent.TargetType targetType = C19981l.m26521c(isFromLibrary, bool) ? SearchEvent.TargetType.ForceTouch : SearchEvent.TargetType.ContentListItem;
            String id2 = item.getId();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put("id", item.getId());
            map.put("locationType", "ContentListItem");
            map.put("locationPosition", Integer.valueOf(i10));
            if (C19981l.m26521c(item.getIsFromLibrary(), bool)) {
                map.put("id", "libraryItem");
                map.put("name", "libraryItem");
                map.put("kind", "libraryItem");
                map.put(AMSException.ErrorDescription, "libraryItem");
            } else {
                map.put("name", item.getTitle());
                C3931c.c cVar = C3931c.Companion;
                int contentType2 = item.getContentType();
                cVar.getClass();
                map.put("kind", C3931c.c.m6024a(contentType2));
            }
            arrayList.add(map);
            if (C19981l.m26521c(item.getIsFromLibrary(), bool)) {
                HashMap map2 = new HashMap();
                map2.put("id", item.getId());
                map2.put("locationType", EnumC13331b.ACTION_CONTEXT_BUTTON);
                map2.put("locationPosition", Integer.valueOf(i10));
                map2.put("name", "addToLibrary");
                arrayList.add(map2);
            }
            HashMap map3 = new HashMap();
            if (C19981l.m26521c(item.getIsFromLibrary(), bool)) {
                map3.put("kind", "libraryItem");
                map3.put("artistName", "libraryItem");
                map3.put("lyricSnippet", "libraryItem");
                C3931c.Companion.getClass();
                if (C3931c.c.m6026c(item)) {
                    map3.put("playType", "libraryItem");
                }
            } else {
                C3931c.c cVar2 = C3931c.Companion;
                int contentType3 = item.getContentType();
                cVar2.getClass();
                String strM6024a = C3931c.c.m6024a(contentType3);
                if (strM6024a == null) {
                    strM6024a = PlaybackSource.UNKNOWN;
                }
                map3.put("kind", strM6024a);
                if (C3931c.c.m6026c(item)) {
                    map3.put("playType", "trackSelection");
                }
                String strM6025b = C3931c.c.m6025b(item);
                if (strM6025b == null) {
                    strM6025b = "";
                }
                map3.put("artistName", strM6025b);
                Meta meta = item.getMeta();
                List<Snippet> snippets = meta != null ? meta.getSnippets() : null;
                List<Snippet> list = snippets;
                if (list == null || list.isEmpty() || (text = snippets.get(0).getText()) == null || C1708A.m2860Q(text)) {
                    map3.put("lyricSnippet", "");
                } else {
                    String text2 = snippets.get(0).getText();
                    map3.put("lyricSnippet", text2 != null ? text2 : "");
                }
            }
            EnumC13331b.m16902I(this.f5278W, actionType2, targetType, id2, null, arrayList, map3, C19981l.m26521c(item.getIsFromLibrary(), bool) ? "libraryItem" : item.getId());
        }
        if (view instanceof SearchView) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("key_show_keyboard_automatically", true);
            DialogHostFragmentKt.m15262e(view, bundle2);
            C3671p.m5699p(C4360Q.m6690a(view), R.id.hints_search_fragment, bundle2, null, null, 12);
            return;
        }
        if (item instanceof EditorialItem) {
            m2735x0(item);
            return;
        }
        C1631f.a aVar = new C1631f.a();
        boolean zM26521c = C19981l.m26521c(item.getIsFromLibrary(), Boolean.TRUE);
        aVar.f5283a = zM26521c;
        m2736y0(item.toCollectionItemView(null), view, i10, new C1631f(zM26521c));
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: p0 */
    public final boolean mo2720p0() {
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: q */
    public final boolean mo2721q(MediaEntity item, View view, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        return mo15846s(i10, view, item.toCollectionItemView(null));
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: a */
    public final void mo2717a(String str) {
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: g */
    public final void mo2718g(MediaEntity mediaEntity, View view, int i10) {
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: u */
    public final void mo2722u(MediaEntity mediaEntity, View view, int i10) {
    }
}
