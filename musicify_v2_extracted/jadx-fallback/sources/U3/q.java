package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface q extends U3.u {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.N f22040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22041b;

        public a(p509z3.N r3, int[] r4) {
                r2 = this;
                r2.<init>()
                int r0 = r4.length
                if (r0 != 0) goto L10
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>()
                java.lang.String r1 = "Empty tracks are not allowed"
                C3.C1005x.e(r1, r0)
            L10:
                r2.f22040a = r3
                r2.f22041b = r4
                return
        }
    }

    boolean a(int r1, long r2);

    void b(long r1, long r3, long r5, java.util.List<? extends S3.d> r7, S3.e[] r8);

    boolean c(int r1, long r2);

    default boolean d(long r1, S3.b r3, java.util.List<? extends S3.d> r4) {
            r0 = this;
            r0 = 0
            return r0
    }

    void disable();

    default void e(boolean r1) {
            r0 = this;
            return
    }

    void enable();

    int evaluateQueueSize(long r1, java.util.List<? extends S3.d> r3);

    default void f() {
            r0 = this;
            return
    }

    p509z3.r getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    java.lang.Object getSelectionData();

    int getSelectionReason();

    default void onDiscontinuity() {
            r0 = this;
            return
    }

    void onPlaybackSpeed(float r1);
}
