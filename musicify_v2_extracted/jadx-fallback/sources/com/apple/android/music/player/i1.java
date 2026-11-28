package com.apple.android.music.player;

import androidx.recyclerview.widget.RecyclerView.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1<VH extends androidx.recyclerview.widget.RecyclerView.D> extends androidx.recyclerview.widget.RecyclerView.f<VH> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f46956h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f46957i = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f46960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3267b f46961g;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.player.i1.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.player.i1.a[] $VALUES = null;
        public static final com.apple.android.music.player.i1.a BG_WORD_HIGHLIGHT_IDS = null;
        public static final com.apple.android.music.player.i1.a PAUSE_REQUESTED = null;
        public static final com.apple.android.music.player.i1.a PLAYBACK_POSITION = null;
        public static final com.apple.android.music.player.i1.a WORD_HIGHLIGHT_IDS = null;

        static {
                com.apple.android.music.player.i1$a r0 = new com.apple.android.music.player.i1$a
                java.lang.String r1 = "PLAYBACK_POSITION"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.player.i1.a.PLAYBACK_POSITION = r0
                com.apple.android.music.player.i1$a r1 = new com.apple.android.music.player.i1$a
                java.lang.String r2 = "PAUSE_REQUESTED"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.player.i1.a.PAUSE_REQUESTED = r1
                com.apple.android.music.player.i1$a r2 = new com.apple.android.music.player.i1$a
                java.lang.String r3 = "WORD_HIGHLIGHT_IDS"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.player.i1.a.WORD_HIGHLIGHT_IDS = r2
                com.apple.android.music.player.i1$a r3 = new com.apple.android.music.player.i1$a
                java.lang.String r4 = "BG_WORD_HIGHLIGHT_IDS"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.player.i1.a.BG_WORD_HIGHLIGHT_IDS = r3
                com.apple.android.music.player.i1$a[] r0 = new com.apple.android.music.player.i1.a[]{r0, r1, r2, r3}
                com.apple.android.music.player.i1.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.player.i1.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.player.i1.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.i1$a> r0 = com.apple.android.music.player.i1.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.i1$a r1 = (com.apple.android.music.player.i1.a) r1
                return r1
        }

        public static com.apple.android.music.player.i1.a[] values() {
                com.apple.android.music.player.i1$a[] r0 = com.apple.android.music.player.i1.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.i1$a[] r0 = (com.apple.android.music.player.i1.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final androidx.databinding.ViewDataBinding f46962u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public java.lang.String f46963v;
        public java.lang.String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public java.lang.String f46964x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final java.util.LinkedHashSet f46965y;

        public b(androidx.databinding.ViewDataBinding r2) {
                r1 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.l.g(r2, r0)
                android.view.View r0 = r2.f30564d
                r1.<init>(r0)
                r1.f46962u = r2
                java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
                r2.<init>()
                r1.f46965y = r2
                return
        }
    }

    static {
            java.lang.Class<com.apple.android.music.player.i1> r0 = com.apple.android.music.player.i1.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r2 = ".PAYLOAD_TOGGLE_TRANSLATION"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.player.i1.f46956h = r1
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = ".PAYLOAD_TOGGLE_PRONUNCIATION"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.player.i1.f46957i = r0
            return
    }

    public i1() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.collection.mediaapi.fragment.b r0 = new com.apple.android.music.collection.mediaapi.fragment.b
            r1 = 3
            r0.<init>(r2, r1)
            r2.f46961g = r0
            return
    }

    public static boolean A(java.util.TreeSet r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r3.last()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Object r1 = r3.first()
            java.lang.String r2 = "first(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r0 = r0 - r1
            int r3 = r3.size()
            r1 = 1
            int r3 = r3 - r1
            if (r0 != r3) goto L28
            return r1
        L28:
            r3 = 0
            return r3
    }

    public static boolean E(java.util.TreeSet r2, java.util.Collection r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.size()
            int r1 = r2.size()
            if (r0 > r1) goto L2b
            java.util.Iterator r3 = r3.iterator()
        L18:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L18
            goto L2b
        L29:
            r2 = 1
            return r2
        L2b:
            r2 = 0
            return r2
    }

    public abstract boolean B();

    public final boolean C() {
            r2 = this;
            com.apple.android.music.player.O r0 = p202ja.C5120i0.c()
            com.apple.android.music.player.O r1 = com.apple.android.music.player.O.LYRICS
            if (r0 == r1) goto Lf
            boolean r2 = r2.f46960f
            if (r2 != 0) goto Ld
            goto Lf
        Ld:
            r2 = 0
            return r2
        Lf:
            r2 = 1
            return r2
    }

    public abstract boolean D();

    public abstract int F(int r1, boolean r2);

    public abstract void G(androidx.recyclerview.widget.RecyclerView.D r1);

    public abstract void H(androidx.recyclerview.widget.RecyclerView.D r1);

    public abstract void I(androidx.recyclerview.widget.RecyclerView.D r1);

    public abstract void J();

    public abstract void K();

    public abstract void L();

    public abstract void M(androidx.recyclerview.widget.RecyclerView.D r1);

    public abstract void N(androidx.recyclerview.widget.RecyclerView.D r1);

    public abstract void O();

    public abstract void P(java.util.List r1, int r2, android.util.Pair... r3);

    public abstract void Q(boolean r1);

    public abstract void R(boolean r1);

    public abstract void S(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1);

    public abstract void w();

    public abstract java.util.TreeSet x();

    public abstract com.apple.android.music.ttml.j y();

    public abstract com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr z();
}
