package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3699m0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2424g f44729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44733e;

    public C3699m0(C2424g c2424g, U1.j.a aVar, C2424g c2424g2, U1.j.b bVar, float f10) {
        this.f44729a = c2424g;
        this.f44730b = aVar;
        this.f44731c = c2424g2;
        this.f44732d = bVar;
        this.f44733e = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2424g c2424g = this.f44729a;
        C2423f.b(constrainAs, c2424g.f21796g, this.f44730b, 4, 0.0f, 0.0f, 120);
        C2423f.c(constrainAs, this.f44731c.f21795f, this.f44732d, this.f44733e, 0.0f, 120);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
