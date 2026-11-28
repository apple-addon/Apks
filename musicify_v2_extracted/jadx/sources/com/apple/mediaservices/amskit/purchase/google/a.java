package com.apple.mediaservices.amskit.purchase.google;

import com.apple.mediaservices.amskit.authentication.AuthContext;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51812d;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i10) {
        this.f51809a = i10;
        this.f51810b = obj;
        this.f51811c = obj2;
        this.f51812d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f51809a) {
            case 0:
                GooglePurchaseTask googlePurchaseTask = (GooglePurchaseTask) this.f51811c;
                return GooglePurchaseTask.purchase_DFOHRDs$lambda$9((FinanceRequestHandler) this.f51810b, googlePurchaseTask, (AuthContext) this.f51812d, (ExecuteHTTPRequestTask.OptionsBuilder) obj);
            default:
                String newVal = (String) obj;
                kotlin.jvm.internal.l.g(newVal, "newVal");
                if (!newVal.equals((String) ((InterfaceC7000t0) this.f51811c).getValue())) {
                    ((InterfaceC7000t0) this.f51812d).setValue(Boolean.TRUE);
                }
                ((l) this.f51810b).invoke(newVal);
                return Unit.f62964a;
        }
    }
}
