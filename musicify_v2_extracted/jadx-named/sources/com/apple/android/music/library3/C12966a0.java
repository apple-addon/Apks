package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12966a0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f45787a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f45788b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f45789c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.a f45790d;

    public C12966a0(C6562g c6562g, AbstractC6565j.a aVar, AbstractC6565j.b bVar, AbstractC6565j.b bVar2) {
        this.f45787a = bVar;
        this.f45788b = bVar2;
        this.f45789c = c6562g;
        this.f45790d = aVar;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f45787a, this.f45788b, 0.0f, 0.0f, 124);
        float f10 = 0;
        C6561f.m8853b(constrainAs, this.f45789c.f22073g, this.f45790d, f10, f10, 0.0f, 112);
        constrainAs.m8855d(new C6578w("wrap"));
        constrainAs.f22067i.m29330d(new C6578w("wrap"), C6561f.f22058j[1]);
        return Unit.f64582a;
    }
}
