package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.common.coil.b f41364a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41365a = null;

        static {
                com.apple.android.music.common.coil.a[] r0 = com.apple.android.music.common.coil.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.coil.a r1 = com.apple.android.music.common.coil.a.JPG     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.coil.a r1 = com.apple.android.music.common.coil.a.PNG     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.coil.b.a.f41365a = r0
                return
        }
    }

    static {
            com.apple.android.music.common.coil.b r0 = new com.apple.android.music.common.coil.b
            r0.<init>()
            com.apple.android.music.common.coil.b.f41364a = r0
            return
    }

    public final java.lang.Object a(android.content.Context r13, java.lang.String r14, int r15, int r16, com.apple.android.music.common.coil.a r17, java.lang.String r18, p150gi.c r19) {
            r12 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.apple.android.music.common.coil.c
            if (r1 == 0) goto L15
            r1 = r0
            com.apple.android.music.common.coil.c r1 = (com.apple.android.music.common.coil.c) r1
            int r2 = r1.f41372g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f41372g = r2
            goto L1a
        L15:
            com.apple.android.music.common.coil.c r1 = new com.apple.android.music.common.coil.c
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.f41370e
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f41372g
            r4 = 1
            if (r3 == 0) goto L3d
            if (r3 != r4) goto L35
            java.lang.String r12 = r1.f41369d
            com.apple.android.music.common.coil.a r13 = r1.f41368c
            android.content.Context r14 = r1.f41367b
            com.apple.android.music.common.coil.b r1 = r1.f41366a
            p020ai.r.b(r0)
            r10 = r13
            r13 = r14
            r14 = r12
            r12 = r1
            goto L67
        L35:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3d:
            p020ai.r.b(r0)
            java.lang.System.currentTimeMillis()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.common.coil.d r5 = new com.apple.android.music.common.coil.d
            r11 = 0
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r10 = r17
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1.f41366a = r12
            r1.f41367b = r13
            r1.f41368c = r10
            r14 = r18
            r1.f41369d = r14
            r1.f41372g = r4
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r1)
            if (r0 != r2) goto L67
            return r2
        L67:
            i6.h r0 = (p178i6.h) r0
            java.lang.System.currentTimeMillis()
            boolean r1 = r0 instanceof p178i6.o
            r2 = 0
            if (r1 == 0) goto Lef
            i6.o r0 = (p178i6.o) r0
            android.graphics.drawable.Drawable r0 = r0.f59657a
            r1 = 7
            r3 = 0
            android.graphics.Bitmap r0 = p292o2.b.b(r0, r3, r3, r1)
            r12.getClass()
            java.io.File r12 = r13.getExternalFilesDir(r2)
            if (r12 != 0) goto L85
            return r2
        L85:
            java.io.File r13 = new java.io.File
            java.lang.String r12 = r12.getAbsolutePath()
            java.lang.String r1 = "/"
            java.lang.String r12 = J3.C1334e.a(r12, r1, r14)
            r13.<init>(r12)
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lce java.lang.Exception -> Ld1
            r12.<init>(r13)     // Catch: java.lang.Throwable -> Lce java.lang.Exception -> Ld1
            int[] r14 = com.apple.android.music.common.coil.b.a.f41365a     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            int r1 = r10.ordinal()     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            r14 = r14[r1]     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            if (r14 == r4) goto Lb6
            r1 = 2
            if (r14 != r1) goto Lb0
            android.graphics.Bitmap$CompressFormat r14 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            goto Lb8
        La9:
            r0 = move-exception
            r13 = r0
            r2 = r12
            goto Le3
        Lad:
            r0 = move-exception
            r13 = r0
            goto Ld4
        Lb0:
            ai.n r13 = new ai.n     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            r13.<init>()     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            throw r13     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
        Lb6:
            android.graphics.Bitmap$CompressFormat r14 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
        Lb8:
            r1 = 100
            r0.compress(r14, r1, r12)     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            r12.flush()     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            r12.close()     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lad
            r12.close()     // Catch: java.io.IOException -> Lc7
            return r13
        Lc7:
            r0 = move-exception
            r12 = r0
            r12.getMessage()
            r2 = r13
            goto Le2
        Lce:
            r0 = move-exception
            r13 = r0
            goto Le3
        Ld1:
            r0 = move-exception
            r13 = r0
            r12 = r2
        Ld4:
            r13.getMessage()     // Catch: java.lang.Throwable -> La9
            if (r12 == 0) goto Le2
            r12.close()     // Catch: java.io.IOException -> Ldd
            goto Le2
        Ldd:
            r0 = move-exception
            r12 = r0
            r12.getMessage()
        Le2:
            return r2
        Le3:
            if (r2 == 0) goto Lee
            r2.close()     // Catch: java.io.IOException -> Le9
            goto Lee
        Le9:
            r0 = move-exception
            r12 = r0
            r12.getMessage()
        Lee:
            throw r13
        Lef:
            boolean r12 = r0 instanceof p178i6.e
            if (r12 == 0) goto L107
            i6.e r0 = (p178i6.e) r0
            java.lang.Throwable r12 = r0.f59582c
            java.lang.Throwable r12 = r12.getCause()
            java.lang.Throwable r13 = r0.f59582c
            r13.getMessage()
            java.util.Objects.toString(r12)
            r13.printStackTrace()
            return r2
        L107:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
    }
}
