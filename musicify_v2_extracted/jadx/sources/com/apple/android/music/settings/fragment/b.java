package com.apple.android.music.settings.fragment;

import Nj.G;
import android.content.Intent;
import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.H;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3323u;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.C3457e0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.NonScrollableListView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.b;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.J0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$initPreferencesUI$1", f = "AccountSettingsSubscriptionFragment.kt", l = {BR.footerAction}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountSettingsSubscriptionFragment f49173b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f49173b = accountSettingsSubscriptionFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f49173b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        RecyclerView recyclerView;
        View view;
        View view2;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        K7.a currentSubscriptionUIDetails;
        Intent intentE;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3;
        final Pair<K7.a, List<K7.a>> offersUIDetails;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM6;
        K7.a cancelSubUIDetails;
        View view3;
        CustomTextButton customTextButton;
        View view4;
        CustomTextView customTextView;
        String str;
        CustomTextView customTextView2;
        CustomTextView customTextView3;
        Ja.b bVar;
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
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f49172a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f49172a = 1;
            if (I0.l(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        final AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = this.f49173b;
        String str2 = accountSettingsSubscriptionFragment.f49126b;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM7 = accountSettingsSubscriptionFragment.f49131g;
        if (manageSubscriptionsBaseVM7 != null) {
            manageSubscriptionsBaseVM7.getShowDetailsForSubscription();
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM8 = accountSettingsSubscriptionFragment.f49131g;
        if ((manageSubscriptionsBaseVM8 != null ? manageSubscriptionsBaseVM8.getShowDetailsForSubscription() : null) != null) {
            recyclerView = accountSettingsSubscriptionFragment.f49132h;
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
            manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g;
            if (manageSubscriptionsBaseVM != null) {
                currentSubscriptionUIDetails = manageSubscriptionsBaseVM.getCurrentSubscriptionUIDetails();
            } else {
                currentSubscriptionUIDetails = null;
            }
            if (currentSubscriptionUIDetails != null) {
                currentSubscriptionUIDetails.toString();
                customTextView4 = accountSettingsSubscriptionFragment.f49127c;
                if (customTextView4 != null) {
                    customTextView4.setVisibility(0);
                }
                view5 = accountSettingsSubscriptionFragment.f49130f;
                if (view5 != null) {
                    view5.setVisibility(0);
                }
                view6 = accountSettingsSubscriptionFragment.f49130f;
                if (view6 != null) {
                    viewFindViewById = view6.findViewById(R.id.title);
                } else {
                    viewFindViewById = null;
                }
                kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                ((CustomTextView) viewFindViewById).setText(currentSubscriptionUIDetails.f10696b);
                if (currentSubscriptionUIDetails.f10697c == null) {
                    view11 = accountSettingsSubscriptionFragment.f49130f;
                    if (view11 != null && (viewFindViewById5 = view11.findViewById(R.id.description)) != null) {
                        viewFindViewById5.setVisibility(8);
                    }
                } else {
                    view7 = accountSettingsSubscriptionFragment.f49130f;
                    if (view7 != null) {
                        viewFindViewById2 = view7.findViewById(R.id.description);
                    } else {
                        viewFindViewById2 = null;
                    }
                    kotlin.jvm.internal.l.e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById2).setText(currentSubscriptionUIDetails.f10697c);
                }
                view8 = accountSettingsSubscriptionFragment.getView();
                if (view8 != null) {
                    viewFindViewById3 = view8.findViewById(R.id.subscription_aristotle_am_explanation);
                } else {
                    viewFindViewById3 = null;
                }
                if (currentSubscriptionUIDetails.f10699e != null) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById4 = viewFindViewById3.findViewById(R.id.description);
                    } else {
                        viewFindViewById4 = null;
                    }
                    kotlin.jvm.internal.l.e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById4).setText(currentSubscriptionUIDetails.f10699e);
                }
                view9 = accountSettingsSubscriptionFragment.f49130f;
                if (view9 != null) {
                    customTextView5 = (CustomTextView) view9.findViewById(R.id.preference_secondary_text);
                } else {
                    customTextView5 = null;
                }
                if (currentSubscriptionUIDetails.f10698d != null) {
                    if (customTextView5 != null) {
                        customTextView5.setVisibility(0);
                    }
                    if (customTextView5 != null) {
                        customTextView5.setText(currentSubscriptionUIDetails.f10698d);
                    }
                }
                view10 = accountSettingsSubscriptionFragment.f49130f;
                if (view10 != null) {
                    customTextView6 = (CustomTextView) view10.findViewById(R.id.tertiary_text);
                } else {
                    customTextView6 = null;
                }
                if (currentSubscriptionUIDetails.f10700f != null) {
                    if (customTextView6 != null) {
                        customTextView6.setVisibility(0);
                    }
                    if (customTextView6 != null) {
                        customTextView6.setText(currentSubscriptionUIDetails.f10700f);
                    }
                }
            } else {
                intentE = J0.e(accountSettingsSubscriptionFragment.requireActivity(), "subscriptionoffers", "offers", null, "settings", null);
                manageSubscriptionsBaseVM2 = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM2 != null && (startIntentLiveData = manageSubscriptionsBaseVM2.getStartIntentLiveData()) != null) {
                    startIntentLiveData.postValue(new Pair<>(intentE, 2332));
                }
            }
            manageSubscriptionsBaseVM3 = accountSettingsSubscriptionFragment.f49131g;
            if (manageSubscriptionsBaseVM3 != null) {
                offersUIDetails = manageSubscriptionsBaseVM3.getOffersUIDetails();
            } else {
                offersUIDetails = null;
            }
            manageSubscriptionsBaseVM4 = accountSettingsSubscriptionFragment.f49131g;
            if (manageSubscriptionsBaseVM4 != null && manageSubscriptionsBaseVM4.showRenewalOptions() && offersUIDetails != null) {
                customTextView2 = accountSettingsSubscriptionFragment.f49128d;
                if (customTextView2 != null) {
                    customTextView2.setVisibility(0);
                }
                customTextView3 = accountSettingsSubscriptionFragment.f49128d;
                if (customTextView3 != null) {
                    K7.a aVarComponent1 = offersUIDetails.component1();
                    kotlin.jvm.internal.l.d(aVarComponent1);
                    customTextView3.setText(aVarComponent1.f10695a);
                }
                if (offersUIDetails.component1() != null && !offersUIDetails.component2().isEmpty()) {
                    bVar = new Ja.b(accountSettingsSubscriptionFragment.requireContext(), 0, offersUIDetails.component2());
                    nonScrollableListView = accountSettingsSubscriptionFragment.f49129e;
                    if (nonScrollableListView != null) {
                        nonScrollableListView.setAdapter((ListAdapter) bVar);
                    }
                    nonScrollableListView2 = accountSettingsSubscriptionFragment.f49129e;
                    if (nonScrollableListView2 != null) {
                        nonScrollableListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.apple.android.music.settings.fragment.a
                            @Override // android.widget.AdapterView.OnItemClickListener
                            public final void onItemClick(AdapterView adapterView, View view12, int i11, long j10) {
                                H<Boolean> isReadyLiveData;
                                K7.a aVar2 = (K7.a) ((List) offersUIDetails.component2()).get(i11);
                                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = accountSettingsSubscriptionFragment;
                                String str3 = accountSettingsSubscriptionFragment2.f49126b;
                                String str4 = aVar2.f10702h;
                                if (str4 != null) {
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = accountSettingsSubscriptionFragment2.f49131g;
                                    if (manageSubscriptionsBaseVM9 != null && manageSubscriptionsBaseVM9.isReady()) {
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment2.f49131g;
                                        if (manageSubscriptionsBaseVM10 != null) {
                                            ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment2.requireActivity();
                                            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                                            manageSubscriptionsBaseVM10.onOfferClicked(activityC2871tRequireActivity, str4);
                                            return;
                                        }
                                        return;
                                    }
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM11 = accountSettingsSubscriptionFragment2.f49131g;
                                    if (manageSubscriptionsBaseVM11 != null && (isReadyLiveData = manageSubscriptionsBaseVM11.getIsReadyLiveData()) != null) {
                                        isReadyLiveData.observe(accountSettingsSubscriptionFragment2.getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new C3457e0(accountSettingsSubscriptionFragment2, 3, str4)));
                                    }
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM12 = accountSettingsSubscriptionFragment2.f49131g;
                                    if (manageSubscriptionsBaseVM12 != null) {
                                        manageSubscriptionsBaseVM12.restartService();
                                    }
                                }
                            }
                        });
                    }
                }
            }
            manageSubscriptionsBaseVM5 = accountSettingsSubscriptionFragment.f49131g;
            if (manageSubscriptionsBaseVM5 != null) {
                manageSubscriptionsBaseVM5.getCancelSubUIDetails();
            }
            manageSubscriptionsBaseVM6 = accountSettingsSubscriptionFragment.f49131g;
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
            if ((cancelSubUIDetails != null ? cancelSubUIDetails.f10695a : null) == null) {
                if (customTextButton != null) {
                    customTextButton.setVisibility(8);
                }
                if (customTextView != null) {
                    customTextView.setVisibility(0);
                }
                if (customTextView != null) {
                    customTextView.setLinksClickable(true);
                }
                if (cancelSubUIDetails != null && (str = cancelSubUIDetails.f10696b) != null && customTextView != null) {
                    C4153i c4153i = C4153i.f51285a;
                    Spanned spannedFromHtml = Html.fromHtml(str, 0);
                    kotlin.jvm.internal.l.e(spannedFromHtml, "null cannot be cast to non-null type android.text.Spannable");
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
                    customTextButton.setText(cancelSubUIDetails.f10695a);
                }
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new ViewOnClickListenerC3323u(accountSettingsSubscriptionFragment, 2));
                }
            }
        } else {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM9 = accountSettingsSubscriptionFragment.f49131g;
            List<SubscriptionDetail> listSubscriptionsList = manageSubscriptionsBaseVM9 != null ? manageSubscriptionsBaseVM9.subscriptionsList() : null;
            if (listSubscriptionsList == null || listSubscriptionsList.isEmpty()) {
                recyclerView = accountSettingsSubscriptionFragment.f49132h;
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
                manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM != null) {
                    currentSubscriptionUIDetails = manageSubscriptionsBaseVM.getCurrentSubscriptionUIDetails();
                } else {
                    currentSubscriptionUIDetails = null;
                }
                if (currentSubscriptionUIDetails != null) {
                    currentSubscriptionUIDetails.toString();
                    customTextView4 = accountSettingsSubscriptionFragment.f49127c;
                    if (customTextView4 != null) {
                        customTextView4.setVisibility(0);
                    }
                    view5 = accountSettingsSubscriptionFragment.f49130f;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    view6 = accountSettingsSubscriptionFragment.f49130f;
                    if (view6 != null) {
                        viewFindViewById = view6.findViewById(R.id.title);
                    } else {
                        viewFindViewById = null;
                    }
                    kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                    ((CustomTextView) viewFindViewById).setText(currentSubscriptionUIDetails.f10696b);
                    if (currentSubscriptionUIDetails.f10697c == null) {
                        view11 = accountSettingsSubscriptionFragment.f49130f;
                        if (view11 != null) {
                            viewFindViewById5.setVisibility(8);
                        }
                    } else {
                        view7 = accountSettingsSubscriptionFragment.f49130f;
                        if (view7 != null) {
                            viewFindViewById2 = view7.findViewById(R.id.description);
                        } else {
                            viewFindViewById2 = null;
                        }
                        kotlin.jvm.internal.l.e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                        ((CustomTextView) viewFindViewById2).setText(currentSubscriptionUIDetails.f10697c);
                    }
                    view8 = accountSettingsSubscriptionFragment.getView();
                    if (view8 != null) {
                        viewFindViewById3 = view8.findViewById(R.id.subscription_aristotle_am_explanation);
                    } else {
                        viewFindViewById3 = null;
                    }
                    if (currentSubscriptionUIDetails.f10699e != null) {
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(0);
                        }
                        if (viewFindViewById3 != null) {
                            viewFindViewById4 = viewFindViewById3.findViewById(R.id.description);
                        } else {
                            viewFindViewById4 = null;
                        }
                        kotlin.jvm.internal.l.e(viewFindViewById4, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
                        ((CustomTextView) viewFindViewById4).setText(currentSubscriptionUIDetails.f10699e);
                    }
                    view9 = accountSettingsSubscriptionFragment.f49130f;
                    if (view9 != null) {
                        customTextView5 = (CustomTextView) view9.findViewById(R.id.preference_secondary_text);
                    } else {
                        customTextView5 = null;
                    }
                    if (currentSubscriptionUIDetails.f10698d != null) {
                        if (customTextView5 != null) {
                            customTextView5.setVisibility(0);
                        }
                        if (customTextView5 != null) {
                            customTextView5.setText(currentSubscriptionUIDetails.f10698d);
                        }
                    }
                    view10 = accountSettingsSubscriptionFragment.f49130f;
                    if (view10 != null) {
                        customTextView6 = (CustomTextView) view10.findViewById(R.id.tertiary_text);
                    } else {
                        customTextView6 = null;
                    }
                    if (currentSubscriptionUIDetails.f10700f != null) {
                        if (customTextView6 != null) {
                            customTextView6.setVisibility(0);
                        }
                        if (customTextView6 != null) {
                            customTextView6.setText(currentSubscriptionUIDetails.f10700f);
                        }
                    }
                } else {
                    intentE = J0.e(accountSettingsSubscriptionFragment.requireActivity(), "subscriptionoffers", "offers", null, "settings", null);
                    manageSubscriptionsBaseVM2 = accountSettingsSubscriptionFragment.f49131g;
                    if (manageSubscriptionsBaseVM2 != null) {
                        startIntentLiveData.postValue(new Pair<>(intentE, 2332));
                    }
                }
                manageSubscriptionsBaseVM3 = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM3 != null) {
                    offersUIDetails = manageSubscriptionsBaseVM3.getOffersUIDetails();
                } else {
                    offersUIDetails = null;
                }
                manageSubscriptionsBaseVM4 = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM4 != null) {
                    customTextView2 = accountSettingsSubscriptionFragment.f49128d;
                    if (customTextView2 != null) {
                        customTextView2.setVisibility(0);
                    }
                    customTextView3 = accountSettingsSubscriptionFragment.f49128d;
                    if (customTextView3 != null) {
                        K7.a aVarComponent2 = offersUIDetails.component1();
                        kotlin.jvm.internal.l.d(aVarComponent2);
                        customTextView3.setText(aVarComponent2.f10695a);
                    }
                    if (offersUIDetails.component1() != null) {
                        bVar = new Ja.b(accountSettingsSubscriptionFragment.requireContext(), 0, offersUIDetails.component2());
                        nonScrollableListView = accountSettingsSubscriptionFragment.f49129e;
                        if (nonScrollableListView != null) {
                            nonScrollableListView.setAdapter((ListAdapter) bVar);
                        }
                        nonScrollableListView2 = accountSettingsSubscriptionFragment.f49129e;
                        if (nonScrollableListView2 != null) {
                            nonScrollableListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.apple.android.music.settings.fragment.a
                                @Override // android.widget.AdapterView.OnItemClickListener
                                public final void onItemClick(AdapterView adapterView, View view12, int i11, long j10) {
                                    H<Boolean> isReadyLiveData;
                                    K7.a aVar2 = (K7.a) ((List) offersUIDetails.component2()).get(i11);
                                    AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = accountSettingsSubscriptionFragment;
                                    String str3 = accountSettingsSubscriptionFragment2.f49126b;
                                    String str4 = aVar2.f10702h;
                                    if (str4 != null) {
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment2.f49131g;
                                        if (manageSubscriptionsBaseVM10 != null && manageSubscriptionsBaseVM10.isReady()) {
                                            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM11 = accountSettingsSubscriptionFragment2.f49131g;
                                            if (manageSubscriptionsBaseVM11 != null) {
                                                ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment2.requireActivity();
                                                kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                                                manageSubscriptionsBaseVM11.onOfferClicked(activityC2871tRequireActivity, str4);
                                                return;
                                            }
                                            return;
                                        }
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM12 = accountSettingsSubscriptionFragment2.f49131g;
                                        if (manageSubscriptionsBaseVM12 != null && (isReadyLiveData = manageSubscriptionsBaseVM12.getIsReadyLiveData()) != null) {
                                            isReadyLiveData.observe(accountSettingsSubscriptionFragment2.getViewLifecycleOwner(), new AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0(new C3457e0(accountSettingsSubscriptionFragment2, 3, str4)));
                                        }
                                        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM13 = accountSettingsSubscriptionFragment2.f49131g;
                                        if (manageSubscriptionsBaseVM13 != null) {
                                            manageSubscriptionsBaseVM13.restartService();
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
                manageSubscriptionsBaseVM5 = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM5 != null) {
                    manageSubscriptionsBaseVM5.getCancelSubUIDetails();
                }
                manageSubscriptionsBaseVM6 = accountSettingsSubscriptionFragment.f49131g;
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
                if ((cancelSubUIDetails != null ? cancelSubUIDetails.f10695a : null) == null) {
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
                        C4153i c4153i2 = C4153i.f51285a;
                        Spanned spannedFromHtml2 = Html.fromHtml(str, 0);
                        kotlin.jvm.internal.l.e(spannedFromHtml2, "null cannot be cast to non-null type android.text.Spannable");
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
                        customTextButton.setText(cancelSubUIDetails.f10695a);
                    }
                    if (customTextButton != null) {
                        customTextButton.setOnClickListener(new ViewOnClickListenerC3323u(accountSettingsSubscriptionFragment, 2));
                    }
                }
            } else {
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM10 = accountSettingsSubscriptionFragment.f49131g;
                List<SubscriptionDetail> listSubscriptionsList2 = manageSubscriptionsBaseVM10 != null ? manageSubscriptionsBaseVM10.subscriptionsList() : null;
                kotlin.jvm.internal.l.d(listSubscriptionsList2);
                RecyclerView recyclerView2 = accountSettingsSubscriptionFragment.f49132h;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                View view12 = accountSettingsSubscriptionFragment.getView();
                if (view12 != null && (viewFindViewById8 = view12.findViewById(R.id.subscription_detail_view)) != null) {
                    viewFindViewById8.setVisibility(8);
                }
                NonScrollableListView nonScrollableListView3 = accountSettingsSubscriptionFragment.f49129e;
                if (nonScrollableListView3 != null) {
                    nonScrollableListView3.setVisibility(8);
                }
                RecyclerView recyclerView3 = accountSettingsSubscriptionFragment.f49132h;
                if (recyclerView3 != null) {
                    accountSettingsSubscriptionFragment.requireContext();
                    recyclerView3.setLayoutManager(new LinearLayoutManager(1));
                }
                RecyclerView recyclerView4 = accountSettingsSubscriptionFragment.f49132h;
                if (recyclerView4 != null) {
                    recyclerView4.setAdapter(accountSettingsSubscriptionFragment.new b(listSubscriptionsList2));
                }
            }
        }
        accountSettingsSubscriptionFragment.showLoader(false);
        return Unit.f62964a;
    }
}
