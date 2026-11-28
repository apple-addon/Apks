package E5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Qj.u0, Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f3195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3196c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3197a;

    public c() {
            r1 = this;
            r0 = 0
            r1.f3197a = r0
            r1.<init>()
            F5.f r1 = F5.f.f3888a
            r1.getClass()
            F5.f.a()
            return
    }

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f3197a = r1
            r0.<init>()
            return
    }

    public static final android.view.inputmethod.ExtractedText c(E1.L r4) {
            android.view.inputmethod.ExtractedText r0 = new android.view.inputmethod.ExtractedText
            r0.<init>()
            z1.c r1 = r4.f3071a
            java.lang.String r1 = r1.f86347b
            r0.text = r1
            r2 = 0
            r0.startOffset = r2
            int r1 = r1.length()
            r0.partialEndOffset = r1
            r1 = -1
            r0.partialStartOffset = r1
            long r1 = r4.f3072b
            int r3 = p507z1.W.g(r1)
            r0.selectionStart = r3
            int r1 = p507z1.W.f(r1)
            r0.selectionEnd = r1
            z1.c r4 = r4.f3071a
            java.lang.String r4 = r4.f86347b
            r1 = 10
            boolean r4 = Gj.A.G(r4, r1)
            r4 = r4 ^ 1
            r0.flags = r4
            return r0
    }

    public static final java.lang.Object d(p108ei.e r2, java.lang.Object r3, java.lang.Object r4, p308oi.p r5, kotlin.coroutines.Continuation r6) {
            java.lang.Object r4 = Uj.C.c(r2, r4)
            Rj.z r0 = new Rj.z     // Catch: java.lang.Throwable -> L10
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L10
            if (r5 != 0) goto L12
            java.lang.Object r3 = com.apple.android.music.library3.W.e(r5, r3, r0)     // Catch: java.lang.Throwable -> L10
            goto L1a
        L10:
            r3 = move-exception
            goto L27
        L12:
            r1 = 2
            kotlin.jvm.internal.J.d(r1, r5)     // Catch: java.lang.Throwable -> L10
            java.lang.Object r3 = r5.invoke(r3, r0)     // Catch: java.lang.Throwable -> L10
        L1a:
            Uj.C.a(r2, r4)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r2) goto L26
            java.lang.String r2 = "frame"
            kotlin.jvm.internal.l.g(r6, r2)
        L26:
            return r3
        L27:
            Uj.C.a(r2, r4)
            throw r3
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f3197a
            switch(r0) {
                case 4: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r0 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.r5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r0
            boolean r0 = r0.e()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            com.google.android.gms.internal.measurement.L5 r0 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.P5 r0 = (com.google.android.gms.internal.measurement.P5) r0
            boolean r0 = r0.f()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // Qj.u0
    public Qj.InterfaceC1832g b(Qj.x0 r1) {
            r0 = this;
            Qj.s0 r0 = Qj.s0.START
            Qj.j r1 = new Qj.j
            r1.<init>(r0)
            return r1
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f3197a
            switch(r0) {
                case 3: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = super.toString()
            return r1
        La:
            java.lang.String r1 = "SharingStarted.Eagerly"
            return r1
    }
}
