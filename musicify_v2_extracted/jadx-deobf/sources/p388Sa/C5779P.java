package p388Sa;

import android.net.Uri;
import android.os.Bundle;
import bi.C10083v;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11397s;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p387S9.C5762e;
import p408Ta.AbstractC6399b;
import p408Ta.C6407f;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7570g;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Sa.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5779P implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19478c;

    public /* synthetic */ C5779P(Object obj, int i10, Object obj2) {
        this.f19476a = i10;
        this.f19477b = obj;
        this.f19478c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        FuseSkuDetails fuseSkuDetailsM15690o1;
        List<FuseSkuDetails> skuList;
        String sku;
        ArrayList arrayList;
        FuseSkuDetails fuseSkuDetails;
        int i10 = 0;
        Object obj2 = this.f19478c;
        Object obj3 = this.f19477b;
        switch (this.f19476a) {
            case 0:
                return SDKLinkedAppsSettingsViewModel.getPreferenceItems$lambda$9$lambda$8((C5762e) obj3, (InterfaceC21237p) obj2, ((Boolean) obj).booleanValue());
            case 1:
                InterfaceC7570g colorBlob = (InterfaceC7570g) obj;
                C19981l.m26525g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                C6407f c6407f = (C6407f) obj2;
                colorBlob.mo10027a(((Number) pair.getFirst()).floatValue() * (-0.225f), (((Number) pair.getSecond()).floatValue() * (-c6407f.f21555c.m8661b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.35f)));
                AbstractC6399b abstractC6399b = c6407f.f21554b;
                colorBlob.mo10028b(abstractC6399b.m8661b().getFirst().floatValue() * 0.45f, abstractC6399b.m8661b().getSecond().floatValue() * 0.15f, colorBlob.mo10034t());
                return Unit.f64582a;
            case 2:
                return FamilyMemberDetailsViewModel.getPreferenceItems$lambda$23$lambda$21((InterfaceC21237p) obj2, (FamilyMemberDetailsViewModel.AbstractC12550e.e) obj3, ((Boolean) obj).booleanValue());
            case 3:
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                OffersFragment offersFragment = (OffersFragment) obj3;
                if (!offersFragment.f41289y) {
                    offersFragment.f41289y = true;
                    Bundle arguments = offersFragment.getArguments();
                    Serializable serializable = arguments != null ? arguments.getSerializable("pageParams") : null;
                    Map map = serializable instanceof Map ? (Map) serializable : null;
                    String str = map != null ? (String) map.get("url") : null;
                    if (str != null ? C19981l.m26521c(Uri.parse(str).getQueryParameter(offersFragment.f41279c), offersFragment.f41280d) : false) {
                        skuList = fuseSkuDetailsResponse.getSkuList();
                        if (skuList != null) {
                            arrayList = new ArrayList();
                            for (Object obj4 : skuList) {
                                if (((FuseSkuDetails) obj4).isFamily()) {
                                    arrayList.add(obj4);
                                }
                            }
                            fuseSkuDetails = (FuseSkuDetails) C10083v.m14449e0(0, arrayList);
                            if (fuseSkuDetails != null) {
                                sku = fuseSkuDetails.getSku();
                            } else {
                                sku = null;
                            }
                        } else {
                            sku = null;
                        }
                        if (sku != null) {
                            offersFragment.m15691n1().setSelectedOffer(OffersFragment.m15690o1(sku, fuseSkuDetailsResponse.getSkuList()));
                        }
                    } else {
                        Bundle arguments2 = offersFragment.getArguments();
                        if (arguments2 != null && arguments2.getBoolean("key_preselectfamilyplan")) {
                            skuList = fuseSkuDetailsResponse.getSkuList();
                            if (skuList != null) {
                                arrayList = new ArrayList();
                                while (r10.hasNext()) {
                                    if (((FuseSkuDetails) obj4).isFamily()) {
                                        arrayList.add(obj4);
                                    }
                                }
                                fuseSkuDetails = (FuseSkuDetails) C10083v.m14449e0(0, arrayList);
                                if (fuseSkuDetails != null) {
                                    sku = fuseSkuDetails.getSku();
                                } else {
                                    sku = null;
                                }
                            } else {
                                sku = null;
                            }
                            if (sku != null) {
                                offersFragment.m15691n1().setSelectedOffer(OffersFragment.m15690o1(sku, fuseSkuDetailsResponse.getSkuList()));
                            }
                        }
                    }
                }
                GoogleBillingViewModel googleBillingViewModelM15691n1 = offersFragment.m15691n1();
                if (offersFragment.m15691n1().getSelectedOffer() != null) {
                    List<FuseSkuDetails> skuList2 = fuseSkuDetailsResponse.getSkuList();
                    FuseSkuDetails selectedOffer = offersFragment.m15691n1().getSelectedOffer();
                    fuseSkuDetailsM15690o1 = OffersFragment.m15690o1(selectedOffer != null ? selectedOffer.getSku() : null, skuList2);
                    if (fuseSkuDetailsM15690o1 == null) {
                        fuseSkuDetailsM15690o1 = offersFragment.m15691n1().getSelectedOffer();
                    }
                } else {
                    fuseSkuDetailsM15690o1 = OffersFragment.m15690o1(fuseSkuDetailsResponse.getDefaultSkuId(), fuseSkuDetailsResponse.getSkuList());
                }
                googleBillingViewModelM15691n1.setSelectedOffer(fuseSkuDetailsM15690o1);
                if (offersFragment.m15691n1().getSelectedOffer() != null) {
                    FuseSkuDetails selectedOffer2 = offersFragment.m15691n1().getSelectedOffer();
                    C19981l.m26522d(selectedOffer2);
                    offersFragment.m15693q1(selectedOffer2);
                }
                List<FuseSkuDetails> skuList3 = fuseSkuDetailsResponse.getSkuList();
                List<FuseSkuDetails> list = skuList3;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    List<FuseSkuDetails> list2 = skuList3;
                    for (Object obj5 : list2) {
                        FuseSkuDetails fuseSkuDetails2 = (FuseSkuDetails) obj5;
                        if (!fuseSkuDetails2.isFamily() && !fuseSkuDetails2.isStudent()) {
                            arrayList2.add(obj5);
                        }
                    }
                    for (Object obj6 : list2) {
                        if (((FuseSkuDetails) obj6).isFamily()) {
                            arrayList2.add(obj6);
                        }
                    }
                    for (Object obj7 : list2) {
                        if (((FuseSkuDetails) obj7).isStudent()) {
                            arrayList2.add(obj7);
                        }
                    }
                    skuList3.size();
                    arrayList2.toString();
                    skuList3 = arrayList2;
                }
                ((OffersEpoxyController) obj2).setData(skuList3);
                List<FuseSkuDetails> skuList4 = fuseSkuDetailsResponse.getSkuList();
                ArrayList arrayList3 = new ArrayList();
                List<FuseSkuDetails> list3 = skuList4;
                if (list3 != null && !list3.isEmpty()) {
                    Iterator<T> it = skuList4.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((FuseSkuDetails) it.next()).getId());
                    }
                }
                offersFragment.f41281e = arrayList3;
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i(offersFragment, null);
                CustomTextButton customTextButton = offersFragment.f41284h;
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new ViewOnClickListenerC11397s(offersFragment, i10, fuseSkuDetailsResponse));
                }
                if (offersFragment.m15691n1().getContinuePurchaseAfterAuth()) {
                    offersFragment.m15691n1().setContinuePurchaseAfterAuth(false);
                    offersFragment.m15692p1(fuseSkuDetailsResponse);
                }
                offersFragment.showLoader(false, false);
                return Unit.f64582a;
            case 4:
                return Long.valueOf(EmojiGroupDao_Impl.insert$lambda$0((EmojiGroupDao_Impl) obj3, (EmojiGroup) obj2, (InterfaceC21050a) obj));
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) ((InterfaceC21222a) obj3).invoke()).floatValue());
                graphicsLayer.mo9340F(((Number) ((InterfaceC21222a) obj2).invoke()).floatValue());
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5779P(InterfaceC21237p interfaceC21237p, FamilyMemberDetailsViewModel.AbstractC12550e.e eVar) {
        this.f19476a = 2;
        this.f19478c = interfaceC21237p;
        this.f19477b = eVar;
    }
}
