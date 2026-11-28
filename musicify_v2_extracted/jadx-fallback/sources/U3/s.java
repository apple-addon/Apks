package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class s implements U3.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U3.q f22042a;

    public s(U3.q r1) {
            r0 = this;
            r0.<init>()
            r0.f22042a = r1
            return
    }

    @Override // U3.q
    public final boolean a(int r1, long r2) {
            r0 = this;
            U3.q r0 = r0.f22042a
            boolean r0 = r0.a(r1, r2)
            return r0
    }

    @Override // U3.q
    public final void b(long r1, long r3, long r5, java.util.List<? extends S3.d> r7, S3.e[] r8) {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.b(r1, r3, r5, r7, r8)
            return
    }

    @Override // U3.q
    public final boolean c(int r1, long r2) {
            r0 = this;
            U3.q r0 = r0.f22042a
            boolean r0 = r0.c(r1, r2)
            return r0
    }

    @Override // U3.q
    public final boolean d(long r1, S3.b r3, java.util.List<? extends S3.d> r4) {
            r0 = this;
            U3.q r0 = r0.f22042a
            boolean r0 = r0.d(r1, r3, r4)
            return r0
    }

    @Override // U3.q
    public final void disable() {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.disable()
            return
    }

    @Override // U3.q
    public final void e(boolean r1) {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.e(r1)
            return
    }

    @Override // U3.q
    public final void enable() {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.enable()
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof U3.s
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            U3.s r2 = (U3.s) r2
            U3.q r1 = r1.f22042a
            U3.q r2 = r2.f22042a
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // U3.q
    public final int evaluateQueueSize(long r1, java.util.List<? extends S3.d> r3) {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.evaluateQueueSize(r1, r3)
            return r0
    }

    @Override // U3.q
    public final void f() {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.f()
            return
    }

    @Override // U3.u
    public p509z3.r getFormat(int r1) {
            r0 = this;
            U3.q r0 = r0.f22042a
            z3.r r0 = r0.getFormat(r1)
            return r0
    }

    @Override // U3.u
    public final int getIndexInTrackGroup(int r1) {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.getIndexInTrackGroup(r1)
            return r0
    }

    @Override // U3.q
    public p509z3.r getSelectedFormat() {
            r0 = this;
            U3.q r0 = r0.f22042a
            z3.r r0 = r0.getSelectedFormat()
            return r0
    }

    @Override // U3.q
    public final int getSelectedIndex() {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.getSelectedIndex()
            return r0
    }

    @Override // U3.q
    public final int getSelectedIndexInTrackGroup() {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.getSelectedIndexInTrackGroup()
            return r0
    }

    @Override // U3.q
    public final java.lang.Object getSelectionData() {
            r0 = this;
            U3.q r0 = r0.f22042a
            java.lang.Object r0 = r0.getSelectionData()
            return r0
    }

    @Override // U3.q
    public final int getSelectionReason() {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.getSelectionReason()
            return r0
    }

    @Override // U3.u
    public p509z3.N getTrackGroup() {
            r0 = this;
            U3.q r0 = r0.f22042a
            z3.N r0 = r0.getTrackGroup()
            return r0
    }

    public int hashCode() {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // U3.u
    public final int indexOf(int r1) {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.indexOf(r1)
            return r0
    }

    @Override // U3.u
    public final int length() {
            r0 = this;
            U3.q r0 = r0.f22042a
            int r0 = r0.length()
            return r0
    }

    @Override // U3.q
    public final void onDiscontinuity() {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.onDiscontinuity()
            return
    }

    @Override // U3.q
    public final void onPlaybackSpeed(float r1) {
            r0 = this;
            U3.q r0 = r0.f22042a
            r0.onPlaybackSpeed(r1)
            return
    }
}
