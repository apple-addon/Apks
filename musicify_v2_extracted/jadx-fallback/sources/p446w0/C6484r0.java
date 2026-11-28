package p446w0;

/* JADX INFO: renamed from: w0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6484r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f79668a = null;

    /* JADX INFO: renamed from: w0.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6484r0.a f79669a = null;

        static {
                w0.r0$a r0 = new w0.r0$a
                r0.<init>()
                p446w0.C6484r0.a.f79669a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r7 = r10
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r11 = (java.lang.Number) r11
                int r9 = r11.intValue()
                r10 = r9 & 3
                r11 = 2
                r0 = 1
                if (r10 == r11) goto L11
                r10 = r0
                goto L12
            L11:
                r10 = 0
            L12:
                r9 = r9 & r0
                boolean r9 = r7.s(r9, r10)
                if (r9 == 0) goto L27
                w0.A r0 = p446w0.A.f77935a
                r3 = 0
                r8 = 196608(0x30000, float:2.75506E-40)
                r1 = 0
                r2 = 0
                r4 = 0
                r5 = 0
                r0.a(r1, r2, r3, r4, r5, r7, r8)
                goto L2a
            L27:
                r7.I()
            L2a:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: w0.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6484r0.b f79670a = null;

        static {
                w0.r0$b r0 = new w0.r0$b
                r0.<init>()
                p446w0.C6484r0.b.f79670a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r7 = r10
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r11 = (java.lang.Number) r11
                int r9 = r11.intValue()
                r10 = r9 & 3
                r11 = 2
                r0 = 1
                if (r10 == r11) goto L11
                r10 = r0
                goto L12
            L11:
                r10 = 0
            L12:
                r9 = r9 & r0
                boolean r9 = r7.s(r9, r10)
                if (r9 == 0) goto L27
                w0.A r0 = p446w0.A.f77935a
                r3 = 0
                r8 = 196608(0x30000, float:2.75506E-40)
                r1 = 0
                r2 = 0
                r4 = 0
                r5 = 0
                r0.a(r1, r2, r3, r4, r5, r7, r8)
                goto L2a
            L27:
                r7.I()
            L2a:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            w0.r0$a r0 = p446w0.C6484r0.a.f79669a
            H0.h r1 = new H0.h
            r2 = 1121996006(0x42e04ce6, float:112.15019)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p446w0.C6484r0.f79668a = r1
            w0.r0$b r0 = p446w0.C6484r0.b.f79670a
            H0.h r1 = new H0.h
            r2 = 1716959002(0x6656b71a, float:2.5349101E23)
            r1.<init>(r2, r0, r3)
            return
    }
}
