package com.apple.android.music.commerce.activities;

import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import la.C20286t0;
import p064Ck.C0661I;
import p174I3.RunnableC2254y;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11270h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41180a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41181b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f41182c;

    public /* synthetic */ C11270h(C0661I c0661i, BaseActivity baseActivity) {
        this.f41181b = baseActivity;
        this.f41182c = c0661i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f41182c;
        Object obj4 = this.f41181b;
        switch (this.f41180a) {
            case 0:
                int i10 = StoreBaseActivity.f41152n0;
                ((BaseActivity) obj4).runOnUiThread(new RunnableC2254y((C0661I) obj3, 2));
                break;
            default:
                ((Integer) obj2).getClass();
                InterfaceC4280i.a aVar = (InterfaceC4280i.a) obj3;
                C20286t0.m26771b(C13017o.m16738m(1), aVar, (String) obj4, (InterfaceC25604n) obj);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11270h(String str, InterfaceC4280i.a aVar, int i10) {
        this.f41181b = str;
        this.f41182c = aVar;
    }
}
