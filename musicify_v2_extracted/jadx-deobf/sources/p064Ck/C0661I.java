package p064Ck;

import ai.C8537n;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.room.MultiRoomEpoxyController;
import com.apple.android.music.room.MultiRoomFragment;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p137G7.C1573a;
import p171I0.C2170c;
import p262M9.C3671p;
import p295O1.C4296j;
import p558b0.C9634S;
import p558b0.C9650X0;
import p658gc.C18715d;
import p731k8.C19795g1;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;

/* JADX INFO: renamed from: Ck.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0661I implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2214c;

    public /* synthetic */ C0661I(Object obj, int i10, Object obj2) {
        this.f2212a = i10;
        this.f2213b = obj;
        this.f2214c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Bundle bundleM19359c;
        MediaEntity mediaEntity;
        Title title;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        Object obj2 = this.f2214c;
        Object obj3 = this.f2213b;
        switch (this.f2212a) {
            case 0:
                InterfaceC0700l item = (InterfaceC0700l) obj;
                C19981l.m26525g(item, "item");
                C0663K c0663k = (C0663K) obj3;
                if (c0663k.f2233r.contains(item.getKey())) {
                    int i10 = C0663K.a.f2240d[c0663k.f2222g.ordinal()];
                    if (i10 == 1) {
                        int i11 = C0663K.a.f2237a[c0663k.m1258f().ordinal()];
                        InterfaceC0700l interfaceC0700l = (InterfaceC0700l) obj2;
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new C8537n();
                            }
                            if (((int) (item.mo1265d() & 4294967295L)) == ((int) (interfaceC0700l.mo1265d() & 4294967295L))) {
                            }
                        } else if (((int) (item.mo1265d() >> 32)) == ((int) (interfaceC0700l.mo1265d() >> 32))) {
                        }
                    } else if (i10 != 2) {
                        throw new C8537n();
                    }
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 1:
                ((InterfaceC21233l) obj3).invoke(obj);
                ((InterfaceC21233l) obj2).invoke(obj);
                return Unit.f64582a;
            case 2:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayListM13993d = C9634S.m13993d((List) obj3, ((C9650X0) obj2).f34961a);
                if (arrayListM13993d != null) {
                    int size = arrayListM13993d.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        Pair pair = (Pair) arrayListM13993d.get(i12);
                        AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) pair.component1();
                        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) pair.component2();
                        AbstractC20556y0.a.m27087j(aVar, abstractC20556y0, interfaceC21222a != null ? ((C4296j) interfaceC21222a.invoke()).f14583a : 0L);
                    }
                }
                return Unit.f64582a;
            case 3:
                int i13 = BaseActivity.f42337R0;
                BaseActivity baseActivity = (BaseActivity) obj3;
                baseActivity.getClass();
                C15504K0 c15504k0 = (C15504K0) obj2;
                if (!((Boolean) obj).booleanValue() || !C15502J0.m19365i(c15504k0.f52521a)) {
                    if (C15502J0.m19365i(c15504k0.f52521a) && C15564i.m19436s() == EnumC15595x.HAS_CIP_LINKED_INDICATOR) {
                        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
                        StoreListener.m19379c(new StoreListener.C15523c());
                    } else {
                        String str = c15504k0.f52521a;
                        if (C15502J0.m19364h(baseActivity, str)) {
                            baseActivity.m15658W(c15504k0);
                        } else {
                            C18715d.m24829d().getClass();
                            if (!C18715d.m24831f(baseActivity)) {
                                baseActivity.m15971Q0();
                            } else if (!baseActivity.m12337M().m12166Q()) {
                                if ("subscribe".equals(str)) {
                                    HashMap map = new HashMap();
                                    if ("splash" == "splash") {
                                        map.put("reason", "welcomeAppLaunch");
                                    }
                                    bundleM19359c = C15502J0.m19361e(baseActivity, "subscribe", "splash", null, "welcome", map).getExtras();
                                } else if ("redeemsrv_success".equals(str)) {
                                    baseActivity.f41153j0.getClass();
                                    bundleM19359c = C15502J0.m19360d(null, null, "upsell", null, null, null).getExtras();
                                } else {
                                    String str2 = c15504k0.f52523c;
                                    String str3 = c15504k0.f52522b;
                                    if (str.equalsIgnoreCase("sonosauth")) {
                                        bundleM19359c = new Bundle();
                                        bundleM19359c.putString("bag_key", "sonosauth");
                                        bundleM19359c.putSerializable("request_params", null);
                                    } else if (str.equalsIgnoreCase("welcome-carrier")) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("bag_key", "sonosauth");
                                        bundle.putSerializable("request_params", null);
                                        bundleM19359c = new Bundle();
                                        bundleM19359c.putString("bag_key", "sonosauth");
                                        bundleM19359c.putSerializable("request_params", null);
                                    } else {
                                        bundleM19359c = str.equalsIgnoreCase("pipl_required") ? C15502J0.m19359c(null, "https://apps.mzstatic.com/content/e522f431ae254056b615da223530d623/privacy-consent", str2) : C15502J0.m19359c(str, null, str2);
                                    }
                                    if (str3 != null) {
                                        bundleM19359c.putString("reason", str3);
                                    }
                                }
                                if (bundleM19359c != null) {
                                    bundleM19359c.putBoolean("isTablet", C15557f1.m19406j(baseActivity));
                                    bundleM19359c.putInt("fragment_requestcode", 1001);
                                    HashMap<String, String> map2 = c15504k0.f52524d;
                                    if (c15504k0.f52525e != null) {
                                        if (map2 == null) {
                                            map2 = new HashMap<>();
                                        }
                                        map2.put("adamId", c15504k0.f52525e.getId());
                                    }
                                    if (map2 != null) {
                                        bundleM19359c.putSerializable("request_params", map2);
                                    }
                                }
                                C3671p.m5685b(baseActivity, R.id.store_page_fragment_dialog, bundleM19359c);
                            }
                        }
                    }
                }
                return null;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                int i14 = MultiRoomFragment.f49942f;
                Objects.toString(mediaApiResponse);
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj3;
                multiRoomFragment.showLoader(false);
                if (mediaApiResponse != null) {
                    MediaEntity[] data = mediaApiResponse.getData();
                    if (data != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null) {
                        ((MultiRoomEpoxyController) obj2).setData(mediaEntity);
                        Attributes attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            attributes.getName();
                        }
                        Attributes attributes2 = mediaEntity.getAttributes();
                        if (attributes2 != null && (title = attributes2.getTitle()) != null) {
                            title.getStringForDisplay();
                        }
                        if (mediaEntity.hasUber()) {
                            ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = multiRoomFragment.f49943a;
                            if (scrollInterceptingEpoxyRecyclerView != null) {
                                InterfaceC9131C viewLifecycleOwner = multiRoomFragment.getViewLifecycleOwner();
                                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                C11934a.m16096c(scrollInterceptingEpoxyRecyclerView, viewLifecycleOwner, multiRoomFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                            }
                        } else {
                            ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView2 = multiRoomFragment.f49943a;
                            if (scrollInterceptingEpoxyRecyclerView2 != null) {
                                InterfaceC9131C viewLifecycleOwner2 = multiRoomFragment.getViewLifecycleOwner();
                                C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                                C11934a.m16097d(scrollInterceptingEpoxyRecyclerView2, viewLifecycleOwner2, multiRoomFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
                            }
                        }
                        multiRoomFragment.m18845s1(mediaEntity);
                    }
                } else {
                    multiRoomFragment.showResponseErrorPage(true);
                }
                return Unit.f64582a;
            case 5:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C19795g1 c19795g1 = new C19795g1((ConcertHubLocationPickerFragment.C12211c) obj2);
                InterfaceC9131C interfaceC9131C = (InterfaceC9131C) obj3;
                interfaceC9131C.getLifecycle().mo12769a(c19795g1);
                return new C2170c(interfaceC9131C, 1, c19795g1);
            default:
                return ReplayRoomFragment.launchShareBottomSheet$lambda$18((ReplayRoomFragment) obj3, (File) obj2, (String) obj);
        }
    }
}
