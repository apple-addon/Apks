package Ga;

import C9.C1012e;
import F9.g;
import F9.o;
import J3.B;
import M9.p;
import M9.s;
import Nj.C1699g;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SearchHint;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.navigation.deeplink.C3838g;
import com.apple.android.music.player.L0;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;
import p202ja.C5120i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class e extends r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f5241T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final BitSet f5242U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final BaseActivityFragment f5243V;

    public e(BaseActivityFragment baseActivityFragment, boolean z10) {
        super(baseActivityFragment.getContext(), null);
        this.f5242U = new BitSet(2);
        this.f5241T = z10;
        this.f5243V = baseActivityFragment;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (this.f41695b != null) {
            BitSet bitSet = this.f5242U;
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
                this.f41695b.E(C1012e.i(collectionItemView), null, -1);
                return;
            }
            if (bitSet.get(i10)) {
                bitSet.clear(i10);
                List list2 = Collections.EMPTY_LIST;
                if (collectionItemView == null || collectionItemView.getContentType() == 35) {
                    return;
                }
                collectionItemView.getTitle();
                this.f41695b.n(C1012e.i(collectionItemView), null);
                return;
            }
            bitSet.clear(i10);
            List list3 = Collections.EMPTY_LIST;
            if (collectionItemView == null || collectionItemView.getContentType() == 35) {
                return;
            }
            collectionItemView.getTitle();
            this.f41695b.n(C1012e.i(collectionItemView), null);
        }
    }

    @Override // com.apple.android.music.common.r
    public final void i0(Z6.f fVar) {
        this.f41694a = fVar;
    }

    @Override // com.apple.android.music.common.r
    public final boolean l0() {
        return true;
    }

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int i10) {
        Z6.f fVar;
        if (this.f41695b != null && (fVar = this.f41694a) != null) {
            fVar.getItemAtIndex(i10);
        }
        return this.f5242U.get(i10);
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return this.f5241T;
    }

    @Override // com.apple.android.music.common.r
    public final boolean n0(CollectionItemView collectionItemView) {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            return false;
        }
        if (collectionItemView.getContentType() == 6 && collectionItemView.isInLibrary()) {
            return true;
        }
        return super.n0(collectionItemView);
    }

    public final void w0(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return;
        }
        p144gc.d dVarD = p144gc.d.d();
        BaseActivity baseActivityK = K();
        dVarD.getClass();
        if (!p144gc.d.f(baseActivityK)) {
            p144gc.d dVarD2 = p144gc.d.d();
            BaseActivity baseActivityK2 = K();
            dVarD2.getClass();
            p144gc.d.i(baseActivityK2);
            return;
        }
        BaseActivity baseActivityK3 = K();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.u(baseActivityK3, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, B.b("addTo", "Library"), null, "swipeMenu");
        o.a((BaseContentItem) collectionItemView, K());
    }

    public final void x0(MediaEntity mediaEntity) {
        BaseActivity baseActivityK;
        String url = mediaEntity.getUrl();
        if (url == null || url.isEmpty() || (baseActivityK = K()) == null) {
            return;
        }
        Bundle bundleD = g.d("titleOfPage", (mediaEntity.getAttributes() == null || mediaEntity.getAttributes().getEditorialNotes() == null || mediaEntity.getAttributes().getEditorialNotes().getName() == null) ? "" : mediaEntity.getAttributes().getEditorialNotes().getName());
        Uri uri = Uri.parse(url);
        C3836e c3836e = C3836e.f45607a;
        l.g(uri, "uri");
        C1699g.c(E.a.g(baseActivityK), null, null, new C3838g(uri, baseActivityK, false, bundleD, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    public final void y0(CollectionItemView collectionItemView, View view, int i10, f fVar) {
        SearchEvent.ActionType actionType;
        View view2;
        s.a aVarG;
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
        BaseActivityFragment baseActivityFragment = this.f5243V;
        if (contentType2 == 1 || contentType2 == 2) {
            if (this.f41695b == null) {
                L0.u(collectionItemView, K(), new Pair[0]);
            }
        } else if (contentType2 != 6) {
            boolean z10 = this.f5241T;
            if (contentType2 == 27 || contentType2 == 30) {
                if (this.f41695b == null) {
                    if (z10) {
                        L0.u(collectionItemView, K(), new Pair[0]);
                    } else {
                        a0(collectionItemView, view, i10, null);
                    }
                }
            } else if (contentType2 != 33) {
                if (contentType2 == 11 || contentType2 == 12) {
                    r.V(view, G(K(), R.id.curator_label_fragment, collectionItemView, null, view));
                } else if (contentType2 == 14) {
                    if (this.f41695b == null) {
                        L0.u(collectionItemView, K(), new Pair[0]);
                    }
                } else if (contentType2 == 15) {
                    if (collectionItemView.getContentType() == 15) {
                        actionType = SearchEvent.ActionType.trending;
                    }
                    if (collectionItemView instanceof SearchHint) {
                        Bundle bundle = new Bundle();
                        DialogHostFragmentKt.e(view, bundle);
                        p.o(view, R.id.results_search_fragment, bundle);
                        return;
                    } else if (actionType != null) {
                        SearchLandingFragment.l.getClass();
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
                            DialogHostFragmentKt.e(view, bundle2);
                            p.o(view, R.id.results_search_fragment, bundle2);
                            return;
                        } else if (actionType != null) {
                            SearchLandingFragment.l.getClass();
                        }
                    } else if (contentType2 == 23) {
                        C5120i0 c5120i0 = C5120i0.f60834a;
                        C5120i0.h().h(C5120i0.f60839f, Boolean.FALSE);
                        n(i10, view, collectionItemView);
                    } else if (contentType2 != 41) {
                        if (contentType2 != 42) {
                            a0(collectionItemView, view, i10, null);
                        } else if (this.f41695b == null) {
                            L0.u(collectionItemView, K(), new Pair[0]);
                        }
                    }
                }
            } else if (z10 && (collectionItemView instanceof BaseShow)) {
                g0(collectionItemView, K(), false, view);
            } else {
                a0(collectionItemView, view, i10, null);
            }
        } else {
            BaseActivity baseActivityK = K();
            if (((BaseContentItem) collectionItemView).isStrictLibraryInstance() && fVar.f5244a) {
                aVarG = G(baseActivityK, R.id.library_details_fragment, collectionItemView, null, view);
                String title = collectionItemView.getTitle();
                Bundle bundle3 = aVarG.f12367a;
                bundle3.putString("intent_key_library_detail_title", title);
                bundle3.putBoolean("intent_key_show_albums", true);
                bundle3.putInt("intent_key_show_albums_for_type", 6);
                view2 = view;
            } else {
                view2 = view;
                aVarG = G(baseActivityK, (this.f41695b == null || !DialogHostFragmentKt.d(view)) ? R.id.artist_fragment : R.id.generic_profile_fragment_legacy, collectionItemView, null, view2);
            }
            r.V(view2, aVarG);
        }
        baseActivityFragment.dismissKeyboard();
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        y0(collectionItemView, view, i10, new f(new f.a().f5245a));
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(View view, CollectionItemView collectionItemView) {
    }
}
