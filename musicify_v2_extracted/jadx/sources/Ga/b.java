package Ga;

import Gj.A;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.search.fragments.viewpager.v;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends e implements S0 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f5234W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final v f5235X;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5236a;

        static {
            int[] iArr = new int[SearchEvent.ActionType.values().length];
            try {
                iArr[SearchEvent.ActionType.play.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchEvent.ActionType.navigate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchEvent.ActionType.hint.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5236a = iArr;
        }
    }

    public b(boolean z10, v vVar) {
        super(vVar, z10);
        this.f5234W = z10;
        this.f5235X = vVar;
    }

    public static void z0(b bVar, MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        bVar.getClass();
        if (!((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary())) {
            bVar.w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            return;
        }
        com.apple.android.music.metrics.b.O(bVar.K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
        BaseActivity baseActivityK = bVar.K();
        l.f(baseActivityK, "getContext(...)");
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
        com.apple.android.music.download.controller.a.d(baseActivityK, (BaseContentItem) collectionItemView, false, 28);
    }

    @Override // com.apple.android.music.common.S0
    public final void A(MediaEntity item, View view) {
        l.g(item, "item");
        item.toCollectionItemView(null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0042. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0045. Please report as an issue. */
    @Override // com.apple.android.music.common.S0
    public final void j(MediaEntity item, View view, int i10, Bundle bundle) {
        SearchEvent.ActionType actionType;
        SearchEvent.ActionType actionType2;
        boolean z10;
        int i11;
        String text;
        String string;
        CustomSearchView customSearchView;
        CharSequence query;
        l.g(item, "item");
        l.g(view, "view");
        int contentType = item.getContentType();
        v vVar = this.f5235X;
        if (contentType == 14) {
            actionType = SearchEvent.ActionType.play;
            actionType2 = actionType;
        } else {
            if (contentType != 16) {
                if (contentType != 22) {
                    if (contentType != 30 && contentType != 33 && contentType != 37) {
                        if (contentType != 42) {
                            if (contentType != 45 && contentType != 26 && contentType != 27) {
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
                                                item.getContentType();
                                                break;
                                        }
                                        break;
                                }
                            }
                        }
                        actionType = SearchEvent.ActionType.play;
                    }
                    if (vVar != null) {
                        Boolean bool = Boolean.FALSE;
                        SearchViewModel<Object> searchViewModel = vVar.f2844c0;
                        if (searchViewModel != null) {
                            searchViewModel.setShowSearchKeyboardAutomatically(bool);
                        }
                    }
                    actionType = SearchEvent.ActionType.navigate;
                } else {
                    actionType = SearchEvent.ActionType.hint;
                }
                actionType2 = actionType;
            } else {
                z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
            }
            actionType2 = null;
        }
        boolean z11 = this.f5234W;
        if (actionType2 == null) {
            z10 = z11;
            i11 = i10;
        } else {
            int i12 = a.f5236a[actionType2.ordinal()];
            if (i12 == 1 || i12 == 2) {
                i11 = i10;
                SearchEvent.ActionType actionType3 = actionType2;
                SearchEvent.TargetType targetType = SearchEvent.TargetType.ContentListItem;
                String id2 = item.getId();
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                map.put("id", item.getId());
                map.put("locationType", targetType);
                map.put("locationPosition", Integer.valueOf(i11));
                if (z11) {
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
                HashMap map2 = new HashMap();
                if (z11) {
                    map2.put("kind", "libraryItem");
                    map2.put("artistName", "libraryItem");
                    map2.put("lyricSnippet", "libraryItem");
                    N8.c.Companion.getClass();
                    if (N8.c.C0128c.c(item)) {
                        map2.put("playType", "libraryItem");
                    }
                } else {
                    N8.c.C0128c c0128c2 = N8.c.Companion;
                    int contentType3 = item.getContentType();
                    c0128c2.getClass();
                    String strA = N8.c.C0128c.a(contentType3);
                    if (strA == null) {
                        strA = PlaybackSource.UNKNOWN;
                    }
                    map2.put("kind", strA);
                    if (N8.c.C0128c.c(item)) {
                        map2.put("playType", "trackSelection");
                    }
                    String strB = N8.c.C0128c.b(item);
                    if (strB == null) {
                        strB = "";
                    }
                    map2.put("artistName", strB);
                    Meta meta = item.getMeta();
                    List<Snippet> snippets = meta != null ? meta.getSnippets() : null;
                    List<Snippet> list = snippets;
                    if (list == null || list.isEmpty() || (text = snippets.get(0).getText()) == null || A.Q(text)) {
                        map2.put("lyricSnippet", "");
                    } else {
                        String text2 = snippets.get(0).getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        map2.put("lyricSnippet", text2);
                    }
                    String title = item.getTitle();
                    map2.put("name", title != null ? title : "");
                }
                z10 = z11;
                com.apple.android.music.metrics.b.I(vVar, actionType3, targetType, id2, null, arrayList, map2, item.getId());
            } else if (i12 != 3) {
                z10 = z11;
                i11 = i10;
            } else {
                boolean z12 = item instanceof Search2Hint;
                String displayTerm = z12 ? ((Search2Hint) item).getDisplayTerm() : null;
                SearchEvent.TargetType targetType2 = SearchEvent.TargetType.HintListItem;
                ArrayList arrayList2 = new ArrayList();
                HashMap map3 = new HashMap();
                map3.put("id", Search2Hint.SEARCH_HINT_LIST_ITEM_ID);
                map3.put("locationType", targetType2);
                map3.put("locationPosition", Integer.valueOf(i10));
                if (z12) {
                    Search2Hint search2Hint = (Search2Hint) item;
                    map3.put("name", search2Hint.getDisplayTerm());
                    map3.put("modelSource", search2Hint.getSource());
                }
                map3.put("kind", "search");
                arrayList2.add(map3);
                String str = displayTerm;
                com.apple.android.music.metrics.b.I(vVar, actionType2, targetType2, str, null, arrayList2, null, Search2Hint.SEARCH_HINT_LIST_ITEM_ID);
                HashMap map4 = new HashMap();
                if (vVar instanceof C4063b) {
                    ComponentCallbacksC2867o parentFragment = ((C4063b) vVar).getParentFragment();
                    ComponentCallbacksC2867o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                    if (!(parentFragment2 instanceof SearchActivityBaseFragment) || (customSearchView = ((SearchActivityBaseFragment) parentFragment2).f48950b) == null || (query = customSearchView.getQuery()) == null) {
                        string = null;
                    } else {
                        string = query.toString();
                    }
                } else {
                    string = null;
                }
                map4.put("searchPrefix", string);
                com.apple.android.music.metrics.b.J(K(), str, str, SearchEvent.ActionType.hint, i10, map4, null);
                i11 = i10;
                z10 = z11;
            }
        }
        new f.a().f5245a = z10;
        y0(item.toCollectionItemView(null), view, i11, new f(z10));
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
