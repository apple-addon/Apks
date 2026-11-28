package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12997l0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6562g f45887a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6562g f45888b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f45889c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.a f45890d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC6565j.a f45891e;

    public C12997l0(C6562g c6562g, C6562g c6562g2, float f10, AbstractC6565j.a aVar, AbstractC6565j.a aVar2) {
        this.f45887a = c6562g;
        this.f45888b = c6562g2;
        this.f45889c = f10;
        this.f45890d = aVar;
        this.f45891e = aVar2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f45887a.f22072f, this.f45888b.f22070d, this.f45889c, 0.0f, 120);
        C6561f.m8853b(constrainAs, this.f45890d, this.f45891e, 0.0f, 0.0f, 0.0f, 60);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
