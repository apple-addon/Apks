package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13023n0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6562g f45967a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f45968b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6565j.a f45969c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6562g f45970d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f45971e;

    public C13023n0(C6562g c6562g, float f10, AbstractC6565j.a aVar, C6562g c6562g2, float f11) {
        this.f45967a = c6562g;
        this.f45968b = f10;
        this.f45969c = aVar;
        this.f45970d = c6562g2;
        this.f45971e = f11;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        constrainAs.m8855d(new C6578w("spread"));
        C6562g c6562g = this.f45967a;
        C6561f.m8854c(constrainAs, c6562g.f22072f, constrainAs.f22061c.f22072f, this.f45968b, 0.0f, 120);
        C6561f.m8853b(constrainAs, this.f45969c, this.f45970d.f22071e, this.f45971e, 0.0f, 0.0f, 120);
        return Unit.f64582a;
    }
}
