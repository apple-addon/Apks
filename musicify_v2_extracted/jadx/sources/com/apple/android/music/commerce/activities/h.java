package com.apple.android.music.commerce.activities;

import Ck.I;
import I3.RunnableC1303y;
import com.apple.android.music.common.activity.BaseActivity;
import kotlin.Unit;
import p242la.C5376t0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40000a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40002c;

    public /* synthetic */ h(I i10, BaseActivity baseActivity) {
        this.f40001b = baseActivity;
        this.f40002c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f40002c;
        Object obj4 = this.f40001b;
        switch (this.f40000a) {
            case 0:
                int i10 = StoreBaseActivity.f39972n0;
                ((BaseActivity) obj4).runOnUiThread(new RunnableC1303y((I) obj3, 2));
                break;
            default:
                ((Integer) obj2).getClass();
                O0.i.a aVar = (O0.i.a) obj3;
                C5376t0.b(com.apple.android.music.library3.librarypin.o.m(1), aVar, (String) obj4, (InterfaceC6988n) obj);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ h(String str, O0.i.a aVar, int i10) {
        this.f40001b = str;
        this.f40002c = aVar;
    }
}
