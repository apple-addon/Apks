package Z3;

/* JADX INFO: renamed from: Z3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2800h implements Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f28080a;

    public C2800h() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f28080a = r0
            return
    }

    public /* synthetic */ C2800h(com.google.android.gms.internal.cast.C4377d0 r1) {
            r0 = this;
            r0.<init>()
            r0.f28080a = r1
            return
    }

    public void a(Z3.C2799g r5) {
            r4 = this;
            long[] r0 = r5.f28078e
            int r1 = r0.length
            if (r1 <= 0) goto L21
            java.lang.Object r4 = r4.f28080a
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            r1 = 0
            r2 = r0[r1]
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            boolean r0 = r4.containsKey(r0)
            if (r0 != 0) goto L21
            long[] r0 = r5.f28078e
            r0 = r0[r1]
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.put(r0, r5)
        L21:
            return
    }

    public Z3.C2799g b() {
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Object r11 = r11.f28080a
            java.util.LinkedHashMap r11 = (java.util.LinkedHashMap) r11
            java.util.Collection r11 = r11.values()
            java.util.Iterator r11 = r11.iterator()
        L20:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L41
            java.lang.Object r4 = r11.next()
            Z3.g r4 = (Z3.C2799g) r4
            int[] r5 = r4.f28075b
            r0.add(r5)
            long[] r5 = r4.f28076c
            r1.add(r5)
            long[] r5 = r4.f28077d
            r2.add(r5)
            long[] r4 = r4.f28078e
            r3.add(r4)
            goto L20
        L41:
            Z3.g r11 = new Z3.g
            int r4 = r0.size()
            int[][] r4 = new int[r4][]
            java.lang.Object[] r0 = r0.toArray(r4)
            int[][] r0 = (int[][]) r0
            int r4 = r0.length
            r5 = 0
            r6 = r5
            r7 = r6
        L53:
            if (r6 >= r4) goto L5c
            r8 = r0[r6]
            int r8 = r8.length
            int r7 = r7 + r8
            int r6 = r6 + 1
            goto L53
        L5c:
            int[] r4 = new int[r7]
            int r6 = r0.length
            r7 = r5
            r8 = r7
        L61:
            if (r7 >= r6) goto L6e
            r9 = r0[r7]
            int r10 = r9.length
            java.lang.System.arraycopy(r9, r5, r4, r8, r10)
            int r9 = r9.length
            int r8 = r8 + r9
            int r7 = r7 + 1
            goto L61
        L6e:
            int r0 = r1.size()
            long[][] r0 = new long[r0][]
            java.lang.Object[] r0 = r1.toArray(r0)
            long[][] r0 = (long[][]) r0
            long[] r0 = Yf.c.a(r0)
            int r1 = r2.size()
            long[][] r1 = new long[r1][]
            java.lang.Object[] r1 = r2.toArray(r1)
            long[][] r1 = (long[][]) r1
            long[] r1 = Yf.c.a(r1)
            int r2 = r3.size()
            long[][] r2 = new long[r2][]
            java.lang.Object[] r2 = r3.toArray(r2)
            long[][] r2 = (long[][]) r2
            long[] r2 = Yf.c.a(r2)
            r11.<init>(r4, r0, r1, r2)
            return r11
    }

    @Override // Ve.g
    public /* synthetic */ void onSuccess(java.lang.Object r1) {
            r0 = this;
            be.q r1 = (p038be.C3128q) r1
            java.lang.Object r0 = r0.f28080a
            com.google.android.gms.internal.cast.d0 r0 = (com.google.android.gms.internal.cast.C4377d0) r0
            r0.f53109i = r1
            T1.c$a r0 = r0.f53108h
            if (r0 == 0) goto L10
            r1 = 0
            r0.a(r1)
        L10:
            return
    }
}
