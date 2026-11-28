package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Unit;
import p295O1.C4298l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24196t2;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25614q0;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16022d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53350b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53351c;

    public /* synthetic */ C16022d(Object obj, int i10, Object obj2) {
        this.f53349a = i10;
        this.f53350b = obj;
        this.f53351c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f53351c;
        Object obj3 = this.f53350b;
        switch (this.f53349a) {
            case 0:
                return PageViewKt.PageViewDialog$lambda$17$lambda$16$lambda$15((PageViewState) obj3, (PageViewState.Dialog) obj2, (Expected) obj);
            case 1:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Float> c24252k = C24245D.f81908t;
                InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[11];
                interfaceC24253L.mo11527d(c24252k, Float.valueOf(1.0f));
                C24249H.m30468h((String) obj3, interfaceC24253L);
                interfaceC24253L.mo11527d(C24275p.f81979b, new C24260a(null, new C24196t2(0, (InterfaceC21222a) obj2)));
                return Unit.f64582a;
            default:
                C4298l c4298l = (C4298l) obj;
                ((InterfaceC25614q0) obj3).mo31896o((int) (c4298l.f14589a & 4294967295L));
                ((InterfaceC25614q0) obj2).mo31896o((int) (c4298l.f14589a >> 32));
                return Unit.f64582a;
        }
    }
}
