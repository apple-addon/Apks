package com.apple.android.music.library3;

import U1.C2423f;
import U1.C2424g;
import com.apple.android.music.playback.BR;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3720x0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f44808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f44809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2424g f44810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44811e;

    public C3720x0(float f10, C2424g c2424g, U1.j.a aVar, U1.j.b bVar, U1.j.b bVar2) {
        this.f44807a = bVar;
        this.f44808b = bVar2;
        this.f44809c = aVar;
        this.f44810d = c2424g;
        this.f44811e = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f44807a, this.f44808b, 0.0f, 0.0f, 124);
        C2424g c2424g = this.f44810d;
        C2423f.b(constrainAs, this.f44809c, c2424g.f21794e, 0.0f, this.f44811e, 0.0f, BR.displayTextTitle);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
