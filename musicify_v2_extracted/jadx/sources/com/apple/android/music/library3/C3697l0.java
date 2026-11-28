package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3697l0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2424g f44656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2424g f44657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44660e;

    public C3697l0(C2424g c2424g, C2424g c2424g2, float f10, U1.j.a aVar, U1.j.a aVar2) {
        this.f44656a = c2424g;
        this.f44657b = c2424g2;
        this.f44658c = f10;
        this.f44659d = aVar;
        this.f44660e = aVar2;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44656a.f21795f, this.f44657b.f21793d, this.f44658c, 0.0f, 120);
        C2423f.b(constrainAs, this.f44659d, this.f44660e, 0.0f, 0.0f, 0.0f, 60);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
