package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.SharedArtworkKt$rememberSharedArtwork$1$1", f = "SharedArtwork.kt", l = {111}, m = "invokeSuspend")
public final class U2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f19848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f19850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f19854h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<Sb.R2> f19855j;

    public U2(android.content.Context r1, java.lang.String r2, float r3, java.lang.String r4, java.lang.String r5, int r6, int r7, p506z0.InterfaceC7000t0<Sb.R2> r8, kotlin.coroutines.Continuation<? super Sb.U2> r9) {
            r0 = this;
            r0.f19848b = r1
            r0.f19849c = r2
            r0.f19850d = r3
            r0.f19851e = r4
            r0.f19852f = r5
            r0.f19853g = r6
            r0.f19854h = r7
            r0.f19855j = r8
            r1 = 2
            r0.<init>(r1, r9)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
            r10 = this;
            Sb.U2 r0 = new Sb.U2
            int r7 = r10.f19854h
            z0.t0<Sb.R2> r8 = r10.f19855j
            android.content.Context r1 = r10.f19848b
            java.lang.String r2 = r10.f19849c
            float r3 = r10.f19850d
            java.lang.String r4 = r10.f19851e
            java.lang.String r5 = r10.f19852f
            int r6 = r10.f19853g
            r9 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Sb.U2 r0 = (Sb.U2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f19847a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L3f
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            java.lang.String r7 = r9.f19852f
            r8 = 0
            android.content.Context r3 = r9.f19848b
            java.lang.String r4 = r9.f19849c
            float r5 = r9.f19850d
            java.lang.String r6 = r9.f19851e
            i6.g$a r10 = Sb.F0.b(r3, r4, r5, r6, r7, r8)
            int r1 = r9.f19853g
            int r3 = r9.f19854h
            r10.e(r1, r3)
            i6.g r10 = r10.a()
            X5.g r1 = com.apple.android.music.common.coil.f.a()
            r9.f19847a = r2
            java.lang.Object r10 = r1.b(r10, r9)
            if (r10 != r0) goto L3f
            return r0
        L3f:
            boolean r0 = r10 instanceof p178i6.o
            r1 = 0
            if (r0 == 0) goto L47
            i6.o r10 = (p178i6.o) r10
            goto L48
        L47:
            r10 = r1
        L48:
            r0 = 0
            if (r10 == 0) goto L5b
            android.graphics.drawable.Drawable r3 = r10.f59657a
            if (r3 == 0) goto L5b
            r4 = 7
            android.graphics.Bitmap r3 = p292o2.b.b(r3, r0, r0, r4)
            if (r3 == 0) goto L5b
            V0.g r1 = new V0.g
            r1.<init>(r3)
        L5b:
            if (r10 == 0) goto L6d
            if (r1 == 0) goto L6d
            Sb.R2$b r3 = new Sb.R2$b
            Z5.f r4 = Z5.f.MEMORY_CACHE
            Z5.f r10 = r10.f59659c
            if (r10 != r4) goto L68
            goto L69
        L68:
            r2 = r0
        L69:
            r3.<init>(r1, r2)
            goto L6f
        L6d:
            Sb.R2$c r3 = Sb.R2.c.f19747a
        L6f:
            z0.t0<Sb.R2> r9 = r9.f19855j
            r9.setValue(r3)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
