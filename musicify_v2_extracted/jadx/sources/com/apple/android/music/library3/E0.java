package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44328e;

    public E0(float f10, C2424g c2424g, U1.j.a aVar, U1.j.b bVar, U1.j.b bVar2) {
        this.f44324a = bVar;
        this.f44325b = bVar2;
        this.f44326c = c2424g;
        this.f44327d = aVar;
        this.f44328e = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44324a, this.f44325b, 0.0f, 0.0f, 124);
        C2424g c2424g = this.f44326c;
        C2423f.b(constrainAs, c2424g.f21796g, this.f44327d, this.f44328e, 0.0f, 0.0f, 120);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
