package p420ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements p420ub.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p457wb.f[] f76512b;

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0836a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76513a = null;

        static {
                wb.f[] r0 = p457wb.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                wb.f r1 = p457wb.f.f82253V1     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                wb.f r1 = p457wb.f.V1_5_Allways     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                wb.f r1 = p457wb.f.V1_5_Automatic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                wb.f r1 = p457wb.f.f82254V3     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                p420ub.a.C0836a.f76513a = r0
                return
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.lang.Class<ub.a> r0 = p420ub.a.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f76511a = r0
            wb.f r0 = p457wb.f.V1_5_Allways
            wb.f[] r0 = new p457wb.f[]{r0}
            r1.f76512b = r0
            return
    }

    @Override // p420ub.f
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            wb.f[] r10 = r8.f76512b
            int r0 = r10.length
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
            r5 = r4
            r2 = r3
        L9:
            if (r4 >= r0) goto L70
            r1 = r10[r4]
            int[] r2 = p420ub.a.C0836a.f76513a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r5 = 1
            if (r1 == r5) goto L5f
            r2 = 2
            if (r1 == r2) goto L4e
            r2 = 3
            if (r1 == r2) goto L3c
            r2 = 4
            if (r1 != r2) goto L36
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1.getClass()
            long r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r1)
            java.lang.String r1 = "X-Apple-I-MD-M"
            java.lang.String r2 = "X-Apple-I-MD"
        L31:
            r7 = r2
            r2 = r1
            r1 = r3
            r3 = r7
            goto L6d
        L36:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L3c:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r8.getClass()
            long r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
            ai.o r8 = new ai.o
            r8.<init>()
            throw r8
        L4e:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r1.getClass()
            long r1 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r1)
            java.lang.String r1 = "X-Apple-AMD-M"
            java.lang.String r2 = "X-Apple-AMD"
            goto L31
        L5f:
            long r1 = J3.F.b()
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r1)
            java.lang.String r1 = "X-Apple-MD-M"
            java.lang.String r2 = "X-Apple-MD"
            goto L31
        L6d:
            int r4 = r4 + 1
            goto L9
        L70:
            if (r5 == 0) goto Ld8
            if (r1 == 0) goto Ld8
            if (r2 == 0) goto Ld8
            if (r3 == 0) goto Ld8
            lb.b r10 = D1.v.e()     // Catch: R8.b -> Lbb
            lb.b$b r10 = r10.h()     // Catch: R8.b -> Lbb
            com.apple.android.music.foothill.impl.a r10 = r10.f64312c     // Catch: R8.b -> Lbb
            long r4 = r1.longValue()     // Catch: R8.b -> Lbb
            S8.a r10 = r10.a(r4)     // Catch: R8.b -> Lbb
            byte[] r0 = r10.f19182a     // Catch: R8.b -> Lbb
            int r4 = r0.length     // Catch: R8.b -> Lbb
            if (r4 != 0) goto L90
            goto La2
        L90:
            com.apple.android.music.storeapi.modelprivate.Headers r4 = r9.getHeaders()     // Catch: R8.b -> Lbb
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.b(r0)     // Catch: R8.b -> Lbb
            java.lang.String r5 = new java.lang.String     // Catch: R8.b -> Lbb
            java.nio.charset.Charset r6 = Gj.C1150b.f5517b     // Catch: R8.b -> Lbb
            r5.<init>(r0, r6)     // Catch: R8.b -> Lbb
            r4.set(r2, r5)     // Catch: R8.b -> Lbb
        La2:
            byte[] r10 = r10.f19183b     // Catch: R8.b -> Lbb
            int r0 = r10.length     // Catch: R8.b -> Lbb
            if (r0 != 0) goto La8
            goto Ld8
        La8:
            com.apple.android.music.storeapi.modelprivate.Headers r9 = r9.getHeaders()     // Catch: R8.b -> Lbb
            byte[] r10 = com.apple.android.music.storeapi.bplist.e.b(r10)     // Catch: R8.b -> Lbb
            java.lang.String r0 = new java.lang.String     // Catch: R8.b -> Lbb
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b     // Catch: R8.b -> Lbb
            r0.<init>(r10, r2)     // Catch: R8.b -> Lbb
            r9.set(r3, r0)     // Catch: R8.b -> Lbb
            goto Ld8
        Lbb:
            r9 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "anisetteRequest("
            r10.<init>(r0)
            r10.append(r1)
            java.lang.String r0 = ") failed with "
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r8 = r8.f76511a
            int r8 = android.util.Log.e(r8, r10, r9)
            Nj.K.c(r8)
        Ld8:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    @Override // p420ub.f
    public final void b(com.apple.android.music.storeapi.modelprivate.Request r2) {
            r1 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r0 = "X-Apple-MD-M"
            r1.remove(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r0 = "X-Apple-MD"
            r1.remove(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r0 = "X-Apple-AMD-M"
            r1.remove(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r0 = "X-Apple-AMD"
            r1.remove(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r0 = "X-Apple-I-MD-M"
            r1.remove(r0)
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r2.getHeaders()
            java.lang.String r2 = "X-Apple-I-MD"
            r1.remove(r2)
            return
    }
}
