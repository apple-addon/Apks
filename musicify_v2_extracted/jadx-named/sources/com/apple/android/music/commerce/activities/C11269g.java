package com.apple.android.music.commerce.activities;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p352Qg.RunnableC4794e;
import p610e0.C18218c;
import p610e0.InterfaceC18222g;
import p648g0.C18609o;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11269g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41177a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41178b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f41179c;

    public /* synthetic */ C11269g(StoreBaseActivity storeBaseActivity, InterfaceC21233l interfaceC21233l) {
        this.f41178b = storeBaseActivity;
        this.f41179c = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f41179c;
        Object obj4 = this.f41178b;
        switch (this.f41177a) {
            case 0:
                int i10 = StoreBaseActivity.f41152n0;
                StoreBaseActivity storeBaseActivity = (StoreBaseActivity) obj4;
                storeBaseActivity.getClass();
                storeBaseActivity.runOnUiThread(new RunnableC4794e((InterfaceC21233l) obj3, 2));
                break;
            default:
                ((Integer) obj2).getClass();
                C18609o.m24736a((InterfaceC18222g) obj4, (C18218c) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11269g(InterfaceC18222g interfaceC18222g, C18218c c18218c, int i10) {
        this.f41178b = interfaceC18222g;
        this.f41179c = c18218c;
    }
}
