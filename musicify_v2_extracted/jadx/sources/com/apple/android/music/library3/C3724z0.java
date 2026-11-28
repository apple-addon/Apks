package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3724z0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44824d;

    public C3724z0(C2424g c2424g, U1.j.a aVar, U1.j.b bVar, U1.j.b bVar2) {
        this.f44821a = bVar;
        this.f44822b = bVar2;
        this.f44823c = c2424g;
        this.f44824d = aVar;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44821a, this.f44822b, 0.0f, 0.0f, 124);
        C2424g c2424g = this.f44823c;
        C2423f.b(constrainAs, c2424g.f21796g, this.f44824d, 0.0f, 0.0f, 0.0f, 124);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
