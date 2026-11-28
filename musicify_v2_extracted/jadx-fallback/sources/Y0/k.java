package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Y0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0.k f26590a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.graphics.Picture {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y0.e f26591a;

        public a(Y0.e r1) {
                r0 = this;
                r0.<init>()
                r0.f26591a = r1
                return
        }

        @Override // android.graphics.Picture
        public final android.graphics.Canvas beginRecording(int r1, int r2) {
                r0 = this;
                android.graphics.Canvas r0 = new android.graphics.Canvas
                r0.<init>()
                return r0
        }

        @Override // android.graphics.Picture
        public final void draw(android.graphics.Canvas r2) {
                r1 = this;
                V0.b r2 = V0.C2537c.a(r2)
                r0 = 0
                Y0.e r1 = r1.f26591a
                r1.c(r2, r0)
                return
        }

        @Override // android.graphics.Picture
        public final void endRecording() {
                r0 = this;
                return
        }

        @Override // android.graphics.Picture
        public final int getHeight() {
                r4 = this;
                Y0.e r4 = r4.f26591a
                long r0 = r4.f26561u
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                int r4 = (int) r0
                return r4
        }

        @Override // android.graphics.Picture
        public final int getWidth() {
                r2 = this;
                Y0.e r2 = r2.f26591a
                long r0 = r2.f26561u
                r2 = 32
                long r0 = r0 >> r2
                int r2 = (int) r0
                return r2
        }

        @Override // android.graphics.Picture
        public final boolean requiresHardwareAcceleration() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    static {
            Y0.k r0 = new Y0.k
            r0.<init>()
            Y0.k.f26590a = r0
            return
    }

    @Override // Y0.i
    public final java.lang.Object a(Y0.e r1, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r2) {
            r0 = this;
            Y0.k$a r0 = new Y0.k$a
            r0.<init>(r1)
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0)
            return r0
    }
}
