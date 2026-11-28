package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13047z0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f46052a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.b f46053b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6562g f46054c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.a f46055d;

    public C13047z0(C6562g c6562g, AbstractC6565j.a aVar, AbstractC6565j.b bVar, AbstractC6565j.b bVar2) {
        this.f46052a = bVar;
        this.f46053b = bVar2;
        this.f46054c = c6562g;
        this.f46055d = aVar;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8854c(constrainAs, this.f46052a, this.f46053b, 0.0f, 0.0f, 124);
        C6562g c6562g = this.f46054c;
        C6561f.m8853b(constrainAs, c6562g.f22073g, this.f46055d, 0.0f, 0.0f, 0.0f, 124);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
