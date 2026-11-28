package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V extends com.apple.android.music.ui.modal.C4086a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.ui.modal.V.b> f50797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.V.a f50798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f50799f;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.ui.modal.V.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.ui.modal.V.a[] $VALUES = null;
        public static final com.apple.android.music.ui.modal.V.a HORIZONTAL = null;
        public static final com.apple.android.music.ui.modal.V.a VERTICAL = null;

        static {
                com.apple.android.music.ui.modal.V$a r0 = new com.apple.android.music.ui.modal.V$a
                java.lang.String r1 = "HORIZONTAL"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.ui.modal.V.a.HORIZONTAL = r0
                com.apple.android.music.ui.modal.V$a r1 = new com.apple.android.music.ui.modal.V$a
                java.lang.String r2 = "VERTICAL"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.ui.modal.V.a.VERTICAL = r1
                com.apple.android.music.ui.modal.V$a[] r0 = new com.apple.android.music.ui.modal.V.a[]{r0, r1}
                com.apple.android.music.ui.modal.V.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.ui.modal.V.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.ui.modal.V.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.ui.modal.V$a> r0 = com.apple.android.music.ui.modal.V.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.ui.modal.V$a r1 = (com.apple.android.music.ui.modal.V.a) r1
                return r1
        }

        public static com.apple.android.music.ui.modal.V.a[] values() {
                com.apple.android.music.ui.modal.V$a[] r0 = com.apple.android.music.ui.modal.V.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.ui.modal.V$a[] r0 = (com.apple.android.music.ui.modal.V.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f50800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.a<kotlin.Unit> f50802c;

        public /* synthetic */ b(java.lang.String r1, p308oi.a r2, int r3) {
                r0 = this;
                r3 = r3 & 4
                if (r3 == 0) goto La
                Vb.O r2 = new Vb.O
                r3 = 4
                r2.<init>(r3)
            La:
                r3 = 0
                r0.<init>(r1, r3, r2)
                return
        }

        public b(java.lang.String r2, boolean r3, p308oi.a<kotlin.Unit> r4) {
                r1 = this;
                java.lang.String r0 = "onClick"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f50800a = r2
                r1.f50801b = r3
                r1.f50802c = r4
                return
        }
    }

    public V() {
            r6 = this;
            r3 = 0
            r4 = 0
            r1 = 0
            r2 = 0
            r5 = 63
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public V(java.lang.String r3, java.lang.String r4, java.util.List r5, com.apple.android.music.ui.modal.V.a r6, int r7) {
            r2 = this;
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r7 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r7 & 4
            if (r0 == 0) goto L11
            bi.x r5 = p042bi.x.f36258a
        L11:
            r0 = r7 & 8
            if (r0 == 0) goto L17
            com.apple.android.music.ui.modal.V$a r6 = com.apple.android.music.ui.modal.V.a.HORIZONTAL
        L17:
            r7 = r7 & 16
            if (r7 == 0) goto L1d
            r7 = 0
            goto L1e
        L1d:
            r7 = 1
        L1e:
            Sb.B1 r0 = new Sb.B1
            r1 = 3
            r0.<init>(r1)
            java.lang.String r1 = "layout"
            kotlin.jvm.internal.l.g(r6, r1)
            r2.<init>(r3, r4, r0)
            r2.f50797d = r5
            r2.f50798e = r6
            r2.f50799f = r7
            return
    }
}
