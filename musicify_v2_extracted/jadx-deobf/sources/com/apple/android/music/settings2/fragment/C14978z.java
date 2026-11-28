package com.apple.android.music.settings2.fragment;

import ai.C8537n;
import android.content.Context;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15571l;
import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p388Sa.EnumC5771H;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p712ja.C19367B;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24154n4;
import p984z0.C25549S;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14978z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50954a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50955b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f50956c;

    public /* synthetic */ C14978z(Object obj, int i10, Object obj2) {
        this.f50954a = i10;
        this.f50955b = obj;
        this.f50956c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f50956c;
        Object obj3 = this.f50955b;
        switch (this.f50954a) {
            case 0:
                String value = (String) obj;
                int i10 = InternalDebugSettingsFragment.f50743l0;
                C19981l.m26525g(value, "value");
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj3;
                internalDebugSettingsFragment.getClass();
                int i11 = InternalDebugSettingsFragment.C14894e.f50785a[((EnumC5771H) obj2).ordinal()];
                if (i11 == 1) {
                    C15564i.f52666a.getClass();
                    CookieStoreInterface cookieStoreInterfaceM26793e = C0767v.m1394e().m26793e();
                    C1708A.m2860Q(value);
                    cookieStoreInterfaceM26793e.setCookieFromHeaderValue("itfe=" + ((Object) 0) + ";path=/;domain=.apple.com", -1L);
                    C0767v.m1394e().m26792d().reset();
                    C4063L0 c4063l0M2943c = C1725p.m2943c();
                    C7858c c7858c = C4087Y.f13770a;
                    C4101g.m6219a(C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b)), null, null, new C15571l(2, null), 3);
                } else {
                    if (i11 != 2) {
                        throw new C8537n();
                    }
                    C19367B c19367b = C19367B.f61946a;
                    C19367B.m25674b().m25683h(C19367B.f61958m, value);
                }
                internalDebugSettingsFragment.m19002v1().dismissTextInputDialog();
                return Unit.f64582a;
            case 1:
                return PageViewKt.PageView$lambda$9$lambda$8((PageViewState) obj3, (Context) obj2, (C25549S) obj);
            default:
                if (!((C24154n4) obj3).m30410d()) {
                    ((InterfaceC21222a) obj2).invoke();
                }
                return Unit.f64582a;
        }
    }
}
