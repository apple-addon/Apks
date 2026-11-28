package com.apple.android.music.library2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3373g;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.player.L0;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import java.util.Objects;
import kotlin.Unit;
import p338q8.AbstractC5866e;
import p338q8.H4;
import p338q8.Ia;
import p338q8.Kb;
import p338q8.W1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f44302b;

    public /* synthetic */ y(BaseActivityFragment baseActivityFragment, int i10) {
        this.f44301a = i10;
        this.f44302b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ViewDataBinding viewDataBindingO;
        ViewDataBinding viewDataBinding;
        View view;
        AbstractC5866e abstractC5866e;
        Kb kb2;
        Ia ia2;
        W1 w10;
        int i10 = 0;
        int i11 = 1;
        BaseActivityFragment baseActivityFragment = this.f44302b;
        switch (this.f44301a) {
            case 0:
                final Q7.e eVar = (Q7.e) obj;
                int i12 = LibraryTabbedContentFragment.f44138W;
                final LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) baseActivityFragment;
                if (libraryTabbedContentFragment.getLibraryViewModel().getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    Q7.e.a aVar = eVar != null ? eVar.f15698a : null;
                    int i13 = aVar == null ? -1 : LibraryTabbedContentFragment.a.f44159b[aVar.ordinal()];
                    if (i13 != -1 && i13 != 1 && i13 != 2 && i13 != 3 && i13 != 4) {
                        throw new p020ai.n();
                    }
                    Context context = libraryTabbedContentFragment.getContext();
                    if (context == null) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        context = AppleMusicApplication.a.a();
                    }
                    H4 h10 = libraryTabbedContentFragment.f44151f;
                    if (h10 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    FrameLayout bannerHost = h10.f70081X;
                    kotlin.jvm.internal.l.f(bannerHost, "bannerHost");
                    if (bannerHost.getChildCount() != 0) {
                        H4 h11 = libraryTabbedContentFragment.f44151f;
                        if (h11 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        FrameLayout bannerHost2 = h11.f70081X;
                        kotlin.jvm.internal.l.f(bannerHost2, "bannerHost");
                        View viewA = p468x2.K.a(bannerHost2);
                        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                        viewDataBindingO = ViewDataBinding.o(viewA);
                    } else {
                        viewDataBindingO = null;
                    }
                    Q7.e.a aVar2 = eVar != null ? eVar.f15698a : null;
                    int i14 = aVar2 == null ? -1 : LibraryTabbedContentFragment.a.f44159b[aVar2.ordinal()];
                    if (i14 == -1) {
                        viewDataBinding = null;
                    } else if (i14 != 1) {
                        int i15 = R.color.transfer_progress_bar;
                        if (i14 == 2) {
                            if (viewDataBindingO instanceof Kb) {
                                kb2 = (Kb) viewDataBindingO;
                            } else {
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                                H4 h12 = libraryTabbedContentFragment.f44151f;
                                if (h12 == null) {
                                    kotlin.jvm.internal.l.m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflaterFrom, R.layout.progress_banner, h12.f70081X, false, androidx.databinding.g.f30585b);
                                kotlin.jvm.internal.l.d(viewDataBindingD);
                                kb2 = (Kb) viewDataBindingD;
                            }
                            kb2.o0(context.getResources().getDimension(R.dimen.endMargin));
                            kb2.q0(eVar.f15699b);
                            Float f10 = eVar.f15703f;
                            kb2.r0(f10);
                            viewDataBinding = kb2;
                            if (f10 != null) {
                                if (f10.floatValue() > 0.0f) {
                                    i15 = R.color.label_color;
                                }
                                kb2.p0(i15);
                                viewDataBinding = kb2;
                            }
                        } else if (i14 == 3) {
                            if (viewDataBindingO instanceof Ia) {
                                ia2 = (Ia) viewDataBindingO;
                            } else {
                                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
                                H4 h13 = libraryTabbedContentFragment.f44151f;
                                if (h13 == null) {
                                    kotlin.jvm.internal.l.m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingD2 = androidx.databinding.g.d(layoutInflaterFrom2, R.layout.offline_banner, h13.f70081X, false, androidx.databinding.g.f30585b);
                                kotlin.jvm.internal.l.d(viewDataBindingD2);
                                ia2 = (Ia) viewDataBindingD2;
                            }
                            ia2.o0(context.getResources().getDimension(R.dimen.endMargin));
                            ia2.setTitle(eVar.f15699b);
                            ia2.q0(eVar.f15701d);
                            ia2.p0(R.color.transfer_progress_bar);
                            viewDataBinding = ia2;
                        } else if (i14 != 4) {
                            Objects.toString(eVar.f15698a);
                            viewDataBinding = viewDataBindingO;
                        } else {
                            if (viewDataBindingO instanceof W1) {
                                w10 = (W1) viewDataBindingO;
                            } else {
                                LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(context);
                                H4 h14 = libraryTabbedContentFragment.f44151f;
                                if (h14 == null) {
                                    kotlin.jvm.internal.l.m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingD3 = androidx.databinding.g.d(layoutInflaterFrom3, R.layout.completion_banner, h14.f70081X, false, androidx.databinding.g.f30585b);
                                kotlin.jvm.internal.l.d(viewDataBindingD3);
                                w10 = (W1) viewDataBindingD3;
                            }
                            w10.r0(context.getResources().getDimension(R.dimen.endMargin));
                            w10.setTitle(eVar.f15699b);
                            w10.setDescription(eVar.f15701d);
                            w10.p0(eVar.f15702e);
                            w10.o0(new View.OnClickListener() { // from class: com.apple.android.music.library2.v
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = LibraryTabbedContentFragment.f44138W;
                                    ((ActionBannerViewModel) libraryTabbedContentFragment.f44155k.getValue()).dismissBanner();
                                    Q7.e eVar2 = eVar;
                                    p308oi.a<Unit> aVar3 = eVar2.f15704g;
                                    if (aVar3 != null) {
                                        aVar3.invoke();
                                    }
                                    com.apple.android.music.metrics.b.u(view2.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, eVar2.f15706i, null, null, null, null, eVar2.f15699b);
                                }
                            });
                            w10.q0(new ViewOnClickListenerC3664w(eVar, i10));
                            viewDataBinding = w10;
                        }
                    } else {
                        if (viewDataBindingO instanceof AbstractC5866e) {
                            abstractC5866e = (AbstractC5866e) viewDataBindingO;
                        } else {
                            LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(context);
                            H4 h15 = libraryTabbedContentFragment.f44151f;
                            if (h15 == null) {
                                kotlin.jvm.internal.l.m("binding");
                                throw null;
                            }
                            ViewDataBinding viewDataBindingD4 = androidx.databinding.g.d(layoutInflaterFrom4, R.layout.action_banner, h15.f70081X, false, androidx.databinding.g.f30585b);
                            kotlin.jvm.internal.l.d(viewDataBindingD4);
                            abstractC5866e = (AbstractC5866e) viewDataBindingD4;
                        }
                        abstractC5866e.r0(context.getResources().getDimension(R.dimen.endMargin));
                        abstractC5866e.v0(context.getResources().getDimension(R.dimen.tooltip_symbol_height));
                        abstractC5866e.s0(context.getResources().getDimension(R.dimen.tooltip_symbol_height));
                        abstractC5866e.t0(context.getDrawable(eVar.f15700c));
                        abstractC5866e.u0(Integer.valueOf(context.getColor(R.color.secondary_label_color)));
                        abstractC5866e.setTitle(eVar.f15699b);
                        abstractC5866e.setDescription(eVar.f15701d);
                        abstractC5866e.p0(eVar.f15702e);
                        abstractC5866e.o0(new ViewOnClickListenerC3373g(eVar, i11, libraryTabbedContentFragment));
                        abstractC5866e.q0(new View.OnClickListener() { // from class: com.apple.android.music.library2.z
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i16 = LibraryTabbedContentFragment.f44138W;
                                Context context2 = view2.getContext();
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                                Q7.e eVar2 = eVar;
                                com.apple.android.music.metrics.b.u(context2, clickTargetType, clickActionType, "Close", null, null, null, null, eVar2.f15699b);
                                p308oi.a<Unit> aVar3 = eVar2.f15705h;
                                if (aVar3 != null) {
                                    aVar3.invoke();
                                }
                            }
                        });
                        viewDataBinding = abstractC5866e;
                    }
                    ViewParent parent = (viewDataBinding == null || (view = viewDataBinding.f30564d) == null) ? null : view.getParent();
                    H4 h16 = libraryTabbedContentFragment.f44151f;
                    if (h16 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    if (kotlin.jvm.internal.l.c(parent, h16.f70081X)) {
                        return;
                    }
                    H4 h17 = libraryTabbedContentFragment.f44151f;
                    if (h17 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    h17.f70081X.removeAllViews();
                    if (viewDataBinding != null) {
                        H4 h18 = libraryTabbedContentFragment.f44151f;
                        if (h18 != null) {
                            h18.f70081X.addView(viewDataBinding.f30564d);
                            return;
                        } else {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            case 1:
                T0 radioStationQueryResult = (T0) obj;
                BannerTargetLocation bannerTargetLocation = com.apple.android.music.radio2.w.f48228U;
                kotlin.jvm.internal.l.g(radioStationQueryResult, "radioStationQueryResult");
                U0 u9 = radioStationQueryResult.f40702a;
                if ((u9 != null ? com.apple.android.music.radio2.w.a.f48241a[u9.ordinal()] : -1) != 1) {
                    Objects.toString(u9);
                    return;
                }
                MediaEntity mediaEntity = (MediaEntity) radioStationQueryResult.f40704c;
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                    Context contextRequireContext = ((com.apple.android.music.radio2.w) baseActivityFragment).requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    L0.G(contextRequireContext, collectionItemView, true);
                    return;
                }
                return;
            default:
                Search2ResultsPagerFragment.I1((Search2ResultsPagerFragment) baseActivityFragment, (T0) obj);
                return;
        }
    }
}
