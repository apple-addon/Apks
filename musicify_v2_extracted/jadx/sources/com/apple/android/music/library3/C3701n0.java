package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3701n0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2424g f44736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f44737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2424g f44739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44740e;

    public C3701n0(C2424g c2424g, float f10, U1.j.a aVar, C2424g c2424g2, float f11) {
        this.f44736a = c2424g;
        this.f44737b = f10;
        this.f44738c = aVar;
        this.f44739d = c2424g2;
        this.f44740e = f11;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        constrainAs.d(new U1.w("spread"));
        C2424g c2424g = this.f44736a;
        C2423f.c(constrainAs, c2424g.f21795f, constrainAs.f21784c.f21795f, this.f44737b, 0.0f, 120);
        C2423f.b(constrainAs, this.f44738c, this.f44739d.f21794e, this.f44740e, 0.0f, 0.0f, 120);
        return Unit.f62964a;
    }
}
