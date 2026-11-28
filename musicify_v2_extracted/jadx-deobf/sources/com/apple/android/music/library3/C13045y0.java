package com.apple.android.music.library3;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13045y0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f46045a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f46046b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f46047c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6562g f46048d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f46049e;

    public C13045y0(AbstractC6565j.b bVar, AbstractC6565j.b bVar2, C6562g c6562g, C6562g c6562g2, float f10) {
        this.f46045a = bVar;
        this.f46046b = bVar2;
        this.f46047c = c6562g;
        this.f46048d = c6562g2;
        this.f46049e = f10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f46045a, this.f46046b, 0.0f, 0.0f, 124);
        C6562g c6562g = this.f46047c;
        C6562g c6562g2 = this.f46048d;
        C6561f.m8853b(constrainAs, c6562g.f22073g, c6562g2.f22071e, 0.0f, this.f46049e, 0.0f, C13449BR.displayTextTitle);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
