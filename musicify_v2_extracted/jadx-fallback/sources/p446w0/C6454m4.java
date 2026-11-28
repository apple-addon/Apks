package p446w0;

/* JADX INFO: renamed from: w0.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SheetState$animateTo$2", f = "SheetDefaults.kt", l = {245}, m = "invokeSuspend")
public final class C6454m4 extends p150gi.i implements p308oi.r<p466x0.InterfaceC6738i, p466x0.V<p446w0.EnumC6468o4>, p446w0.EnumC6468o4, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ p466x0.InterfaceC6738i f79402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ p466x0.V f79403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ p446w0.EnumC6468o4 f79404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f79405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f79406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ I.E<java.lang.Float> f79407g;

    public C6454m4(p446w0.C6461n4 r1, float r2, I.E<java.lang.Float> r3, kotlin.coroutines.Continuation<? super p446w0.C6454m4> r4) {
            r0 = this;
            r0.f79405e = r1
            r0.f79406f = r2
            r0.f79407g = r3
            r1 = 4
            r0.<init>(r1, r4)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(p466x0.InterfaceC6738i r4, p466x0.V<p446w0.EnumC6468o4> r5, p446w0.EnumC6468o4 r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r3 = this;
            x0.i r4 = (p466x0.InterfaceC6738i) r4
            x0.V r5 = (p466x0.V) r5
            w0.o4 r6 = (p446w0.EnumC6468o4) r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            w0.m4 r0 = new w0.m4
            w0.n4 r1 = r3.f79405e
            float r2 = r3.f79406f
            I.E<java.lang.Float> r3 = r3.f79407g
            r0.<init>(r1, r2, r3, r7)
            r0.f79402b = r4
            r0.f79403c = r5
            r0.f79404d = r6
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r3 = r0.invokeSuspend(r3)
            return r3
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f79401a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r11)
            goto L63
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            p020ai.r.b(r11)
            x0.i r11 = r10.f79402b
            x0.V r1 = r10.f79403c
            w0.o4 r3 = r10.f79404d
            float r5 = r1.c(r3)
            boolean r1 = java.lang.Float.isNaN(r5)
            if (r1 != 0) goto L63
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            w0.n4 r3 = r10.f79405e
            x0.v<w0.o4> r4 = r3.f79432d
            z0.z0 r4 = r4.f82718j
            float r4 = r4.a()
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L40
            r3 = 0
        L3e:
            r4 = r3
            goto L49
        L40:
            x0.v<w0.o4> r3 = r3.f79432d
            z0.z0 r3 = r3.f82718j
            float r3 = r3.a()
            goto L3e
        L49:
            r1.f62966a = r4
            w0.l4 r8 = new w0.l4
            r8.<init>(r11, r1)
            r11 = 0
            r10.f79402b = r11
            r10.f79403c = r11
            r10.f79401a = r2
            float r6 = r10.f79406f
            I.E<java.lang.Float> r7 = r10.f79407g
            r9 = r10
            java.lang.Object r10 = I.C1269v0.a(r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L63
            return r0
        L63:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
