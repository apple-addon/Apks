package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import com.apple.android.music.playback.BR;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3722y0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2424g f44816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2424g f44817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44818e;

    public C3722y0(U1.j.b bVar, U1.j.b bVar2, C2424g c2424g, C2424g c2424g2, float f10) {
        this.f44814a = bVar;
        this.f44815b = bVar2;
        this.f44816c = c2424g;
        this.f44817d = c2424g2;
        this.f44818e = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44814a, this.f44815b, 0.0f, 0.0f, 124);
        C2424g c2424g = this.f44816c;
        C2424g c2424g2 = this.f44817d;
        C2423f.b(constrainAs, c2424g.f21796g, c2424g2.f21794e, 0.0f, this.f44818e, 0.0f, BR.displayTextTitle);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
