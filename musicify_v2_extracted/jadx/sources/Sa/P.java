package Sa;

import Ta.AbstractC2377b;
import Ta.C2381f;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel;
import com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController;
import com.apple.android.music.commerce.fragments.OffersFragment;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3384s;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19231c;

    public /* synthetic */ P(Object obj, int i10, Object obj2) {
        this.f19229a = i10;
        this.f19230b = obj;
        this.f19231c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        FuseSkuDetails fuseSkuDetailsO1;
        List<FuseSkuDetails> skuList;
        String sku;
        ArrayList arrayList;
        FuseSkuDetails fuseSkuDetails;
        int i10 = 0;
        Object obj2 = this.f19231c;
        Object obj3 = this.f19230b;
        switch (this.f19229a) {
            case 0:
                return SDKLinkedAppsSettingsViewModel.getPreferenceItems$lambda$9$lambda$8((S9.e) obj3, (p308oi.p) obj2, ((Boolean) obj).booleanValue());
            case 1:
                X0.g colorBlob = (X0.g) obj;
                kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                C2381f c2381f = (C2381f) obj2;
                colorBlob.a(((Number) pair.getFirst()).floatValue() * (-0.225f), (((Number) pair.getSecond()).floatValue() * (-c2381f.f21290c.b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.35f)));
                AbstractC2377b abstractC2377b = c2381f.f21289b;
                colorBlob.b(abstractC2377b.b().getFirst().floatValue() * 0.45f, abstractC2377b.b().getSecond().floatValue() * 0.15f, colorBlob.t());
                return Unit.f62964a;
            case 2:
                return FamilyMemberDetailsViewModel.getPreferenceItems$lambda$23$lambda$21((p308oi.p) obj2, (FamilyMemberDetailsViewModel.e.C0523e) obj3, ((Boolean) obj).booleanValue());
            case 3:
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                OffersFragment offersFragment = (OffersFragment) obj3;
                if (!offersFragment.f40108y) {
                    offersFragment.f40108y = true;
                    Bundle arguments = offersFragment.getArguments();
                    Serializable serializable = arguments != null ? arguments.getSerializable("pageParams") : null;
                    Map map = serializable instanceof Map ? (Map) serializable : null;
                    String str = map != null ? (String) map.get("url") : null;
                    if (str != null ? kotlin.jvm.internal.l.c(Uri.parse(str).getQueryParameter(offersFragment.f40099c), offersFragment.f40100d) : false) {
                        skuList = fuseSkuDetailsResponse.getSkuList();
                        if (skuList != null) {
                            arrayList = new ArrayList();
                            for (Object obj4 : skuList) {
                                if (((FuseSkuDetails) obj4).isFamily()) {
                                    arrayList.add(obj4);
                                }
                            }
                            fuseSkuDetails = (FuseSkuDetails) p042bi.v.e0(0, arrayList);
                            if (fuseSkuDetails != null) {
                                sku = fuseSkuDetails.getSku();
                            } else {
                                sku = null;
                            }
                        } else {
                            sku = null;
                        }
                        if (sku != null) {
                            offersFragment.n1().setSelectedOffer(OffersFragment.o1(sku, fuseSkuDetailsResponse.getSkuList()));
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
                                fuseSkuDetails = (FuseSkuDetails) p042bi.v.e0(0, arrayList);
                                if (fuseSkuDetails != null) {
                                    sku = fuseSkuDetails.getSku();
                                } else {
                                    sku = null;
                                }
                            } else {
                                sku = null;
                            }
                            if (sku != null) {
                                offersFragment.n1().setSelectedOffer(OffersFragment.o1(sku, fuseSkuDetailsResponse.getSkuList()));
                            }
                        }
                    }
                }
                GoogleBillingViewModel googleBillingViewModelN1 = offersFragment.n1();
                if (offersFragment.n1().getSelectedOffer() != null) {
                    List<FuseSkuDetails> skuList2 = fuseSkuDetailsResponse.getSkuList();
                    FuseSkuDetails selectedOffer = offersFragment.n1().getSelectedOffer();
                    fuseSkuDetailsO1 = OffersFragment.o1(selectedOffer != null ? selectedOffer.getSku() : null, skuList2);
                    if (fuseSkuDetailsO1 == null) {
                        fuseSkuDetailsO1 = offersFragment.n1().getSelectedOffer();
                    }
                } else {
                    fuseSkuDetailsO1 = OffersFragment.o1(fuseSkuDetailsResponse.getDefaultSkuId(), fuseSkuDetailsResponse.getSkuList());
                }
                googleBillingViewModelN1.setSelectedOffer(fuseSkuDetailsO1);
                if (offersFragment.n1().getSelectedOffer() != null) {
                    FuseSkuDetails selectedOffer2 = offersFragment.n1().getSelectedOffer();
                    kotlin.jvm.internal.l.d(selectedOffer2);
                    offersFragment.q1(selectedOffer2);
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
                offersFragment.f40101e = arrayList3;
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i(offersFragment, null);
                CustomTextButton customTextButton = offersFragment.f40104h;
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new ViewOnClickListenerC3384s(offersFragment, i10, fuseSkuDetailsResponse));
                }
                if (offersFragment.n1().getContinuePurchaseAfterAuth()) {
                    offersFragment.n1().setContinuePurchaseAfterAuth(false);
                    offersFragment.p1(fuseSkuDetailsResponse);
                }
                offersFragment.showLoader(false, false);
                return Unit.f62964a;
            case 4:
                return Long.valueOf(EmojiGroupDao_Impl.insert$lambda$0((EmojiGroupDao_Impl) obj3, (EmojiGroup) obj2, (p295o5.a) obj));
            default:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) ((p308oi.a) obj3).invoke()).floatValue());
                graphicsLayer.F(((Number) ((p308oi.a) obj2).invoke()).floatValue());
                return Unit.f62964a;
        }
    }

    public /* synthetic */ P(p308oi.p pVar, FamilyMemberDetailsViewModel.e.C0523e c0523e) {
        this.f19229a = 2;
        this.f19231c = pVar;
        this.f19230b = c0523e;
    }
}
