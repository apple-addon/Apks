package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2424g f44546d;

    public Z(U1.j.b bVar, U1.j.b bVar2, C2424g c2424g, C2424g c2424g2) {
        this.f44543a = bVar;
        this.f44544b = bVar2;
        this.f44545c = c2424g;
        this.f44546d = c2424g2;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44543a, this.f44544b, 0.0f, 0.0f, 124);
        float f10 = 3;
        C2423f.b(constrainAs, this.f44545c.f21796g, this.f44546d.f21794e, f10, f10, 0.0f, 112);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
