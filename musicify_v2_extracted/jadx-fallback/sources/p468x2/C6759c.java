package p468x2;

/* JADX INFO: renamed from: x2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6759c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p468x2.C6759c.e f82842a;

    /* JADX INFO: renamed from: x2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p468x2.C6759c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ContentInfo.Builder f82843a;

        public a(android.content.ClipData r1, int r2) {
                r0 = this;
                r0.<init>()
                android.view.ContentInfo$Builder r1 = Q0.b.b(r1, r2)
                r0.f82843a = r1
                return
        }

        @Override // p468x2.C6759c.b
        public final void a(android.os.Bundle r1) {
                r0 = this;
                android.view.ContentInfo$Builder r0 = r0.f82843a
                J4.C1447p2.c(r0, r1)
                return
        }

        @Override // p468x2.C6759c.b
        public final void b(android.net.Uri r1) {
                r0 = this;
                android.view.ContentInfo$Builder r0 = r0.f82843a
                J4.C1413i3.b(r0, r1)
                return
        }

        @Override // p468x2.C6759c.b
        public final p468x2.C6759c build() {
                r2 = this;
                x2.c r0 = new x2.c
                x2.c$d r1 = new x2.c$d
                android.view.ContentInfo$Builder r2 = r2.f82843a
                android.view.ContentInfo r2 = J4.C1403g3.a(r2)
                r1.<init>(r2)
                r0.<init>(r1)
                return r0
        }

        @Override // p468x2.C6759c.b
        public final void c(int r1) {
                r0 = this;
                android.view.ContentInfo$Builder r0 = r0.f82843a
                K3.I.c(r0, r1)
                return
        }
    }

    /* JADX INFO: renamed from: x2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(android.os.Bundle r1);

        void b(android.net.Uri r1);

        p468x2.C6759c build();

        void c(int r1);
    }

    /* JADX INFO: renamed from: x2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0883c implements p468x2.C6759c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.content.ClipData f82844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f82845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f82846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.net.Uri f82847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.os.Bundle f82848e;

        @Override // p468x2.C6759c.b
        public final void a(android.os.Bundle r1) {
                r0 = this;
                r0.f82848e = r1
                return
        }

        @Override // p468x2.C6759c.b
        public final void b(android.net.Uri r1) {
                r0 = this;
                r0.f82847d = r1
                return
        }

        @Override // p468x2.C6759c.b
        public final p468x2.C6759c build() {
                r2 = this;
                x2.c r0 = new x2.c
                x2.c$f r1 = new x2.c$f
                r1.<init>(r2)
                r0.<init>(r1)
                return r0
        }

        @Override // p468x2.C6759c.b
        public final void c(int r1) {
                r0 = this;
                r0.f82846c = r1
                return
        }
    }

    /* JADX INFO: renamed from: x2.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p468x2.C6759c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ContentInfo f82849a;

        public d(android.view.ContentInfo r1) {
                r0 = this;
                r0.<init>()
                r1.getClass()
                android.view.ContentInfo r1 = J3.O.a(r1)
                r0.f82849a = r1
                return
        }

        @Override // p468x2.C6759c.e
        public final int D() {
                r0 = this;
                android.view.ContentInfo r0 = r0.f82849a
                int r0 = J3.N.a(r0)
                return r0
        }

        @Override // p468x2.C6759c.e
        public final android.content.ClipData a() {
                r0 = this;
                android.view.ContentInfo r0 = r0.f82849a
                android.content.ClipData r0 = K3.U.a(r0)
                return r0
        }

        @Override // p468x2.C6759c.e
        public final android.view.ContentInfo b() {
                r0 = this;
                android.view.ContentInfo r0 = r0.f82849a
                return r0
        }

        @Override // p468x2.C6759c.e
        public final int h() {
                r0 = this;
                android.view.ContentInfo r0 = r0.f82849a
                int r0 = J3.P.a(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ContentInfoCompat{"
                r0.<init>(r1)
                android.view.ContentInfo r2 = r2.f82849a
                r0.append(r2)
                java.lang.String r2 = "}"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: x2.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        int D();

        android.content.ClipData a();

        android.view.ContentInfo b();

        int h();
    }

    /* JADX INFO: renamed from: x2.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p468x2.C6759c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ClipData f82850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f82851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.net.Uri f82853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Bundle f82854e;

        public f(p468x2.C6759c.C0883c r3) {
                r2 = this;
                r2.<init>()
                android.content.ClipData r0 = r3.f82844a
                r0.getClass()
                r2.f82850a = r0
                int r0 = r3.f82845b
                if (r0 < 0) goto L58
                r1 = 5
                if (r0 > r1) goto L4e
                r2.f82851b = r0
                int r0 = r3.f82846c
                r1 = r0 & 1
                if (r1 != r0) goto L24
                r2.f82852c = r0
                android.net.Uri r0 = r3.f82847d
                r2.f82853d = r0
                android.os.Bundle r3 = r3.f82848e
                r2.f82854e = r3
                return
            L24:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r1 = "Requested flags 0x"
                r3.<init>(r1)
                java.lang.String r0 = java.lang.Integer.toHexString(r0)
                r3.append(r0)
                java.lang.String r0 = ", but only 0x"
                r3.append(r0)
                r0 = 1
                java.lang.String r0 = java.lang.Integer.toHexString(r0)
                r3.append(r0)
                java.lang.String r0 = " are allowed"
                r3.append(r0)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L4e:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.util.Locale r3 = java.util.Locale.US
                java.lang.String r3 = "source is out of range of [0, 5] (too high)"
                r2.<init>(r3)
                throw r2
            L58:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.util.Locale r3 = java.util.Locale.US
                java.lang.String r3 = "source is out of range of [0, 5] (too low)"
                r2.<init>(r3)
                throw r2
        }

        @Override // p468x2.C6759c.e
        public final int D() {
                r0 = this;
                int r0 = r0.f82852c
                return r0
        }

        @Override // p468x2.C6759c.e
        public final android.content.ClipData a() {
                r0 = this;
                android.content.ClipData r0 = r0.f82850a
                return r0
        }

        @Override // p468x2.C6759c.e
        public final android.view.ContentInfo b() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p468x2.C6759c.e
        public final int h() {
                r0 = this;
                int r0 = r0.f82851b
                return r0
        }

        public final java.lang.String toString() {
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ContentInfoCompat{clip="
                r0.<init>(r1)
                android.content.ClipData r1 = r5.f82850a
                android.content.ClipDescription r1 = r1.getDescription()
                r0.append(r1)
                java.lang.String r1 = ", source="
                r0.append(r1)
                int r1 = r5.f82851b
                if (r1 == 0) goto L3c
                r2 = 1
                if (r1 == r2) goto L39
                r2 = 2
                if (r1 == r2) goto L36
                r2 = 3
                if (r1 == r2) goto L33
                r2 = 4
                if (r1 == r2) goto L30
                r2 = 5
                if (r1 == r2) goto L2d
                java.lang.String r1 = java.lang.String.valueOf(r1)
                goto L3e
            L2d:
                java.lang.String r1 = "SOURCE_PROCESS_TEXT"
                goto L3e
            L30:
                java.lang.String r1 = "SOURCE_AUTOFILL"
                goto L3e
            L33:
                java.lang.String r1 = "SOURCE_DRAG_AND_DROP"
                goto L3e
            L36:
                java.lang.String r1 = "SOURCE_INPUT_METHOD"
                goto L3e
            L39:
                java.lang.String r1 = "SOURCE_CLIPBOARD"
                goto L3e
            L3c:
                java.lang.String r1 = "SOURCE_APP"
            L3e:
                r0.append(r1)
                java.lang.String r1 = ", flags="
                r0.append(r1)
                int r1 = r5.f82852c
                r2 = r1 & 1
                if (r2 == 0) goto L4f
                java.lang.String r1 = "FLAG_CONVERT_TO_PLAIN_TEXT"
                goto L53
            L4f:
                java.lang.String r1 = java.lang.String.valueOf(r1)
            L53:
                r0.append(r1)
                java.lang.String r1 = ""
                android.net.Uri r2 = r5.f82853d
                if (r2 != 0) goto L5e
                r2 = r1
                goto L79
            L5e:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = ", hasLinkUri("
                r3.<init>(r4)
                java.lang.String r2 = r2.toString()
                int r2 = r2.length()
                r3.append(r2)
                java.lang.String r2 = ")"
                r3.append(r2)
                java.lang.String r2 = r3.toString()
            L79:
                r0.append(r2)
                android.os.Bundle r5 = r5.f82854e
                if (r5 != 0) goto L81
                goto L83
            L81:
                java.lang.String r1 = ", hasExtras"
            L83:
                java.lang.String r5 = "}"
                java.lang.String r5 = J3.B.a(r0, r1, r5)
                return r5
        }
    }

    public C6759c(p468x2.C6759c.e r1) {
            r0 = this;
            r0.<init>()
            r0.f82842a = r1
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            x2.c$e r0 = r0.f82842a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
