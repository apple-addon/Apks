package Sb;

import U1.C2423f;
import U1.C2424g;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2306w0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2424g f20521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f20522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f20524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20526g;

    public C2306w0(U1.j.b bVar, C2424g c2424g, float f10, boolean z10, float f11, U1.j.a aVar, U1.j.a aVar2) {
        this.f20520a = bVar;
        this.f20521b = c2424g;
        this.f20522c = f10;
        this.f20523d = z10;
        this.f20524e = f11;
        this.f20525f = aVar;
        this.f20526g = aVar2;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        C2423f.c(constrainAs, this.f20520a, this.f20521b.f21793d, this.f20522c, this.f20523d ? this.f20524e : 0, 112);
        C2423f.b(constrainAs, this.f20525f, this.f20526g, 0.0f, 0.0f, 0.0f, 60);
        constrainAs.d(new U1.w("spread"));
        return Unit.f62964a;
    }
}
