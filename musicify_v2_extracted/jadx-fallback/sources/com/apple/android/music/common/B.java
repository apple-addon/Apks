package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f40329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Hh.i f40330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Hh.i f40331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f40332d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.B f40333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p452w6.c, kotlin.Unit> f40334b;

        public a(com.apple.android.music.common.B r1, p308oi.l<? super p452w6.c, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f40333a = r1
                r0.f40334b = r2
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r3) {
                r2 = this;
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                com.apple.android.music.common.B r0 = r2.f40333a
                java.lang.String r1 = r0.f40332d
                if (r3 == 0) goto L33
                com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
                oi.l<w6.c, kotlin.Unit> r2 = r2.f40334b
                if (r3 != 0) goto L19
                r3 = 0
                r2.invoke(r3)
                return
            L19:
                com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
                Oh.f r1 = Wh.a.f25062c
                Xh.c r3 = r3.f37786p
                Kh.p r3 = r3.i(r1)
                com.apple.android.music.common.C r1 = new com.apple.android.music.common.C
                r1.<init>(r0, r2)
                Df.d r2 = new Df.d
                r2.<init>(r0)
                Hh.i r2 = r3.j(r1, r2)
                r0.f40329a = r2
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.B f40335a;

        public b(com.apple.android.music.common.B r1) {
                r0 = this;
                r0.<init>()
                r0.f40335a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.apple.android.music.common.B r0 = r0.f40335a
                java.lang.String r0 = r0.f40332d
                return
        }
    }

    public B() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.common.B> r0 = com.apple.android.music.common.B.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f40332d = r0
            return
    }

    public final void a() {
            r1 = this;
            Hh.i r0 = r1.f40330b
            if (r0 == 0) goto L7
            Eh.b.a(r0)
        L7:
            Hh.i r0 = r1.f40331c
            if (r0 == 0) goto Le
            Eh.b.a(r0)
        Le:
            Hh.i r1 = r1.f40329a
            if (r1 == 0) goto L15
            Eh.b.a(r1)
        L15:
            return
    }

    public final void b(p308oi.l<? super p452w6.c, kotlin.Unit> r3) {
            r2 = this;
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            zh.l r1 = p502yh.a.a()
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.common.B$a r1 = new com.apple.android.music.common.B$a
            r1.<init>(r2, r3)
            com.apple.android.music.common.B$b r3 = new com.apple.android.music.common.B$b
            r3.<init>(r2)
            Hh.i r3 = r0.j(r1, r3)
            r2.f40331c = r3
            return
    }
}
