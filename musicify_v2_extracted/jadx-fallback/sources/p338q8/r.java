package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends p338q8.AbstractC6069q {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73331f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73332g0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73333e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 15
            r0.<init>(r1)
            p338q8.r.f73331f0 = r0
            java.lang.String r1 = "item_preference_title_description"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131559380(0x7f0d03d4, float:1.8744102E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.r.f73332g0 = r0
            r1 = 2131364452(0x7f0a0a64, float:1.8348741E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362093(0x7f0a012d, float:1.8343957E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364460(0x7f0a0a6c, float:1.8348758E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364454(0x7f0a0a66, float:1.8348746E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364458(0x7f0a0a6a, float:1.8348754E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362050(0x7f0a0102, float:1.834387E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364157(0x7f0a093d, float:1.8348143E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363571(0x7f0a06f3, float:1.8346955E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131364473(0x7f0a0a79, float:1.8348784E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131364453(0x7f0a0a65, float:1.8348743E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131362558(0x7f0a02fe, float:1.83449E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            r2 = 14
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73333e0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73333e0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.r7 r6 = (p338q8.AbstractC6093r7) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73333e0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73333e0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        Lb:
            r0 = 95
            if (r0 != r3) goto L14
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f73228Z = r4
            return r1
        L14:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L1b
            java.lang.String r4 = (java.lang.String) r4
            return r1
        L1b:
            r0 = 92
            if (r0 != r3) goto L24
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.f73227Y = r4
            return r1
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f73333e0 = r0     // Catch: java.lang.Throwable -> Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            java.lang.Object r2 = r2.f73232d0
            q8.r7 r2 = (p338q8.AbstractC6093r7) r2
            r2.m()
            return
        Le:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73333e0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r4 = r4.f73232d0
            q8.r7 r4 = (p338q8.AbstractC6093r7) r4
            boolean r4 = r4.v()
            if (r4 == 0) goto L1a
            return r1
        L1a:
            r4 = 0
            return r4
        L1c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f73333e0 = r0     // Catch: java.lang.Throwable -> L11
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r0 = r2.f73232d0
            q8.r7 r0 = (p338q8.AbstractC6093r7) r0
            r0.x()
            r2.b0()
            return
        L11:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
    }
}
