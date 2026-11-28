package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2424g f44322d;

    public D0(C2424g c2424g, U1.j.a aVar, U1.j.b bVar, U1.j.b bVar2) {
        this.f44319a = bVar;
        this.f44320b = bVar2;
        this.f44321c = aVar;
        this.f44322d = c2424g;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44319a, this.f44320b, 0.0f, 0.0f, 124);
        C2423f.b(constrainAs, this.f44321c, this.f44322d.f21794e, 0.0f, 0.0f, 0.0f, 124);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
