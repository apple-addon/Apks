package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13025o0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6562g f45974a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f45975b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f45976c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6562g f45977d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC6565j.a f45978e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f45979f;

    public C13025o0(C6562g c6562g, AbstractC6565j.b bVar, float f10, C6562g c6562g2, AbstractC6565j.a aVar, float f11) {
        this.f45974a = c6562g;
        this.f45975b = bVar;
        this.f45976c = f10;
        this.f45977d = c6562g2;
        this.f45978e = aVar;
        this.f45979f = f11;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6562g c6562g = this.f45974a;
        C6561f.m8854c(constrainAs, c6562g.f22072f, this.f45975b, this.f45976c, 0.0f, 56);
        C6562g c6562g2 = this.f45977d;
        C6561f.m8853b(constrainAs, c6562g2.f22073g, this.f45978e, this.f45979f, 0.0f, 0.0f, 120);
        constrainAs.m8855d(new C6578w("wrap"));
        constrainAs.f22067i.m29330d(new C6578w("wrap"), C6561f.f22058j[1]);
        return Unit.f64582a;
    }
}
