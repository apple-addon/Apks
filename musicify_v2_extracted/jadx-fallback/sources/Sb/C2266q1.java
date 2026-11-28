package Sb;

/* JADX INFO: renamed from: Sb.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2266q1 {

    /* JADX INFO: renamed from: Sb.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20401a = null;

        static {
                com.apple.android.music.utils.A0[] r0 = com.apple.android.music.utils.A0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.utils.A0 r1 = com.apple.android.music.utils.A0.CAMERA     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.utils.A0 r1 = com.apple.android.music.utils.A0.FILE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.utils.A0 r1 = com.apple.android.music.utils.A0.REMOVE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.utils.A0 r1 = com.apple.android.music.utils.A0.NAME     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.utils.A0 r1 = com.apple.android.music.utils.A0.CANCEL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Sb.C2266q1.a.f20401a = r0
                return
        }
    }

    public static Sb.C2279s1 a(androidx.fragment.app.ComponentCallbacksC2867o r8, java.lang.String r9, java.lang.String r10, p308oi.l r11, I.A0 r12, p308oi.a r13, int r14) {
            r0 = r14 & 2
            if (r0 == 0) goto L5
            r10 = 0
        L5:
            r6 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L10
            Rb.j r12 = new Rb.j
            r10 = 1
            r12.<init>(r10)
        L10:
            r10 = r14 & 16
            if (r10 == 0) goto L1a
            Rb.k r13 = new Rb.k
            r10 = 3
            r13.<init>(r10)
        L1a:
            kotlin.jvm.internal.F r4 = new kotlin.jvm.internal.F
            r4.<init>()
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            androidx.lifecycle.u r10 = r8.getLifecycle()
            Sb.r1 r0 = new Sb.r1
            r1 = r8
            r5 = r9
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.a(r0)
            Sb.s1 r0 = new Sb.s1
            r3 = r13
            r5 = r4
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static final void b(androidx.fragment.app.ComponentCallbacksC2867o r4, kotlin.jvm.internal.F<p152h.c<android.net.Uri>> r5) {
            android.content.Context r4 = r4.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.String r0 = "image_name"
            r1 = 0
            java.io.File r2 = r4.getExternalFilesDir(r1)     // Catch: java.io.IOException -> L41
            java.io.File r3 = new java.io.File     // Catch: java.io.IOException -> L41
            r3.<init>(r2, r0)     // Catch: java.io.IOException -> L41
            boolean r0 = r3.exists()     // Catch: java.io.IOException -> L41
            if (r0 != 0) goto L1e
            r3.createNewFile()     // Catch: java.io.IOException -> L41
        L1e:
            android.content.Context r0 = r4.getApplicationContext()     // Catch: java.io.IOException -> L41
            java.lang.String r0 = r0.getPackageName()     // Catch: java.io.IOException -> L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L41
            r2.<init>()     // Catch: java.io.IOException -> L41
            r2.append(r0)     // Catch: java.io.IOException -> L41
            java.lang.String r0 = ".provider"
            r2.append(r0)     // Catch: java.io.IOException -> L41
            java.lang.String r0 = r2.toString()     // Catch: java.io.IOException -> L41
            android.net.Uri r4 = androidx.core.content.FileProvider.d(r4, r3, r0)     // Catch: java.io.IOException -> L41
            java.lang.String r0 = "getUriForFile(...)"
            kotlin.jvm.internal.l.f(r4, r0)     // Catch: java.io.IOException -> L41
            goto L42
        L41:
            r4 = r1
        L42:
            if (r4 == 0) goto L4d
            T r5 = r5.f62969a
            h.c r5 = (p152h.c) r5
            if (r5 == 0) goto L4d
            r5.a(r4, r1)
        L4d:
            return
    }
}
