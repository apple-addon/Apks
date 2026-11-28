package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A3.d f184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p509z3.C7043f f186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.media.AudioFocusRequest f188f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p509z3.C7043f f190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f192d;
    }

    public h(int r2, A3.d r3, android.os.Handler r4, p509z3.C7043f r5, boolean r6, boolean r7) {
            r1 = this;
            r1.<init>()
            r1.f183a = r2
            r1.f185c = r4
            r1.f186d = r5
            r1.f187e = r6
            r1.f184b = r3
            android.media.AudioFocusRequest$Builder r0 = new android.media.AudioFocusRequest$Builder
            r0.<init>(r2)
            android.media.AudioAttributes r2 = r5.c()
            android.media.AudioFocusRequest$Builder r2 = r0.setAudioAttributes(r2)
            android.media.AudioFocusRequest$Builder r2 = r2.setWillPauseWhenDucked(r6)
            android.media.AudioFocusRequest$Builder r2 = r2.setOnAudioFocusChangeListener(r3, r4)
            android.media.AudioFocusRequest$Builder r2 = r2.setAcceptsDelayedFocusGain(r7)
            android.media.AudioFocusRequest r2 = r2.build()
            r1.f188f = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L34
        L3:
            boolean r0 = r3 instanceof A3.h
            if (r0 != 0) goto L8
            goto L36
        L8:
            A3.h r3 = (A3.h) r3
            int r0 = r3.f183a
            int r1 = r2.f183a
            if (r1 != r0) goto L36
            boolean r0 = r2.f187e
            boolean r1 = r3.f187e
            if (r0 != r1) goto L36
            A3.d r0 = r2.f184b
            A3.d r1 = r3.f184b
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L36
            android.os.Handler r0 = r2.f185c
            android.os.Handler r1 = r3.f185c
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L36
            z3.f r2 = r2.f186d
            z3.f r3 = r3.f186d
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L36
        L34:
            r2 = 1
            return r2
        L36:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f183a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r1 = r4.f187e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            A3.d r2 = r4.f184b
            android.os.Handler r3 = r4.f185c
            z3.f r4 = r4.f186d
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r2, r3, r4, r1}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }
}
