package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44335e;

    public F0(float f10, C2424g c2424g, U1.j.a aVar, U1.j.b bVar, U1.j.b bVar2) {
        this.f44331a = bVar;
        this.f44332b = bVar2;
        this.f44333c = c2424g;
        this.f44334d = aVar;
        this.f44335e = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44331a, this.f44332b, 0.0f, 0.0f, 124);
        C2424g c2424g = this.f44333c;
        C2423f.b(constrainAs, c2424g.f21796g, this.f44334d, this.f44335e, 0.0f, 0.0f, 120);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
