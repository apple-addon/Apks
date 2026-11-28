package p468x2;

/* JADX INFO: renamed from: x2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6776u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p468x2.C6776u.c f82882a;

    /* JADX INFO: renamed from: x2.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p468x2.C6776u.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ScrollFeedbackProvider f82883a;

        public a(androidx.core.widget.NestedScrollView r1) {
                r0 = this;
                r0.<init>()
                android.view.ScrollFeedbackProvider r1 = android.view.ScrollFeedbackProvider.createProvider(r1)
                r0.f82883a = r1
                return
        }

        @Override // p468x2.C6776u.c
        public final void a(int r1, int r2, int r3, boolean r4) {
                r0 = this;
                android.view.ScrollFeedbackProvider r0 = r0.f82883a
                r0.onScrollLimit(r1, r2, r3, r4)
                return
        }

        @Override // p468x2.C6776u.c
        public final void b(int r1, int r2, int r3, int r4) {
                r0 = this;
                android.view.ScrollFeedbackProvider r0 = r0.f82883a
                r0.onScrollProgress(r1, r2, r3, r4)
                return
        }
    }

    /* JADX INFO: renamed from: x2.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements p468x2.C6776u.c {
        @Override // p468x2.C6776u.c
        public final void a(int r1, int r2, int r3, boolean r4) {
                r0 = this;
                return
        }

        @Override // p468x2.C6776u.c
        public final void b(int r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: x2.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(int r1, int r2, int r3, boolean r4);

        void b(int r1, int r2, int r3, int r4);
    }

    public C6776u(androidx.core.widget.NestedScrollView r3) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto L11
            x2.u$a r0 = new x2.u$a
            r0.<init>(r3)
            r2.f82882a = r0
            return
        L11:
            x2.u$b r3 = new x2.u$b
            r3.<init>()
            r2.f82882a = r3
            return
    }
}
