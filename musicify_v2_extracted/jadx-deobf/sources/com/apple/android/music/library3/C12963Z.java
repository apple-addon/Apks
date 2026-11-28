package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12963Z implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f45773a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f45774b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f45775c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6562g f45776d;

    public C12963Z(AbstractC6565j.b bVar, AbstractC6565j.b bVar2, C6562g c6562g, C6562g c6562g2) {
        this.f45773a = bVar;
        this.f45774b = bVar2;
        this.f45775c = c6562g;
        this.f45776d = c6562g2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f45773a, this.f45774b, 0.0f, 0.0f, 124);
        float f10 = 3;
        C6561f.m8853b(constrainAs, this.f45775c.f22073g, this.f45776d.f22071e, f10, f10, 0.0f, 112);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
