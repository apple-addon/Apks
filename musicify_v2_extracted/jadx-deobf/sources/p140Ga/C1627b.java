package p140Ga;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.viewpager.AbstractC14739v;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p282N8.C3931c;

/* JADX INFO: renamed from: Ga.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1627b extends C1630e implements InterfaceC11585S0 {

    /* JADX INFO: renamed from: W */
    public final boolean f5272W;

    /* JADX INFO: renamed from: X */
    public final AbstractC14739v f5273X;

    /* JADX INFO: renamed from: Ga.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5274a;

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
            f5274a = iArr;
        }
    }

    public C1627b(boolean z10, AbstractC14739v abstractC14739v) {
        super(abstractC14739v, z10);
        this.f5272W = z10;
        this.f5273X = abstractC14739v;
    }

    /* JADX INFO: renamed from: z0 */
    public static void m2723z0(C1627b c1627b, MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        c1627b.getClass();
        if (!((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary())) {
            c1627b.m2733w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            return;
        }
        EnumC13331b.m16908O(c1627b.m16067K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
        BaseActivity baseActivityM16067K = c1627b.m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
        C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
        C12357a.m16308d(baseActivityM16067K, (BaseContentItem) collectionItemView, false, 28);
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: A */
    public final void mo2716A(MediaEntity item, View view) {
        C19981l.m26525g(item, "item");
        item.toCollectionItemView(null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0042. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0045. Please report as an issue. */
    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: j */
    public final void mo2719j(MediaEntity item, View view, int i10, Bundle bundle) {
        SearchEvent.ActionType actionType;
        SearchEvent.ActionType actionType2;
        boolean z10;
        int i11;
        String text;
        String string;
        CustomSearchView customSearchView;
        CharSequence query;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        int contentType = item.getContentType();
        AbstractC14739v abstractC14739v = this.f5273X;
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
                    if (abstractC14739v != null) {
                        Boolean bool = Boolean.FALSE;
                        SearchViewModel<Object> searchViewModel = abstractC14739v.f2846c0;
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
                mo2737z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
            }
            actionType2 = null;
        }
        boolean z11 = this.f5272W;
        if (actionType2 == null) {
            z10 = z11;
            i11 = i10;
        } else {
            int i12 = a.f5274a[actionType2.ordinal()];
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
                    C3931c.c cVar = C3931c.Companion;
                    int contentType2 = item.getContentType();
                    cVar.getClass();
                    map.put("kind", C3931c.c.m6024a(contentType2));
                }
                arrayList.add(map);
                HashMap map2 = new HashMap();
                if (z11) {
                    map2.put("kind", "libraryItem");
                    map2.put("artistName", "libraryItem");
                    map2.put("lyricSnippet", "libraryItem");
                    C3931c.Companion.getClass();
                    if (C3931c.c.m6026c(item)) {
                        map2.put("playType", "libraryItem");
                    }
                } else {
                    C3931c.c cVar2 = C3931c.Companion;
                    int contentType3 = item.getContentType();
                    cVar2.getClass();
                    String strM6024a = C3931c.c.m6024a(contentType3);
                    if (strM6024a == null) {
                        strM6024a = PlaybackSource.UNKNOWN;
                    }
                    map2.put("kind", strM6024a);
                    if (C3931c.c.m6026c(item)) {
                        map2.put("playType", "trackSelection");
                    }
                    String strM6025b = C3931c.c.m6025b(item);
                    if (strM6025b == null) {
                        strM6025b = "";
                    }
                    map2.put("artistName", strM6025b);
                    Meta meta = item.getMeta();
                    List<Snippet> snippets = meta != null ? meta.getSnippets() : null;
                    List<Snippet> list = snippets;
                    if (list == null || list.isEmpty() || (text = snippets.get(0).getText()) == null || C1708A.m2860Q(text)) {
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
                EnumC13331b.m16902I(abstractC14739v, actionType3, targetType, id2, null, arrayList, map2, item.getId());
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
                EnumC13331b.m16902I(abstractC14739v, actionType2, targetType2, str, null, arrayList2, null, Search2Hint.SEARCH_HINT_LIST_ITEM_ID);
                HashMap map4 = new HashMap();
                if (abstractC14739v instanceof C14719b) {
                    ComponentCallbacksC9028o parentFragment = ((C14719b) abstractC14739v).getParentFragment();
                    ComponentCallbacksC9028o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                    if (!(parentFragment2 instanceof SearchActivityBaseFragment) || (customSearchView = ((SearchActivityBaseFragment) parentFragment2).f50316b) == null || (query = customSearchView.getQuery()) == null) {
                        string = null;
                    } else {
                        string = query.toString();
                    }
                } else {
                    string = null;
                }
                map4.put("searchPrefix", string);
                EnumC13331b.m16903J(m16067K(), str, str, SearchEvent.ActionType.hint, i10, map4, null);
                i11 = i10;
                z10 = z11;
            }
        }
        new C1631f.a().f5283a = z10;
        m2736y0(item.toCollectionItemView(null), view, i11, new C1631f(z10));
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
