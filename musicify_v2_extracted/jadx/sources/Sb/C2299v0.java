package Sb;

import U1.C2423f;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2299v0 implements p308oi.l<C2423f, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20508d;

    public C2299v0(U1.j.b bVar, U1.j.a aVar, U1.j.a aVar2, boolean z10) {
        this.f20505a = bVar;
        this.f20506b = aVar;
        this.f20507c = aVar2;
        this.f20508d = z10;
    }

    @Override // p308oi.l
    public final Unit invoke(C2423f c2423f) {
        C2423f constrainAs = c2423f;
        kotlin.jvm.internal.l.g(constrainAs, "$this$constrainAs");
        U1.I.a(constrainAs.f21785d, this.f20505a, 0.0f, 6);
        C2423f.b(constrainAs, this.f20506b, this.f20507c, 0.0f, 0.0f, this.f20508d ? 0.0f : 0.5f, 60);
        return Unit.f62964a;
    }
}
