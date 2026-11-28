package com.apple.android.music.settings.fragment;

import ai.C8541r;
import android.content.Intent;
import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11026u;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.C11841e0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.NonScrollableListView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.C14775b;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p202Ja.C2856b;
import p220K7.C3242a;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$initPreferencesUI$1", m24904f = "AccountSettingsSubscriptionFragment.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend")
public final class C14795b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f50539a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AccountSettingsSubscriptionFragment f50540b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14795b(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super C14795b> continuation) {
        super(2, continuation);
        this.f50540b = accountSettingsSubscriptionFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14795b(this.f50540b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14795b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0158  */
    /* JADX WARN: Code duplicated, block: B:107:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x015f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0164  */
    /* JADX WARN: Code duplicated, block: B:113:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:117:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0183  */
    /* JADX WARN: Code duplicated, block: B:121:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:147:0x0205  */
    /* JADX WARN: Code duplicated, block: B:150:0x020c  */
    /* JADX WARN: Code duplicated, block: B:153:0x0218  */
    /* JADX WARN: Code duplicated, block: B:156:0x021f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0224  */
    /* JADX WARN: Code duplicated, block: B:160:0x022b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0235  */
    /* JADX WARN: Code duplicated, block: B:164:0x023c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0246  */
    /* JADX WARN: Code duplicated, block: B:167:0x0249  */
    /* JADX WARN: Code duplicated, block: B:169:0x024d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x024f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0254  */
    /* JADX WARN: Code duplicated, block: B:174:0x0259  */
    /* JADX WARN: Code duplicated, block: B:181:0x0276  */
    /* JADX WARN: Code duplicated, block: B:182:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0280  */
    /* JADX WARN: Code duplicated, block: B:185:0x0285  */
    /* JADX WARN: Code duplicated, block: B:187:0x028a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0291  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x013a  */
    /* JADX WARN: Code duplicated, block: B:99:0x013f  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        RecyclerView recyclerView;
        View view;
        View view2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        C3242a currentSubscriptionUIDetails;
        Intent intentM19361e;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3;
        final Pair<C3242a, List<C3242a>> offersUIDetails;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM6;
        C3242a cancelSubUIDetails;
        View view3;
        CustomTextButton customTextButton;
        View view4;
        CustomTextView customTextView;
        String str;
        CustomTextView customTextView2;
        CustomTextView customTextView3;
        C2856b c2856b;
        NonScrollableListView nonScrollableListView;
        NonScrollableListView nonScrollableListView2;
        CustomTextView customTextView4;
        View view5;
        View view6;
        View viewFindViewById;
        View view7;
        View viewFindViewById2;
        View view8;
        View viewFindViewById3;
        View view9;
        CustomTextView customTextView5;
        View view10;
        CustomTextView customTextView6;
        View viewFindViewById4;
        View view11;
        View viewFindViewById5;
        View viewFindViewById6;
        View viewFindViewById7;
        View viewFindViewById8;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f50539a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f50539a = 1;
            if (C15500I0.m19347l(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        final AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f50540b;
        String str2 = accountSettingsSubscriptionFragment.f50493b;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM7 = accountSettingsSubscriptionFragment.f50498g;
        if (manageSubscriptionsBaseVM7 != null) {
            manageSubscriptionsBaseVM7.getShowDetailsForSubscription();
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM8 = accountSettingsSubscriptionFragment.f50498g;
        if ((manageSubscriptionsBaseVM8 != null ? manageSubscriptionsBaseVM8.getShowDetailsForSubscription() : null) != null) {
            recyclerView = accountSettingsSubscriptionFragment.f50499h;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            view = accountSettingsSubscriptionFragment.getView();
            if (view != null && (viewFindViewById7 = view.findViewById(R.id.subscription_detail_view)) != null) {
                viewFindViewById7.setVisibility(0);
            }
            view2 = accountSettingsSubscriptionFragment.getView();
            if (view2 != null && (viewFindViewById6 = view2.findViewById(R.id.content_root_view)) != null) {
                viewFindViewById6.setVisibility(0);
            }
            manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g;
            if (manageSubscriptionsBaseVM != null) {
                currentSubscriptionUIDetails = manageSubscriptionsBaseVM.getCurrentSubscriptionUIDetails();
            } else {
                currentSubscriptionUIDetails = null;
            }
            if (currentSubscriptionUIDetails != null) {
                currentSubscriptionUIDetails.toString();
                customTextView4 = accountSettingsSubscriptionFragment.f50494c;
                if (customTextView4 != null) {
                    customTextView4.setVisibility(0);
                }
                view5 = accountSettingsSubscriptionFragment.f50497f;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                view6 = accountSettingsSubscriptionFragment.f50497f;
                if (view6 != null) {
                    viewFindViewById = view6.findViewById(R.id.title);
                } else {
                    viewFindViewById = null;
                }
                C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                ((CustomTextView) viewFindViewById).setText(currentSubscriptionUIDetails.f10818b);
                if (currentSubscriptionUIDetails.f10819c == null) {
                    view11 = accountSettingsSubscriptionFragment.f50497f;
                    if (view11 != null && (viewFindViewById5 = view11.findViewById(R.id.description)) != null) {
                        viewFindViewById5.setVisibility(8);
                    }
                } else {
                    view7 = accountSettingsSubscriptionFragment.f50497f;
                    if (view7 != null) {
                        viewFindViewById2 = view7.findViewById(R.id.description);
                    } else {
                        viewFindViewById2 = null;
                    }
                    C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById2).setText(currentSubscriptionUIDetails.f10819c);
                }
                view8 = accountSettingsSubscriptionFragment.getView();
                if (view8 != null) {
                    viewFindViewById3 = view8.findViewById(R.id.subscription_aristotle_am_explanation);
                } else {
                    viewFindViewById3 = null;
                }
                if (currentSubscriptionUIDetails.f10821e != null) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById4 = viewFindViewById3.findViewById(R.id.description);
                    } else {
                        viewFindViewById4 = null;
                    }
                    C19981l.m26523e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById4).setText(currentSubscriptionUIDetails.f10821e);
                }
                view9 = accountSettingsSubscriptionFragment.f50497f;
                if (view9 != null) {
                    customTextView5 = (CustomTextView) view9.findViewById(R.id.preference_secondary_text);
                } else {
                    customTextView5 = null;
                }
                if (currentSubscriptionUIDetails.f10820d != null) {
                    if (customTextView5 != null) {
                        customTextView5.setVisibility(0);
                    }
                    if (customTextView5 != null) {
                        customTextView5.setText(currentSubscriptionUIDetails.f10820d);
                    }
                }
                view10 = accountSettingsSubscriptionFragment.f50497f;
                if (view10 != null) {
                    customTextView6 = (CustomTextView) view10.findViewById(R.id.tertiary_text);
                } else {
                    customTextView6 = null;
                }
                if (currentSubscriptionUIDetails.f10822f != null) {
                    if (customTextView6 != null) {
                        customTextView6.setVisibility(0);
                    }
                    if (customTextView6 != null) {
                        customTextView6.setText(currentSubscriptionUIDetails.f10822f);
                    }
                }
            } else {
                intentM19361e = C15502J0.m19361e(accountSettingsSubscriptionFragment.requireActivity(), "subscriptionoffers", "offers", null, "settings", null);
                manageSubscriptionsBaseVM2 = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM2 != null && (startIntentLiveData = manageSubscriptionsBaseVM2.getStartIntentLiveData()) != null) {
                    startIntentLiveData.postValue(new Pair<>(intentM19361e, 2332));
                }
            }
            manageSubscriptionsBaseVM3 = accountSettingsSubscriptionFragment.f50498g;
            if (manageSubscriptionsBaseVM3 != null) {
                offersUIDetails = manageSubscriptionsBaseVM3.getOffersUIDetails();
            } else {
                offersUIDetails = null;
            }
            manageSubscriptionsBaseVM4 = accountSettingsSubscriptionFragment.f50498g;
            if (manageSubscriptionsBaseVM4 != null && manageSubscriptionsBaseVM4.showRenewalOptions() && offersUIDetails != null) {
                customTextView2 = accountSettingsSubscriptionFragment.f50495d;
                if (customTextView2 != null) {
                    customTextView2.setVisibility(0);
                }
                customTextView3 = accountSettingsSubscriptionFragment.f50495d;
                if (customTextView3 != null) {
                    C3242a c3242aComponent1 = offersUIDetails.component1();
                    C19981l.m26522d(c3242aComponent1);
                    customTextView3.setText(c3242aComponent1.f10817a);
                }
                if (offersUIDetails.component1() != null && !offersUIDetails.component2().isEmpty()) {
                    c2856b = new C2856b(accountSettingsSubscriptionFragment.requireContext(), 0, offersUIDetails.component2());
                    nonScrollableListView = accountSettingsSubscriptionFragment.f50496e;
                    if (nonScrollableListView != null) {
                        nonScrollableListView.setAdapter((ListAdapter) c2856b);
                    }
                    nonScrollableListView2 = accountSettingsSubscriptionFragment.f50496e;
                    if (nonScrollableListView2 != null) {
                        nonScrollableListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.apple.android.music.settings.fragment.a
                            @Override // android.widget.AdapterView.OnItemClickListener
                            public final void onItemClick(AdapterView adapterView, View view12, int i11, long j10) {
                                AbstractC9138H<Boolean> isReadyLiveData;
                                C3242a c3242a = (C3242a) ((List) offersUIDetails.component2()).get(i11);
                                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = accountSettingsSubscriptionFragment;
                                String str3 = accountSettingsSubscriptionFragment2.f50493b;
                                String str4 = c3242a.f10824h;
                                if (str4 != null) {
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = accountSettingsSubscriptionFragment2.f50498g;
                                    if (manageSubscriptionsBaseVM9 != null && manageSubscriptionsBaseVM9.isReady()) {
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment2.f50498g;
                                        if (manageSubscriptionsBaseVM10 != null) {
                                            ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment2.requireActivity();
                                            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                                            manageSubscriptionsBaseVM10.onOfferClicked(activityC9033tRequireActivity, str4);
                                            return;
                                        }
                                        return;
                                    }
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM11 = accountSettingsSubscriptionFragment2.f50498g;
                                    if (manageSubscriptionsBaseVM11 != null && (isReadyLiveData = manageSubscriptionsBaseVM11.getIsReadyLiveData()) != null) {
                                        isReadyLiveData.observe(accountSettingsSubscriptionFragment2.getViewLifecycleOwner(), new C14776x98803a1(new C11841e0(accountSettingsSubscriptionFragment2, 3, str4)));
                                    }
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM12 = accountSettingsSubscriptionFragment2.f50498g;
                                    if (manageSubscriptionsBaseVM12 != null) {
                                        manageSubscriptionsBaseVM12.restartService();
                                    }
                                }
                            }
                        });
                    }
                }
            }
            manageSubscriptionsBaseVM5 = accountSettingsSubscriptionFragment.f50498g;
            if (manageSubscriptionsBaseVM5 != null) {
                manageSubscriptionsBaseVM5.getCancelSubUIDetails();
            }
            manageSubscriptionsBaseVM6 = accountSettingsSubscriptionFragment.f50498g;
            if (manageSubscriptionsBaseVM6 != null) {
                cancelSubUIDetails = manageSubscriptionsBaseVM6.getCancelSubUIDetails();
            } else {
                cancelSubUIDetails = null;
            }
            view3 = accountSettingsSubscriptionFragment.getView();
            if (view3 != null) {
                customTextButton = (CustomTextButton) view3.findViewById(R.id.subscription_cancel_button);
            } else {
                customTextButton = null;
            }
            view4 = accountSettingsSubscriptionFragment.getView();
            if (view4 != null) {
                customTextView = (CustomTextView) view4.findViewById(R.id.supplementary_info);
            } else {
                customTextView = null;
            }
            if ((cancelSubUIDetails != null ? cancelSubUIDetails.f10817a : null) == null) {
                if (customTextButton != null) {
                    customTextButton.setVisibility(8);
                }
                if (customTextView != null) {
                    customTextView.setVisibility(0);
                }
                if (customTextView != null) {
                    customTextView.setLinksClickable(true);
                }
                if (cancelSubUIDetails != null && (str = cancelSubUIDetails.f10818b) != null && customTextView != null) {
                    C15564i c15564i = C15564i.f52666a;
                    Spanned spannedFromHtml = Html.fromHtml(str, 0);
                    C19981l.m26523e(spannedFromHtml, "null cannot be cast to non-null type android.text.Spannable");
                    customTextView.setText((Spannable) spannedFromHtml);
                }
                if (customTextView != null) {
                    customTextView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            } else {
                if (customTextView != null) {
                    customTextView.setVisibility(8);
                }
                if (customTextButton != null) {
                    customTextButton.setVisibility(0);
                }
                if (customTextButton != null) {
                    customTextButton.setText(cancelSubUIDetails.f10817a);
                }
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new ViewOnClickListenerC11026u(accountSettingsSubscriptionFragment, 2));
                }
            }
        } else {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = accountSettingsSubscriptionFragment.f50498g;
            List<SubscriptionDetail> listSubscriptionsList = manageSubscriptionsBaseVM9 != null ? manageSubscriptionsBaseVM9.subscriptionsList() : null;
            if (listSubscriptionsList == null || listSubscriptionsList.isEmpty()) {
                recyclerView = accountSettingsSubscriptionFragment.f50499h;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                view = accountSettingsSubscriptionFragment.getView();
                if (view != null) {
                    viewFindViewById7.setVisibility(0);
                }
                view2 = accountSettingsSubscriptionFragment.getView();
                if (view2 != null) {
                    viewFindViewById6.setVisibility(0);
                }
                manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM != null) {
                    currentSubscriptionUIDetails = manageSubscriptionsBaseVM.getCurrentSubscriptionUIDetails();
                } else {
                    currentSubscriptionUIDetails = null;
                }
                if (currentSubscriptionUIDetails != null) {
                    currentSubscriptionUIDetails.toString();
                    customTextView4 = accountSettingsSubscriptionFragment.f50494c;
                    if (customTextView4 != null) {
                        customTextView4.setVisibility(0);
                    }
                    view5 = accountSettingsSubscriptionFragment.f50497f;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    view6 = accountSettingsSubscriptionFragment.f50497f;
                    if (view6 != null) {
                        viewFindViewById = view6.findViewById(R.id.title);
                    } else {
                        viewFindViewById = null;
                    }
                    C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById).setText(currentSubscriptionUIDetails.f10818b);
                    if (currentSubscriptionUIDetails.f10819c == null) {
                        view11 = accountSettingsSubscriptionFragment.f50497f;
                        if (view11 != null) {
                            viewFindViewById5.setVisibility(8);
                        }
                    } else {
                        view7 = accountSettingsSubscriptionFragment.f50497f;
                        if (view7 != null) {
                            viewFindViewById2 = view7.findViewById(R.id.description);
                        } else {
                            viewFindViewById2 = null;
                        }
                        C19981l.m26523e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                        ((CustomTextView) viewFindViewById2).setText(currentSubscriptionUIDetails.f10819c);
                    }
                    view8 = accountSettingsSubscriptionFragment.getView();
                    if (view8 != null) {
                        viewFindViewById3 = view8.findViewById(R.id.subscription_aristotle_am_explanation);
                    } else {
                        viewFindViewById3 = null;
                    }
                    if (currentSubscriptionUIDetails.f10821e != null) {
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(0);
                        }
                        if (viewFindViewById3 != null) {
                            viewFindViewById4 = viewFindViewById3.findViewById(R.id.description);
                        } else {
                            viewFindViewById4 = null;
                        }
                        C19981l.m26523e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                        ((CustomTextView) viewFindViewById4).setText(currentSubscriptionUIDetails.f10821e);
                    }
                    view9 = accountSettingsSubscriptionFragment.f50497f;
                    if (view9 != null) {
                        customTextView5 = (CustomTextView) view9.findViewById(R.id.preference_secondary_text);
                    } else {
                        customTextView5 = null;
                    }
                    if (currentSubscriptionUIDetails.f10820d != null) {
                        if (customTextView5 != null) {
                            customTextView5.setVisibility(0);
                        }
                        if (customTextView5 != null) {
                            customTextView5.setText(currentSubscriptionUIDetails.f10820d);
                        }
                    }
                    view10 = accountSettingsSubscriptionFragment.f50497f;
                    if (view10 != null) {
                        customTextView6 = (CustomTextView) view10.findViewById(R.id.tertiary_text);
                    } else {
                        customTextView6 = null;
                    }
                    if (currentSubscriptionUIDetails.f10822f != null) {
                        if (customTextView6 != null) {
                            customTextView6.setVisibility(0);
                        }
                        if (customTextView6 != null) {
                            customTextView6.setText(currentSubscriptionUIDetails.f10822f);
                        }
                    }
                } else {
                    intentM19361e = C15502J0.m19361e(accountSettingsSubscriptionFragment.requireActivity(), "subscriptionoffers", "offers", null, "settings", null);
                    manageSubscriptionsBaseVM2 = accountSettingsSubscriptionFragment.f50498g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        startIntentLiveData.postValue(new Pair<>(intentM19361e, 2332));
                    }
                }
                manageSubscriptionsBaseVM3 = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM3 != null) {
                    offersUIDetails = manageSubscriptionsBaseVM3.getOffersUIDetails();
                } else {
                    offersUIDetails = null;
                }
                manageSubscriptionsBaseVM4 = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM4 != null) {
                    customTextView2 = accountSettingsSubscriptionFragment.f50495d;
                    if (customTextView2 != null) {
                        customTextView2.setVisibility(0);
                    }
                    customTextView3 = accountSettingsSubscriptionFragment.f50495d;
                    if (customTextView3 != null) {
                        C3242a c3242aComponent2 = offersUIDetails.component1();
                        C19981l.m26522d(c3242aComponent2);
                        customTextView3.setText(c3242aComponent2.f10817a);
                    }
                    if (offersUIDetails.component1() != null) {
                        c2856b = new C2856b(accountSettingsSubscriptionFragment.requireContext(), 0, offersUIDetails.component2());
                        nonScrollableListView = accountSettingsSubscriptionFragment.f50496e;
                        if (nonScrollableListView != null) {
                            nonScrollableListView.setAdapter((ListAdapter) c2856b);
                        }
                        nonScrollableListView2 = accountSettingsSubscriptionFragment.f50496e;
                        if (nonScrollableListView2 != null) {
                            nonScrollableListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.apple.android.music.settings.fragment.a
                                @Override // android.widget.AdapterView.OnItemClickListener
                                public final void onItemClick(AdapterView adapterView, View view12, int i11, long j10) {
                                    AbstractC9138H<Boolean> isReadyLiveData;
                                    C3242a c3242a = (C3242a) ((List) offersUIDetails.component2()).get(i11);
                                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = accountSettingsSubscriptionFragment;
                                    String str3 = accountSettingsSubscriptionFragment2.f50493b;
                                    String str4 = c3242a.f10824h;
                                    if (str4 != null) {
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment2.f50498g;
                                        if (manageSubscriptionsBaseVM10 != null && manageSubscriptionsBaseVM10.isReady()) {
                                            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM11 = accountSettingsSubscriptionFragment2.f50498g;
                                            if (manageSubscriptionsBaseVM11 != null) {
                                                ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment2.requireActivity();
                                                C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                                                manageSubscriptionsBaseVM11.onOfferClicked(activityC9033tRequireActivity, str4);
                                                return;
                                            }
                                            return;
                                        }
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM12 = accountSettingsSubscriptionFragment2.f50498g;
                                        if (manageSubscriptionsBaseVM12 != null && (isReadyLiveData = manageSubscriptionsBaseVM12.getIsReadyLiveData()) != null) {
                                            isReadyLiveData.observe(accountSettingsSubscriptionFragment2.getViewLifecycleOwner(), new C14776x98803a1(new C11841e0(accountSettingsSubscriptionFragment2, 3, str4)));
                                        }
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM13 = accountSettingsSubscriptionFragment2.f50498g;
                                        if (manageSubscriptionsBaseVM13 != null) {
                                            manageSubscriptionsBaseVM13.restartService();
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
                manageSubscriptionsBaseVM5 = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM5 != null) {
                    manageSubscriptionsBaseVM5.getCancelSubUIDetails();
                }
                manageSubscriptionsBaseVM6 = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM6 != null) {
                    cancelSubUIDetails = manageSubscriptionsBaseVM6.getCancelSubUIDetails();
                } else {
                    cancelSubUIDetails = null;
                }
                view3 = accountSettingsSubscriptionFragment.getView();
                if (view3 != null) {
                    customTextButton = (CustomTextButton) view3.findViewById(R.id.subscription_cancel_button);
                } else {
                    customTextButton = null;
                }
                view4 = accountSettingsSubscriptionFragment.getView();
                if (view4 != null) {
                    customTextView = (CustomTextView) view4.findViewById(R.id.supplementary_info);
                } else {
                    customTextView = null;
                }
                if ((cancelSubUIDetails != null ? cancelSubUIDetails.f10817a : null) == null) {
                    if (customTextButton != null) {
                        customTextButton.setVisibility(8);
                    }
                    if (customTextView != null) {
                        customTextView.setVisibility(0);
                    }
                    if (customTextView != null) {
                        customTextView.setLinksClickable(true);
                    }
                    if (cancelSubUIDetails != null) {
                        C15564i c15564i2 = C15564i.f52666a;
                        Spanned spannedFromHtml2 = Html.fromHtml(str, 0);
                        C19981l.m26523e(spannedFromHtml2, "null cannot be cast to non-null type android.text.Spannable");
                        customTextView.setText((Spannable) spannedFromHtml2);
                    }
                    if (customTextView != null) {
                        customTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                } else {
                    if (customTextView != null) {
                        customTextView.setVisibility(8);
                    }
                    if (customTextButton != null) {
                        customTextButton.setVisibility(0);
                    }
                    if (customTextButton != null) {
                        customTextButton.setText(cancelSubUIDetails.f10817a);
                    }
                    if (customTextButton != null) {
                        customTextButton.setOnClickListener(new ViewOnClickListenerC11026u(accountSettingsSubscriptionFragment, 2));
                    }
                }
            } else {
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment.f50498g;
                List<SubscriptionDetail> listSubscriptionsList2 = manageSubscriptionsBaseVM10 != null ? manageSubscriptionsBaseVM10.subscriptionsList() : null;
                C19981l.m26522d(listSubscriptionsList2);
                RecyclerView recyclerView2 = accountSettingsSubscriptionFragment.f50499h;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                View view12 = accountSettingsSubscriptionFragment.getView();
                if (view12 != null && (viewFindViewById8 = view12.findViewById(R.id.subscription_detail_view)) != null) {
                    viewFindViewById8.setVisibility(8);
                }
                NonScrollableListView nonScrollableListView3 = accountSettingsSubscriptionFragment.f50496e;
                if (nonScrollableListView3 != null) {
                    nonScrollableListView3.setVisibility(8);
                }
                RecyclerView recyclerView3 = accountSettingsSubscriptionFragment.f50499h;
                if (recyclerView3 != null) {
                    accountSettingsSubscriptionFragment.requireContext();
                    recyclerView3.setLayoutManager(new LinearLayoutManager(1));
                }
                RecyclerView recyclerView4 = accountSettingsSubscriptionFragment.f50499h;
                if (recyclerView4 != null) {
                    recyclerView4.setAdapter(accountSettingsSubscriptionFragment.new C14775b(listSubscriptionsList2));
                }
            }
        }
        accountSettingsSubscriptionFragment.showLoader(false);
        return Unit.f64582a;
    }
}
