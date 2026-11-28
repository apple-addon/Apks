package p038be;

/* JADX INFO: renamed from: be.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3116e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f35987a = 0;

    /* JADX INFO: renamed from: be.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends p227ke.k {
        p038be.C3115d L();

        java.lang.String f();

        boolean n();

        java.lang.String r();
    }

    /* JADX INFO: renamed from: be.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ke.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.gms.cast.CastDevice f35988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p060ce.W f35989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.os.Bundle f35990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f35991d;

        /* JADX INFO: renamed from: be.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.android.gms.cast.CastDevice f35992a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final p060ce.W f35993b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public android.os.Bundle f35994c;

            public a(com.google.android.gms.cast.CastDevice r2, p060ce.W r3) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = "CastDevice parameter cannot be null"
                    p283ne.C5538m.i(r2, r0)
                    r1.f35992a = r2
                    r1.f35993b = r3
                    return
            }
        }

        public /* synthetic */ b(p038be.C3116e.b.a r2) {
                r1 = this;
                r1.<init>()
                com.google.android.gms.cast.CastDevice r0 = r2.f35992a
                r1.f35988a = r0
                ce.W r0 = r2.f35993b
                r1.f35989b = r0
                android.os.Bundle r2 = r2.f35994c
                r1.f35990c = r2
                java.util.UUID r2 = java.util.UUID.randomUUID()
                java.lang.String r2 = r2.toString()
                r1.f35991d = r2
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                if (r6 != r5) goto L3
                goto L62
            L3:
                boolean r0 = r6 instanceof p038be.C3116e.b
                if (r0 != 0) goto L8
                goto L64
            L8:
                be.e$b r6 = (p038be.C3116e.b) r6
                com.google.android.gms.cast.CastDevice r0 = r6.f35988a
                com.google.android.gms.cast.CastDevice r1 = r5.f35988a
                boolean r0 = p283ne.C5537l.a(r1, r0)
                if (r0 == 0) goto L64
                android.os.Bundle r0 = r5.f35990c
                android.os.Bundle r1 = r6.f35990c
                if (r0 == 0) goto L56
                if (r1 != 0) goto L1d
                goto L56
            L1d:
                int r2 = r0.size()
                int r3 = r1.size()
                if (r2 == r3) goto L28
                goto L64
            L28:
                java.util.Set r2 = r0.keySet()
                java.util.Set r3 = r1.keySet()
                boolean r3 = r2.containsAll(r3)
                if (r3 != 0) goto L37
                goto L64
            L37:
                java.util.Iterator r2 = r2.iterator()
            L3b:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L58
                java.lang.Object r3 = r2.next()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r4 = r0.get(r3)
                java.lang.Object r3 = r1.get(r3)
                boolean r3 = p283ne.C5537l.a(r4, r3)
                if (r3 != 0) goto L3b
                goto L64
            L56:
                if (r0 != r1) goto L64
            L58:
                java.lang.String r5 = r5.f35991d
                java.lang.String r6 = r6.f35991d
                boolean r5 = p283ne.C5537l.a(r5, r6)
                if (r5 == 0) goto L64
            L62:
                r5 = 1
                return r5
            L64:
                r5 = 0
                return r5
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r1 = r3.f35991d
                com.google.android.gms.cast.CastDevice r2 = r3.f35988a
                android.os.Bundle r3 = r3.f35990c
                java.lang.Object[] r3 = new java.lang.Object[]{r2, r3, r0, r1}
                int r3 = java.util.Arrays.hashCode(r3)
                return r3
        }
    }

    /* JADX INFO: renamed from: be.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }

        public void onActiveInputStateChanged(int r1) {
                r0 = this;
                return
        }

        public void onApplicationDisconnected(int r1) {
                r0 = this;
                return
        }

        public void onApplicationMetadataChanged(p038be.C3115d r1) {
                r0 = this;
                return
        }

        public void onApplicationStatusChanged() {
                r0 = this;
                return
        }

        public void onDeviceNameChanged() {
                r0 = this;
                return
        }

        public void onStandbyStateChanged(int r1) {
                r0 = this;
                return
        }

        public void onVolumeChanged() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: be.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void onMessageReceived(com.google.android.gms.cast.CastDevice r1, java.lang.String r2, java.lang.String r3);
    }

    static {
            be.j0 r0 = new be.j0
            r0.<init>()
            ke.a$g r0 = p146ge.n.f58791a
            return
    }
}
