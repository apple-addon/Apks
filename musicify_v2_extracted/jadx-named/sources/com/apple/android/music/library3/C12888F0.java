package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12888F0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f45560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f45561b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f45562c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.a f45563d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f45564e;

    public C12888F0(float f10, C6562g c6562g, AbstractC6565j.a aVar, AbstractC6565j.b bVar, AbstractC6565j.b bVar2) {
        this.f45560a = bVar;
        this.f45561b = bVar2;
        this.f45562c = c6562g;
        this.f45563d = aVar;
        this.f45564e = f10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f45560a, this.f45561b, 0.0f, 0.0f, 124);
        C6562g c6562g = this.f45562c;
        C6561f.m8853b(constrainAs, c6562g.f22073g, this.f45563d, this.f45564e, 0.0f, 0.0f, 120);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
