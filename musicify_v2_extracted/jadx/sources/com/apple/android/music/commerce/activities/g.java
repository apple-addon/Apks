package com.apple.android.music.commerce.activities;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39997a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39999c;

    public /* synthetic */ g(StoreBaseActivity storeBaseActivity, p308oi.l lVar) {
        this.f39998b = storeBaseActivity;
        this.f39999c = lVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39999c;
        Object obj4 = this.f39998b;
        switch (this.f39997a) {
            case 0:
                int i10 = StoreBaseActivity.f39972n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj4;
                storeBaseActivity.getClass();
                storeBaseActivity.runOnUiThread(new Qg.e((p308oi.l) obj3, 2));
                break;
            default:
                ((Integer) obj2).getClass();
                p132g0.o.a((p090e0.g) obj4, (p090e0.c) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ g(p090e0.g gVar, p090e0.c cVar, int i10) {
        this.f39998b = gVar;
        this.f39999c = cVar;
    }
}
