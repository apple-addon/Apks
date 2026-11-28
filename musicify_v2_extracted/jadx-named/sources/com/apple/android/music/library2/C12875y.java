package com.apple.android.music.library2;

import ai.C8537n;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11385g;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.radio2.C14262w;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4746e;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21993H4;
import p829q8.AbstractC22016Ia;
import p829q8.AbstractC22051Kb;
import p829q8.AbstractC22244W1;
import p829q8.AbstractC22382e;
import p943x2.C24867K;

/* JADX INFO: renamed from: com.apple.android.music.library2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12875y implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45530a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f45531b;

    public /* synthetic */ C12875y(BaseActivityFragment baseActivityFragment, int i10) {
        this.f45530a = i10;
        this.f45531b = baseActivityFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ViewDataBinding viewDataBindingM11676o;
        ViewDataBinding viewDataBinding;
        View view;
        AbstractC22382e abstractC22382e;
        AbstractC22051Kb abstractC22051Kb;
        AbstractC22016Ia abstractC22016Ia;
        AbstractC22244W1 abstractC22244W1;
        int i10 = 0;
        int i11 = 1;
        BaseActivityFragment baseActivityFragment = this.f45531b;
        switch (this.f45530a) {
            case 0:
                final C4746e c4746e = (C4746e) obj;
                int i12 = LibraryTabbedContentFragment.f45366W;
                final LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) baseActivityFragment;
                if (libraryTabbedContentFragment.getLibraryViewModel().getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    C4746e.a aVar = c4746e != null ? c4746e.f15894a : null;
                    int i13 = aVar == null ? -1 : LibraryTabbedContentFragment.C12808a.f45388b[aVar.ordinal()];
                    if (i13 != -1 && i13 != 1 && i13 != 2 && i13 != 3 && i13 != 4) {
                        throw new C8537n();
                    }
                    Context context = libraryTabbedContentFragment.getContext();
                    if (context == null) {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        context = AppleMusicApplication.C10541a.m15193a();
                    }
                    AbstractC21993H4 abstractC21993H4 = libraryTabbedContentFragment.f45379f;
                    if (abstractC21993H4 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    FrameLayout bannerHost = abstractC21993H4.f71789X;
                    C19981l.m26524f(bannerHost, "bannerHost");
                    if (bannerHost.getChildCount() != 0) {
                        AbstractC21993H4 abstractC21993H5 = libraryTabbedContentFragment.f45379f;
                        if (abstractC21993H5 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        FrameLayout bannerHost2 = abstractC21993H5.f71789X;
                        C19981l.m26524f(bannerHost2, "bannerHost");
                        View viewM30968a = C24867K.m30968a(bannerHost2);
                        DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                        viewDataBindingM11676o = ViewDataBinding.m11676o(viewM30968a);
                    } else {
                        viewDataBindingM11676o = null;
                    }
                    C4746e.a aVar2 = c4746e != null ? c4746e.f15894a : null;
                    int i14 = aVar2 == null ? -1 : LibraryTabbedContentFragment.C12808a.f45388b[aVar2.ordinal()];
                    if (i14 == -1) {
                        viewDataBinding = null;
                    } else if (i14 != 1) {
                        int i15 = R.color.transfer_progress_bar;
                        if (i14 == 2) {
                            if (viewDataBindingM11676o instanceof AbstractC22051Kb) {
                                abstractC22051Kb = (AbstractC22051Kb) viewDataBindingM11676o;
                            } else {
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                                AbstractC21993H4 abstractC21993H6 = libraryTabbedContentFragment.f45379f;
                                if (abstractC21993H6 == null) {
                                    C19981l.m26531m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflaterFrom, R.layout.progress_banner, abstractC21993H6.f71789X, false, C8878g.f31039b);
                                C19981l.m26522d(viewDataBindingM11715d);
                                abstractC22051Kb = (AbstractC22051Kb) viewDataBindingM11715d;
                            }
                            abstractC22051Kb.mo28667o0(context.getResources().getDimension(R.dimen.endMargin));
                            abstractC22051Kb.mo28669q0(c4746e.f15895b);
                            Float f10 = c4746e.f15899f;
                            abstractC22051Kb.mo28670r0(f10);
                            viewDataBinding = abstractC22051Kb;
                            if (f10 != null) {
                                if (f10.floatValue() > 0.0f) {
                                    i15 = R.color.label_color;
                                }
                                abstractC22051Kb.mo28668p0(i15);
                                viewDataBinding = abstractC22051Kb;
                            }
                        } else if (i14 == 3) {
                            if (viewDataBindingM11676o instanceof AbstractC22016Ia) {
                                abstractC22016Ia = (AbstractC22016Ia) viewDataBindingM11676o;
                            } else {
                                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
                                AbstractC21993H4 abstractC21993H7 = libraryTabbedContentFragment.f45379f;
                                if (abstractC21993H7 == null) {
                                    C19981l.m26531m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingM11715d2 = C8878g.m11715d(layoutInflaterFrom2, R.layout.offline_banner, abstractC21993H7.f71789X, false, C8878g.f31039b);
                                C19981l.m26522d(viewDataBindingM11715d2);
                                abstractC22016Ia = (AbstractC22016Ia) viewDataBindingM11715d2;
                            }
                            abstractC22016Ia.mo28657o0(context.getResources().getDimension(R.dimen.endMargin));
                            abstractC22016Ia.setTitle(c4746e.f15895b);
                            abstractC22016Ia.mo28659q0(c4746e.f15897d);
                            abstractC22016Ia.mo28658p0(R.color.transfer_progress_bar);
                            viewDataBinding = abstractC22016Ia;
                        } else if (i14 != 4) {
                            Objects.toString(c4746e.f15894a);
                            viewDataBinding = viewDataBindingM11676o;
                        } else {
                            if (viewDataBindingM11676o instanceof AbstractC22244W1) {
                                abstractC22244W1 = (AbstractC22244W1) viewDataBindingM11676o;
                            } else {
                                LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(context);
                                AbstractC21993H4 abstractC21993H8 = libraryTabbedContentFragment.f45379f;
                                if (abstractC21993H8 == null) {
                                    C19981l.m26531m("binding");
                                    throw null;
                                }
                                ViewDataBinding viewDataBindingM11715d3 = C8878g.m11715d(layoutInflaterFrom3, R.layout.completion_banner, abstractC21993H8.f71789X, false, C8878g.f31039b);
                                C19981l.m26522d(viewDataBindingM11715d3);
                                abstractC22244W1 = (AbstractC22244W1) viewDataBindingM11715d3;
                            }
                            abstractC22244W1.mo28820r0(context.getResources().getDimension(R.dimen.endMargin));
                            abstractC22244W1.setTitle(c4746e.f15895b);
                            abstractC22244W1.setDescription(c4746e.f15897d);
                            abstractC22244W1.mo28818p0(c4746e.f15898e);
                            abstractC22244W1.mo28817o0(new View.OnClickListener() { // from class: com.apple.android.music.library2.v
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i16 = LibraryTabbedContentFragment.f45366W;
                                    ((ActionBannerViewModel) libraryTabbedContentFragment.f45383k.getValue()).dismissBanner();
                                    C4746e c4746e2 = c4746e;
                                    InterfaceC21222a<Unit> interfaceC21222a = c4746e2.f15900g;
                                    if (interfaceC21222a != null) {
                                        interfaceC21222a.invoke();
                                    }
                                    EnumC13331b.m16922u(view2.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, c4746e2.f15902i, null, null, null, null, c4746e2.f15895b);
                                }
                            });
                            abstractC22244W1.mo28819q0(new ViewOnClickListenerC12873w(c4746e, i10));
                            viewDataBinding = abstractC22244W1;
                        }
                    } else {
                        if (viewDataBindingM11676o instanceof AbstractC22382e) {
                            abstractC22382e = (AbstractC22382e) viewDataBindingM11676o;
                        } else {
                            LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(context);
                            AbstractC21993H4 abstractC21993H9 = libraryTabbedContentFragment.f45379f;
                            if (abstractC21993H9 == null) {
                                C19981l.m26531m("binding");
                                throw null;
                            }
                            ViewDataBinding viewDataBindingM11715d4 = C8878g.m11715d(layoutInflaterFrom4, R.layout.action_banner, abstractC21993H9.f71789X, false, C8878g.f31039b);
                            C19981l.m26522d(viewDataBindingM11715d4);
                            abstractC22382e = (AbstractC22382e) viewDataBindingM11715d4;
                        }
                        abstractC22382e.mo28882r0(context.getResources().getDimension(R.dimen.endMargin));
                        abstractC22382e.mo28886v0(context.getResources().getDimension(R.dimen.tooltip_symbol_height));
                        abstractC22382e.mo28883s0(context.getResources().getDimension(R.dimen.tooltip_symbol_height));
                        abstractC22382e.mo28884t0(context.getDrawable(c4746e.f15896c));
                        abstractC22382e.mo28885u0(Integer.valueOf(context.getColor(R.color.secondary_label_color)));
                        abstractC22382e.setTitle(c4746e.f15895b);
                        abstractC22382e.setDescription(c4746e.f15897d);
                        abstractC22382e.mo28880p0(c4746e.f15898e);
                        abstractC22382e.mo28879o0(new ViewOnClickListenerC11385g(c4746e, i11, libraryTabbedContentFragment));
                        abstractC22382e.mo28881q0(new View.OnClickListener() { // from class: com.apple.android.music.library2.z
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i16 = LibraryTabbedContentFragment.f45366W;
                                Context context2 = view2.getContext();
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                                C4746e c4746e2 = c4746e;
                                EnumC13331b.m16922u(context2, clickTargetType, clickActionType, "Close", null, null, null, null, c4746e2.f15895b);
                                InterfaceC21222a<Unit> interfaceC21222a = c4746e2.f15901h;
                                if (interfaceC21222a != null) {
                                    interfaceC21222a.invoke();
                                }
                            }
                        });
                        viewDataBinding = abstractC22382e;
                    }
                    ViewParent parent = (viewDataBinding == null || (view = viewDataBinding.f31017d) == null) ? null : view.getParent();
                    AbstractC21993H4 abstractC21993H10 = libraryTabbedContentFragment.f45379f;
                    if (abstractC21993H10 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    if (C19981l.m26521c(parent, abstractC21993H10.f71789X)) {
                        return;
                    }
                    AbstractC21993H4 abstractC21993H11 = libraryTabbedContentFragment.f45379f;
                    if (abstractC21993H11 == null) {
                        C19981l.m26531m("binding");
                        throw null;
                    }
                    abstractC21993H11.f71789X.removeAllViews();
                    if (viewDataBinding != null) {
                        AbstractC21993H4 abstractC21993H12 = libraryTabbedContentFragment.f45379f;
                        if (abstractC21993H12 != null) {
                            abstractC21993H12.f71789X.addView(viewDataBinding.f31017d);
                            return;
                        } else {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            case 1:
                C11590T0 radioStationQueryResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                C19981l.m26525g(radioStationQueryResult, "radioStationQueryResult");
                EnumC11592U0 enumC11592U0 = radioStationQueryResult.f41890a;
                if ((enumC11592U0 != null ? C14262w.a.f49542a[enumC11592U0.ordinal()] : -1) != 1) {
                    Objects.toString(enumC11592U0);
                    return;
                }
                MediaEntity mediaEntity = (MediaEntity) radioStationQueryResult.f41892c;
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                    Context contextRequireContext = ((C14262w) baseActivityFragment).requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    C13606L0.m17212G(contextRequireContext, collectionItemView, true);
                    return;
                }
                return;
            default:
                Search2ResultsPagerFragment.m18903I1((Search2ResultsPagerFragment) baseActivityFragment, (C11590T0) obj);
                return;
        }
    }
}
