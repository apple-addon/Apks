package G6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5059b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5060a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Sh.b {
        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                int r0 = G6.e.f5059b
                java.util.Objects.toString(r1)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(java.lang.Object r1) {
                r0 = this;
                com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
                int r0 = G6.e.f5059b
                r1.toString()
                return
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            mb.a r2 = p262mb.a.f()
            mb.b r2 = (p262mb.b) r2
            boolean r2 = r2.g(r3)
            if (r2 == 0) goto Lad
            android.app.ActivityManager$RunningAppProcessInfo r2 = new android.app.ActivityManager$RunningAppProcessInfo
            r2.<init>()
            android.app.ActivityManager.getMyMemoryState(r2)
            int r2 = r2.importance
            r3 = 100
            if (r2 == r3) goto L1e
            r3 = 200(0xc8, float:2.8E-43)
            if (r2 != r3) goto Lad
        L1e:
            boolean r2 = A.b.g()
            if (r2 == 0) goto Lad
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto Lad
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            if (r2 == 0) goto Lad
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r3 = r2.isReady()
            if (r3 == 0) goto L85
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r2.f37778g
            I6.s r4 = new I6.s
            E5.b r0 = r2.f37776e
            java.lang.Object r0 = r0.f3194a
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r0 = r0.getAndIncrement()
            java.lang.String r1 = "s"
            r4.<init>(r0, r1, r2)
            r4.f7342f = r3
            java.util.concurrent.ExecutorService r3 = I6.V.f7270e
            Oh.o r0 = Wh.a.f25060a
            Oh.d r0 = new Oh.d
            r0.<init>(r3)
            Mh.o r3 = r4.l(r0)
            G6.i r0 = new G6.i
            E6.a r2 = r2.f37775d
            r0.<init>(r4, r2)
            Mh.f r1 = new Mh.f
            r1.<init>(r3, r0)
            G6.h r3 = new G6.h
            r3.<init>(r4, r2)
            Mh.d r0 = new Mh.d
            r0.<init>(r1, r3)
            G6.j r3 = new G6.j
            r3.<init>(r4, r2)
            Mh.g r2 = new Mh.g
            r2.<init>(r0, r3)
            goto L9e
        L85:
            A6.b r3 = new A6.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "flushPendingChanges error, state = "
            r4.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2)
            Mh.h r2 = p522zh.m.e(r3)
        L9e:
            Oh.f r3 = Wh.a.f25062c
            Mh.m r2 = r2.i(r3)
            G6.e$a r3 = new G6.e$a
            r4 = 0
            r3.<init>(r4)
            r2.b(r3)
        Lad:
            return
    }
}
