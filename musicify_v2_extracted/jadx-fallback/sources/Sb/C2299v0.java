package Sb;

/* JADX INFO: renamed from: Sb.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2299v0 implements p308oi.l<U1.C2423f, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.j.a f20507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20508d;

    public C2299v0(U1.j.b r1, U1.j.a r2, U1.j.a r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f20505a = r1
            r0.f20506b = r2
            r0.f20507c = r3
            r0.f20508d = r4
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(U1.C2423f r8) {
            r7 = this;
            r0 = r8
            U1.f r0 = (U1.C2423f) r0
            java.lang.String r8 = "$this$constrainAs"
            kotlin.jvm.internal.l.g(r0, r8)
            U1.j$b r8 = r7.f20505a
            r1 = 6
            U1.t r2 = r0.f21785d
            r3 = 0
            U1.I.a(r2, r8, r3, r1)
            boolean r8 = r7.f20508d
            if (r8 == 0) goto L17
        L15:
            r5 = r3
            goto L1a
        L17:
            r3 = 1056964608(0x3f000000, float:0.5)
            goto L15
        L1a:
            U1.j$a r1 = r7.f20506b
            U1.j$a r2 = r7.f20507c
            r4 = 0
            r6 = 60
            r3 = 0
            U1.C2423f.b(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
