package Ga;

import Gj.A;
import M9.p;
import O4.Q;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.S0;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.EditorialItem;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends e implements S0 {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f5239X = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final RecentlySearchedFragment f5240W;

    public d(RecentlySearchedFragment recentlySearchedFragment) {
        super(recentlySearchedFragment, false);
        this.f5240W = recentlySearchedFragment;
    }

    @Override // com.apple.android.music.common.S0
    public final void A(MediaEntity item, View view) {
        l.g(item, "item");
        item.toCollectionItemView(null);
    }

    @Override // com.apple.android.music.common.S0
    public final void j(MediaEntity item, View view, int i10, Bundle bundle) {
        RecentlySearchedFragment recentlySearchedFragment;
        SearchEvent.ActionType actionType;
        SearchViewModel<Object> searchViewModel;
        SearchEvent.ActionType actionType2;
        String text;
        l.g(item, "item");
        l.g(view, "view");
        int contentType = item.getContentType();
        if (contentType == 26 || contentType == 27 || contentType == 30 || contentType == 33 || contentType == 37) {
            recentlySearchedFragment = this.f5240W;
            if (recentlySearchedFragment != null && (searchViewModel = recentlySearchedFragment.f2844c0) != null) {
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
                                            z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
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
                recentlySearchedFragment = this.f5240W;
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
            SearchEvent.TargetType targetType = l.c(isFromLibrary, bool) ? SearchEvent.TargetType.ForceTouch : SearchEvent.TargetType.ContentListItem;
            String id2 = item.getId();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put("id", item.getId());
            map.put("locationType", "ContentListItem");
            map.put("locationPosition", Integer.valueOf(i10));
            if (l.c(item.getIsFromLibrary(), bool)) {
                map.put("id", "libraryItem");
                map.put("name", "libraryItem");
                map.put("kind", "libraryItem");
                map.put(AMSException.ErrorDescription, "libraryItem");
            } else {
                map.put("name", item.getTitle());
                N8.c.C0128c c0128c = N8.c.Companion;
                int contentType2 = item.getContentType();
                c0128c.getClass();
                map.put("kind", N8.c.C0128c.a(contentType2));
            }
            arrayList.add(map);
            if (l.c(item.getIsFromLibrary(), bool)) {
                HashMap map2 = new HashMap();
                map2.put("id", item.getId());
                map2.put("locationType", com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
                map2.put("locationPosition", Integer.valueOf(i10));
                map2.put("name", "addToLibrary");
                arrayList.add(map2);
            }
            HashMap map3 = new HashMap();
            if (l.c(item.getIsFromLibrary(), bool)) {
                map3.put("kind", "libraryItem");
                map3.put("artistName", "libraryItem");
                map3.put("lyricSnippet", "libraryItem");
                N8.c.Companion.getClass();
                if (N8.c.C0128c.c(item)) {
                    map3.put("playType", "libraryItem");
                }
            } else {
                N8.c.C0128c c0128c2 = N8.c.Companion;
                int contentType3 = item.getContentType();
                c0128c2.getClass();
                String strA = N8.c.C0128c.a(contentType3);
                if (strA == null) {
                    strA = PlaybackSource.UNKNOWN;
                }
                map3.put("kind", strA);
                if (N8.c.C0128c.c(item)) {
                    map3.put("playType", "trackSelection");
                }
                String strB = N8.c.C0128c.b(item);
                if (strB == null) {
                    strB = "";
                }
                map3.put("artistName", strB);
                Meta meta = item.getMeta();
                List<Snippet> snippets = meta != null ? meta.getSnippets() : null;
                List<Snippet> list = snippets;
                if (list == null || list.isEmpty() || (text = snippets.get(0).getText()) == null || A.Q(text)) {
                    map3.put("lyricSnippet", "");
                } else {
                    String text2 = snippets.get(0).getText();
                    map3.put("lyricSnippet", text2 != null ? text2 : "");
                }
            }
            com.apple.android.music.metrics.b.I(this.f5240W, actionType2, targetType, id2, null, arrayList, map3, l.c(item.getIsFromLibrary(), bool) ? "libraryItem" : item.getId());
        }
        if (view instanceof SearchView) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("key_show_keyboard_automatically", true);
            DialogHostFragmentKt.e(view, bundle2);
            p.p(Q.a(view), R.id.hints_search_fragment, bundle2, null, null, 12);
            return;
        }
        if (item instanceof EditorialItem) {
            x0(item);
            return;
        }
        f.a aVar = new f.a();
        boolean zC = l.c(item.getIsFromLibrary(), Boolean.TRUE);
        aVar.f5245a = zC;
        y0(item.toCollectionItemView(null), view, i10, new f(zC));
    }

    @Override // com.apple.android.music.common.r
    public final boolean p0() {
        return true;
    }

    @Override // com.apple.android.music.common.S0
    public final boolean q(MediaEntity item, View view, int i10, Bundle bundle) {
        l.g(item, "item");
        l.g(view, "view");
        return s(i10, view, item.toCollectionItemView(null));
    }

    @Override // com.apple.android.music.common.S0
    public final void a(String str) {
    }

    @Override // com.apple.android.music.common.S0
    public final void g(MediaEntity mediaEntity, View view, int i10) {
    }

    @Override // com.apple.android.music.common.S0
    public final void u(MediaEntity mediaEntity, View view, int i10) {
    }
}
