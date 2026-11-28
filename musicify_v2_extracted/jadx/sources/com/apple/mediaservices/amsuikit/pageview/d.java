package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Unit;
import p446w0.C6500t2;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.D;
import p447w1.H;
import p447w1.K;
import p447w1.L;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51938c;

    public /* synthetic */ d(Object obj, int i10, Object obj2) {
        this.f51936a = i10;
        this.f51937b = obj;
        this.f51938c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f51938c;
        Object obj3 = this.f51937b;
        switch (this.f51936a) {
            case 0:
                return PageViewKt.PageViewDialog$lambda$17$lambda$16$lambda$15((PageViewState) obj3, (PageViewState.Dialog) obj2, (Expected) obj);
            case 1:
                L l = (L) obj;
                p445vi.l<Object>[] lVarArr = H.f80111a;
                K<Float> k10 = D.f80084t;
                p445vi.l<Object> lVar = H.f80111a[11];
                l.d(k10, Float.valueOf(1.0f));
                H.h((String) obj3, l);
                l.d(C6561p.f80154b, new C6546a(null, new C6500t2(0, (p308oi.a) obj2)));
                return Unit.f62964a;
            default:
                O1.l lVar2 = (O1.l) obj;
                ((InterfaceC6995q0) obj3).o((int) (lVar2.f14406a & 4294967295L));
                ((InterfaceC6995q0) obj2).o((int) (lVar2.f14406a >> 32));
                return Unit.f62964a;
        }
    }
}
