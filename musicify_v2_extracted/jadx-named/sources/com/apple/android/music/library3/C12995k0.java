package com.apple.android.music.library3;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.InterfaceC6555I;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12995k0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.b f45882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.a f45883b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6565j.a f45884c;

    public C12995k0(AbstractC6565j.b bVar, AbstractC6565j.a aVar, AbstractC6565j.a aVar2) {
        this.f45882a = bVar;
        this.f45883b = aVar;
        this.f45884c = aVar2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        InterfaceC6555I.m8849a(constrainAs.f22062d, this.f45882a, 0.0f, 6);
        C6561f.m8853b(constrainAs, this.f45883b, this.f45884c, 0.0f, 0.0f, 0.0f, 60);
        return Unit.f64582a;
    }
}
