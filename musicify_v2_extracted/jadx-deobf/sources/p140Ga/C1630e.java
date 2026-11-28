package p140Ga;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SearchHint;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.navigation.deeplink.C13399g;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p053C9.C0589e;
import p087E.C0911a;
import p118F9.C1361g;
import p118F9.C1369o;
import p195J3.C2446B;
import p262M9.C3671p;
import p262M9.C3674s;
import p292Nj.C4101g;
import p524Z6.InterfaceC8239f;
import p658gc.C18715d;
import p712ja.C19441i0;

/* JADX INFO: renamed from: Ga.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C1630e extends C11931r {

    /* JADX INFO: renamed from: T */
    public final boolean f5279T;

    /* JADX INFO: renamed from: U */
    public final BitSet f5280U;

    /* JADX INFO: renamed from: V */
    public final BaseActivityFragment f5281V;

    public C1630e(BaseActivityFragment baseActivityFragment, boolean z10) {
        super(baseActivityFragment.getContext(), null);
        this.f5280U = new BitSet(2);
        this.f5279T = z10;
        this.f5281V = baseActivityFragment;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: e */
    public final void mo2727e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (this.f42888b != null) {
            BitSet bitSet = this.f5280U;
            if (z10) {
                if (bitSet.get(i10)) {
                    return;
                }
                bitSet.set(i10);
                List list = Collections.EMPTY_LIST;
                if (collectionItemView == null || collectionItemView.getContentType() == 35) {
                    return;
                }
                collectionItemView.getTitle();
                this.f42888b.mo3667E(C0589e.m1173i(collectionItemView), null, -1);
                return;
            }
            if (bitSet.get(i10)) {
                bitSet.clear(i10);
                List list2 = Collections.EMPTY_LIST;
                if (collectionItemView == null || collectionItemView.getContentType() == 35) {
                    return;
                }
                collectionItemView.getTitle();
                this.f42888b.mo3689n(C0589e.m1173i(collectionItemView), null);
                return;
            }
            bitSet.clear(i10);
            List list3 = Collections.EMPTY_LIST;
            if (collectionItemView == null || collectionItemView.getContentType() == 35) {
                return;
            }
            collectionItemView.getTitle();
            this.f42888b.mo3689n(C0589e.m1173i(collectionItemView), null);
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: i0 */
    public final void mo2728i0(InterfaceC8239f interfaceC8239f) {
        this.f42887a = interfaceC8239f;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: l0 */
    public final boolean mo2729l0() {
        return true;
    }

    @Override // com.apple.android.music.common.C11931r, p747l7.InterfaceC20132b
    /* JADX INFO: renamed from: m */
    public final boolean mo2730m(int i10) {
        InterfaceC8239f interfaceC8239f;
        if (this.f42888b != null && (interfaceC8239f = this.f42887a) != null) {
            interfaceC8239f.getItemAtIndex(i10);
        }
        return this.f5280U.get(i10);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: m0 */
    public final boolean mo2731m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return this.f5279T;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: n0 */
    public final boolean mo2732n0(CollectionItemView collectionItemView) {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            return false;
        }
        if (collectionItemView.getContentType() == 6 && collectionItemView.isInLibrary()) {
            return true;
        }
        return super.mo2732n0(collectionItemView);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m2733w0(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return;
        }
        C18715d c18715dM24829d = C18715d.m24829d();
        BaseActivity baseActivityM16067K = m16067K();
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(baseActivityM16067K)) {
            C18715d c18715dM24829d2 = C18715d.m24829d();
            BaseActivity baseActivityM16067K2 = m16067K();
            c18715dM24829d2.getClass();
            C18715d.m24834i(baseActivityM16067K2);
            return;
        }
        BaseActivity baseActivityM16067K3 = m16067K();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16922u(baseActivityM16067K3, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, C2446B.m3848b("addTo", "Library"), null, "swipeMenu");
        C1369o.m2304a((BaseContentItem) collectionItemView, m16067K());
    }

    /* JADX INFO: renamed from: x0 */
    public final void m2735x0(MediaEntity mediaEntity) {
        BaseActivity baseActivityM16067K;
        String url = mediaEntity.getUrl();
        if (url == null || url.isEmpty() || (baseActivityM16067K = m16067K()) == null) {
            return;
        }
        Bundle bundleM2291d = C1361g.m2291d("titleOfPage", (mediaEntity.getAttributes() == null || mediaEntity.getAttributes().getEditorialNotes() == null || mediaEntity.getAttributes().getEditorialNotes().getName() == null) ? "" : mediaEntity.getAttributes().getEditorialNotes().getName());
        Uri uri = Uri.parse(url);
        C13397e c13397e = C13397e.f46855a;
        C19981l.m26525g(uri, "uri");
        C4101g.m6221c(C0911a.m1575g(baseActivityM16067K), null, null, new C13399g(uri, baseActivityM16067K, false, bundleM2291d, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX INFO: renamed from: y0 */
    public final void m2736y0(CollectionItemView collectionItemView, View view, int i10, C1631f c1631f) {
        SearchEvent.ActionType actionType;
        View view2;
        C3674s.a aVarMo16064G;
        int contentType = collectionItemView.getContentType();
        if (contentType != 8) {
            if (contentType != 9) {
                if (contentType != 11 && contentType != 12) {
                    if (contentType != 14) {
                        if (contentType != 30 && contentType != 33 && contentType != 37) {
                            if (contentType != 42) {
                                if (contentType != 45 && contentType != 26 && contentType != 27) {
                                    switch (contentType) {
                                        case 1:
                                        case 2:
                                            actionType = SearchEvent.ActionType.play;
                                            break;
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                            actionType = SearchEvent.ActionType.select;
                                            break;
                                        default:
                                            collectionItemView.getContentType();
                                            actionType = null;
                                            break;
                                    }
                                } else {
                                    actionType = SearchEvent.ActionType.select;
                                }
                            } else {
                                actionType = SearchEvent.ActionType.play;
                            }
                        } else {
                            actionType = SearchEvent.ActionType.select;
                        }
                    } else {
                        actionType = SearchEvent.ActionType.play;
                    }
                } else {
                    actionType = SearchEvent.ActionType.select;
                }
            } else {
                actionType = SearchEvent.ActionType.play;
            }
        } else {
            actionType = SearchEvent.ActionType.select;
        }
        int contentType2 = collectionItemView.getContentType();
        BaseActivityFragment baseActivityFragment = this.f5281V;
        if (contentType2 == 1 || contentType2 == 2) {
            if (this.f42888b == null) {
                C13606L0.m17246u(collectionItemView, m16067K(), new Pair[0]);
            }
        } else if (contentType2 != 6) {
            boolean z10 = this.f5279T;
            if (contentType2 == 27 || contentType2 == 30) {
                if (this.f42888b == null) {
                    if (z10) {
                        C13606L0.m17246u(collectionItemView, m16067K(), new Pair[0]);
                    } else {
                        m16077a0(collectionItemView, view, i10, null);
                    }
                }
            } else if (contentType2 != 33) {
                if (contentType2 == 11 || contentType2 == 12) {
                    C11931r.m16057V(view, mo16064G(m16067K(), R.id.curator_label_fragment, collectionItemView, null, view));
                } else if (contentType2 == 14) {
                    if (this.f42888b == null) {
                        C13606L0.m17246u(collectionItemView, m16067K(), new Pair[0]);
                    }
                } else if (contentType2 == 15) {
                    if (collectionItemView.getContentType() == 15) {
                        actionType = SearchEvent.ActionType.trending;
                    }
                    if (collectionItemView instanceof SearchHint) {
                        Bundle bundle = new Bundle();
                        DialogHostFragmentKt.m15262e(view, bundle);
                        C3671p.m5698o(view, R.id.results_search_fragment, bundle);
                        return;
                    } else if (actionType != null) {
                        SearchLandingFragment.f50202l.getClass();
                    }
                } else if (contentType2 != 18 && contentType2 != 19) {
                    if (contentType2 == 22) {
                        if (view instanceof LinearLayout) {
                            actionType = SearchEvent.ActionType.recent;
                        } else {
                            actionType = SearchEvent.ActionType.hint;
                            if (baseActivityFragment instanceof SearchLandingFragment) {
                                ((SearchLandingFragment) baseActivityFragment).getClass();
                            }
                        }
                        if (collectionItemView.getContentType() == 15) {
                            actionType = SearchEvent.ActionType.trending;
                        }
                        if (collectionItemView instanceof SearchHint) {
                            Bundle bundle2 = new Bundle();
                            DialogHostFragmentKt.m15262e(view, bundle2);
                            C3671p.m5698o(view, R.id.results_search_fragment, bundle2);
                            return;
                        } else if (actionType != null) {
                            SearchLandingFragment.f50202l.getClass();
                        }
                    } else if (contentType2 == 23) {
                        C19441i0 c19441i0 = C19441i0.f62417a;
                        C19441i0.m25796h().m25683h(C19441i0.f62422f, Boolean.FALSE);
                        mo15844n(i10, view, collectionItemView);
                    } else if (contentType2 != 41) {
                        if (contentType2 != 42) {
                            m16077a0(collectionItemView, view, i10, null);
                        } else if (this.f42888b == null) {
                            C13606L0.m17246u(collectionItemView, m16067K(), new Pair[0]);
                        }
                    }
                }
            } else if (z10 && (collectionItemView instanceof BaseShow)) {
                m16084g0(collectionItemView, m16067K(), false, view);
            } else {
                m16077a0(collectionItemView, view, i10, null);
            }
        } else {
            BaseActivity baseActivityM16067K = m16067K();
            if (((BaseContentItem) collectionItemView).isStrictLibraryInstance() && c1631f.f5282a) {
                aVarMo16064G = mo16064G(baseActivityM16067K, R.id.library_details_fragment, collectionItemView, null, view);
                String title = collectionItemView.getTitle();
                Bundle bundle3 = aVarMo16064G.f12519a;
                bundle3.putString("intent_key_library_detail_title", title);
                bundle3.putBoolean("intent_key_show_albums", true);
                bundle3.putInt("intent_key_show_albums_for_type", 6);
                view2 = view;
            } else {
                view2 = view;
                aVarMo16064G = mo16064G(baseActivityM16067K, (this.f42888b == null || !DialogHostFragmentKt.m15261d(view)) ? R.id.artist_fragment : R.id.generic_profile_fragment_legacy, collectionItemView, null, view2);
            }
            C11931r.m16057V(view2, aVarMo16064G);
        }
        baseActivityFragment.dismissKeyboard();
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        m2736y0(collectionItemView, view, i10, new C1631f(new C1631f.a().f5283a));
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: x */
    public final void mo2734x(View view, CollectionItemView collectionItemView) {
    }
}
