package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13021m0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6562g f45960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.a f45961b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f45962c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.b f45963d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f45964e;

    public C13021m0(C6562g c6562g, AbstractC6565j.a aVar, C6562g c6562g2, AbstractC6565j.b bVar, float f10) {
        this.f45960a = c6562g;
        this.f45961b = aVar;
        this.f45962c = c6562g2;
        this.f45963d = bVar;
        this.f45964e = f10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6562g c6562g = this.f45960a;
        C6561f.m8853b(constrainAs, c6562g.f22073g, this.f45961b, 4, 0.0f, 0.0f, 120);
        C6561f.m8854c(constrainAs, this.f45962c.f22072f, this.f45963d, this.f45964e, 0.0f, 120);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
