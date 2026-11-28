package Sb;

import U1.C2423f;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2313x0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f20551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f20554f;

    public C2313x0(U1.j.a aVar, U1.j.a aVar2, float f10, U1.j.b bVar, U1.j.b bVar2, float f11) {
        this.f20549a = aVar;
        this.f20550b = aVar2;
        this.f20551c = f10;
        this.f20552d = bVar;
        this.f20553e = bVar2;
        this.f20554f = f11;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.b(constrainAs, this.f20549a, this.f20550b, this.f20551c, 0.0f, 0.0f, 120);
        C2423f.c(constrainAs, this.f20552d, this.f20553e, this.f20554f, 0.0f, 120);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
