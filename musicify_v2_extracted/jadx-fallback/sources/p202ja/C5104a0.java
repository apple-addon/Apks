package p202ja;

/* JADX INFO: renamed from: ja.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5104a0 implements Qj.InterfaceC1832g<com.apple.android.medialibrary.library.MediaLibrary.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f60643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p202ja.Y f60644b;

    /* JADX INFO: renamed from: ja.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f60645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.Y f60646b;

        /* JADX INFO: renamed from: ja.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToPlaylistsBehaviorFlow$$inlined$map$1$2", f = "LibraryPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0723a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f60647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60648b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p202ja.C5104a0.a f60649c;

            public C0723a(p202ja.C5104a0.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f60649c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f60647a = r2
                    int r2 = r1.f60648b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f60648b = r2
                    ja.a0$a r2 = r1.f60649c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1, p202ja.Y r2) {
                r0 = this;
                r0.<init>()
                r0.f60645a = r1
                r0.f60646b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                boolean r0 = r6 instanceof p202ja.C5104a0.a.C0723a
                if (r0 == 0) goto L13
                r0 = r6
                ja.a0$a$a r0 = (p202ja.C5104a0.a.C0723a) r0
                int r1 = r0.f60648b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f60648b = r1
                goto L18
            L13:
                ja.a0$a$a r0 = new ja.a0$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f60647a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f60648b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r6)
                goto L58
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r6)
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                ja.Y r6 = p202ja.Y.f60604a
                ja.Y r6 = r4.f60646b
                r6.getClass()
                com.apple.android.medialibrary.library.MediaLibrary$b[] r6 = com.apple.android.medialibrary.library.MediaLibrary.b.values()
                if (r5 < 0) goto L4b
                int r2 = r6.length
                if (r5 >= r2) goto L4b
                r5 = r6[r5]
                goto L4d
            L4b:
                com.apple.android.medialibrary.library.MediaLibrary$b r5 = p202ja.Y.f60591C
            L4d:
                r0.f60648b = r3
                Qj.h r4 = r4.f60645a
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L58
                return r1
            L58:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C5104a0(Qj.InterfaceC1832g r1, p202ja.Y r2) {
            r0 = this;
            r0.<init>()
            r0.f60643a = r1
            r0.f60644b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.medialibrary.library.MediaLibrary.b> r3, kotlin.coroutines.Continuation r4) {
            r2 = this;
            ja.a0$a r0 = new ja.a0$a
            ja.Y r1 = r2.f60644b
            r0.<init>(r3, r1)
            Qj.g r2 = r2.f60643a
            java.lang.Object r2 = r2.collect(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L12
            return r2
        L12:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
