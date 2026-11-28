package Sb;

/* JADX INFO: renamed from: Sb.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2306w0 implements p308oi.l<U1.C2423f, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U1.j.b f20520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.C2424g f20521b;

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

    public C2306w0(U1.j.b r1, U1.C2424g r2, float r3, boolean r4, float r5, U1.j.a r6, U1.j.a r7) {
            r0 = this;
            r0.<init>()
            r0.f20520a = r1
            r0.f20521b = r2
            r0.f20522c = r3
            r0.f20523d = r4
            r0.f20524e = r5
            r0.f20525f = r6
            r0.f20526g = r7
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(U1.C2423f r8) {
            r7 = this;
            r0 = r8
            U1.f r0 = (U1.C2423f) r0
            java.lang.String r8 = "$this$constrainAs"
            kotlin.jvm.internal.l.g(r0, r8)
            U1.g r8 = r7.f20521b
            boolean r1 = r7.f20523d
            if (r1 == 0) goto L12
            float r1 = r7.f20524e
        L10:
            r4 = r1
            goto L15
        L12:
            r1 = 0
            float r1 = (float) r1
            goto L10
        L15:
            float r3 = r7.f20522c
            r5 = 112(0x70, float:1.57E-43)
            U1.j$b r1 = r7.f20520a
            U1.j$b r2 = r8.f21793d
            U1.C2423f.c(r0, r1, r2, r3, r4, r5)
            U1.j$a r1 = r7.f20525f
            r4 = 0
            r6 = 60
            U1.j$a r2 = r7.f20526g
            r3 = 0
            r5 = 0
            U1.C2423f.b(r0, r1, r2, r3, r4, r5, r6)
            U1.w r7 = new U1.w
            java.lang.String r8 = "spread"
            r7.<init>(r8)
            r0.d(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
