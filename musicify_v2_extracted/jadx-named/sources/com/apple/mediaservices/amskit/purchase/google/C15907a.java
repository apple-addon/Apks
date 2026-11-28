package com.apple.mediaservices.amskit.purchase.google;

import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.google.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15907a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53219a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53220b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53221c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53222d;

    public /* synthetic */ C15907a(Object obj, Object obj2, Object obj3, int i10) {
        this.f53219a = i10;
        this.f53220b = obj;
        this.f53221c = obj2;
        this.f53222d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f53219a) {
            case 0:
                GooglePurchaseTask googlePurchaseTask = (GooglePurchaseTask) this.f53221c;
                return GooglePurchaseTask.purchase_DFOHRDs$lambda$9((FinanceRequestHandler) this.f53220b, googlePurchaseTask, (AuthContext) this.f53222d, (ExecuteHTTPRequestTask.OptionsBuilder) obj);
            default:
                String newVal = (String) obj;
                C19981l.m26525g(newVal, "newVal");
                if (!newVal.equals((String) ((InterfaceC25623t0) this.f53221c).getValue())) {
                    ((InterfaceC25623t0) this.f53222d).setValue(Boolean.TRUE);
                }
                ((InterfaceC21233l) this.f53220b).invoke(newVal);
                return Unit.f64582a;
        }
    }
}
