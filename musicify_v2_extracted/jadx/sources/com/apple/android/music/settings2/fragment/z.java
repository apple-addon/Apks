package com.apple.android.music.settings2.fragment;

import Nj.C1699g;
import Nj.L0;
import Nj.Y;
import Sa.H;
import android.content.Context;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4159l;
import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import p446w0.C6461n4;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49585c;

    public /* synthetic */ z(Object obj, int i10, Object obj2) {
        this.f49583a = i10;
        this.f49584b = obj;
        this.f49585c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f49585c;
        Object obj3 = this.f49584b;
        switch (this.f49583a) {
            case 0:
                String value = (String) obj;
                int i10 = InternalDebugSettingsFragment.f49374l0;
                kotlin.jvm.internal.l.g(value, "value");
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj3;
                internalDebugSettingsFragment.getClass();
                int i11 = InternalDebugSettingsFragment.e.f49415a[((H) obj2).ordinal()];
                if (i11 == 1) {
                    C4153i.f51285a.getClass();
                    CookieStoreInterface cookieStoreInterfaceE = D1.v.e().e();
                    Gj.A.Q(value);
                    cookieStoreInterfaceE.setCookieFromHeaderValue("itfe=" + ((Object) 0) + ";path=/;domain=.apple.com", -1L);
                    D1.v.e().d().reset();
                    L0 l0C = Gj.p.c();
                    Xj.c cVar = Y.f13596a;
                    C1699g.a(Nj.H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b)), null, null, new C4159l(2, null), 3);
                } else {
                    if (i11 != 2) {
                        throw new p020ai.n();
                    }
                    p202ja.B b10 = p202ja.B.f60375a;
                    p202ja.B.b().h(p202ja.B.f60386m, value);
                }
                internalDebugSettingsFragment.v1().dismissTextInputDialog();
                return Unit.f62964a;
            case 1:
                return PageViewKt.PageView$lambda$9$lambda$8((PageViewState) obj3, (Context) obj2, (S) obj);
            default:
                if (!((C6461n4) obj3).d()) {
                    ((p308oi.a) obj2).invoke();
                }
                return Unit.f62964a;
        }
    }
}
