package Ck;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.room.MultiRoomEpoxyController;
import com.apple.android.music.room.MultiRoomFragment;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.X0;
import p221k8.C5190g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2216c;

    public /* synthetic */ I(Object obj, int i10, Object obj2) {
        this.f2214a = i10;
        this.f2215b = obj;
        this.f2216c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Bundle bundleC;
        MediaEntity mediaEntity;
        Title title;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        Object obj2 = this.f2216c;
        Object obj3 = this.f2215b;
        switch (this.f2214a) {
            case 0:
                InterfaceC1027l item = (InterfaceC1027l) obj;
                kotlin.jvm.internal.l.g(item, "item");
                K k10 = (K) obj3;
                if (k10.f2234r.contains(item.getKey())) {
                    int i10 = K.a.f2241d[k10.f2224g.ordinal()];
                    if (i10 == 1) {
                        int i11 = K.a.f2238a[k10.f().ordinal()];
                        InterfaceC1027l interfaceC1027l = (InterfaceC1027l) obj2;
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new p020ai.n();
                            }
                            if (((int) (item.d() & 4294967295L)) == ((int) (interfaceC1027l.d() & 4294967295L))) {
                            }
                        } else if (((int) (item.d() >> 32)) == ((int) (interfaceC1027l.d() >> 32))) {
                        }
                    } else if (i10 != 2) {
                        throw new p020ai.n();
                    }
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 1:
                ((p308oi.l) obj3).invoke(obj);
                ((p308oi.l) obj2).invoke(obj);
                return Unit.f62964a;
            case 2:
                m1.y0.a aVar = (m1.y0.a) obj;
                ArrayList arrayListD = p024b0.S.d((List) obj3, ((X0) obj2).f34432a);
                if (arrayListD != null) {
                    int size = arrayListD.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        Pair pair = (Pair) arrayListD.get(i12);
                        p252m1.y0 y0Var = (p252m1.y0) pair.component1();
                        p308oi.a aVar2 = (p308oi.a) pair.component2();
                        m1.y0.a.j(aVar, y0Var, aVar2 != null ? ((O1.j) aVar2.invoke()).f14400a : 0L);
                    }
                }
                return Unit.f62964a;
            case 3:
                int i13 = BaseActivity.f41145R0;
                BaseActivity baseActivity = (BaseActivity) obj3;
                baseActivity.getClass();
                K0 k11 = (K0) obj2;
                if (!((Boolean) obj).booleanValue() || !J0.i(k11.f51141a)) {
                    if (J0.i(k11.f51141a) && C4153i.s() == EnumC4182x.HAS_CIP_LINKED_INDICATOR) {
                        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
                        StoreListener.c(new StoreListener.c());
                    } else {
                        String str = k11.f51141a;
                        if (J0.h(baseActivity, str)) {
                            baseActivity.W(k11);
                        } else {
                            p144gc.d.d().getClass();
                            if (!p144gc.d.f(baseActivity)) {
                                baseActivity.Q0();
                            } else if (!baseActivity.M().Q()) {
                                if ("subscribe".equals(str)) {
                                    HashMap map = new HashMap();
                                    if ("splash" == "splash") {
                                        map.put("reason", "welcomeAppLaunch");
                                    }
                                    bundleC = J0.e(baseActivity, "subscribe", "splash", null, "welcome", map).getExtras();
                                } else if ("redeemsrv_success".equals(str)) {
                                    baseActivity.f39973j0.getClass();
                                    bundleC = J0.d(null, null, "upsell", null, null, null).getExtras();
                                } else {
                                    String str2 = k11.f51143c;
                                    String str3 = k11.f51142b;
                                    if (str.equalsIgnoreCase("sonosauth")) {
                                        bundleC = new Bundle();
                                        bundleC.putString("bag_key", "sonosauth");
                                        bundleC.putSerializable("request_params", null);
                                    } else if (str.equalsIgnoreCase("welcome-carrier")) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("bag_key", "sonosauth");
                                        bundle.putSerializable("request_params", null);
                                        bundleC = new Bundle();
                                        bundleC.putString("bag_key", "sonosauth");
                                        bundleC.putSerializable("request_params", null);
                                    } else {
                                        bundleC = str.equalsIgnoreCase("pipl_required") ? J0.c(null, "https://apps.mzstatic.com/content/e522f431ae254056b615da223530d623/privacy-consent", str2) : J0.c(str, null, str2);
                                    }
                                    if (str3 != null) {
                                        bundleC.putString("reason", str3);
                                    }
                                }
                                if (bundleC != null) {
                                    bundleC.putBoolean("isTablet", f1.j(baseActivity));
                                    bundleC.putInt("fragment_requestcode", 1001);
                                    HashMap<String, String> map2 = k11.f51144d;
                                    if (k11.f51145e != null) {
                                        if (map2 == null) {
                                            map2 = new HashMap<>();
                                        }
                                        map2.put("adamId", k11.f51145e.getId());
                                    }
                                    if (map2 != null) {
                                        bundleC.putSerializable("request_params", map2);
                                    }
                                }
                                M9.p.b(baseActivity, R.id.store_page_fragment_dialog, bundleC);
                            }
                        }
                    }
                }
                return null;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                int i14 = MultiRoomFragment.f48582f;
                Objects.toString(mediaApiResponse);
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj3;
                multiRoomFragment.showLoader(false);
                if (mediaApiResponse != null) {
                    MediaEntity[] data = mediaApiResponse.getData();
                    if (data != null && (mediaEntity = (MediaEntity) p042bi.n.S(data)) != null) {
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
                            ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = multiRoomFragment.f48583a;
                            if (scrollInterceptingEpoxyRecyclerView != null) {
                                androidx.lifecycle.C viewLifecycleOwner = multiRoomFragment.getViewLifecycleOwner();
                                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(scrollInterceptingEpoxyRecyclerView, viewLifecycleOwner, multiRoomFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
                            }
                        } else {
                            ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView2 = multiRoomFragment.f48583a;
                            if (scrollInterceptingEpoxyRecyclerView2 != null) {
                                androidx.lifecycle.C viewLifecycleOwner2 = multiRoomFragment.getViewLifecycleOwner();
                                kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(scrollInterceptingEpoxyRecyclerView2, viewLifecycleOwner2, multiRoomFragment.getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
                            }
                        }
                        multiRoomFragment.s1(mediaEntity);
                    }
                } else {
                    multiRoomFragment.showResponseErrorPage(true);
                }
                return Unit.f62964a;
            case 5:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                C5190g1 c5190g1 = new C5190g1((ConcertHubLocationPickerFragment.c) obj2);
                androidx.lifecycle.C c10 = (androidx.lifecycle.C) obj3;
                c10.getLifecycle().a(c5190g1);
                return new I0.c(c10, 1, c5190g1);
            default:
                return ReplayRoomFragment.launchShareBottomSheet$lambda$18((ReplayRoomFragment) obj3, (File) obj2, (String) obj);
        }
    }
}
