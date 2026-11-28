package com.apple.android.music.player;

import Nj.C1699g;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;
import kotlin.Unit;
import p446w0.i6;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45975d;

    public /* synthetic */ K0(Object obj, Object obj2, Object obj3, int i10) {
        this.f45972a = i10;
        this.f45973b = obj;
        this.f45974c = obj2;
        this.f45975d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f45972a) {
            case 0:
                com.apple.android.music.metrics.b.F((BaseActivity) this.f45973b, (CollectionItemView) this.f45974c, (CollectionItemView) this.f45975d);
                break;
            case 1:
                ((p069d1.a) this.f45973b).a(0);
                ((p308oi.p) this.f45974c).invoke(0, (List) this.f45975d);
                break;
            default:
                i6 i6Var = (i6) this.f45973b;
                if (i6Var.b()) {
                    C1699g.c((Nj.G) this.f45974c, null, null, new p466x0.D(i6Var, null), 3);
                    ((InterfaceC7000t0) this.f45975d).setValue(Boolean.FALSE);
                }
                break;
        }
        return Unit.f62964a;
    }
}
