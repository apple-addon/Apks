package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p113f2.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f57524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f57527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57529k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f57532o;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final android.util.SparseIntArray f57533a = null;

        static {
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                f2.h.a.f57533a = r0
                r1 = 4
                r2 = 1
                r0.append(r1, r2)
                r3 = 2
                r0.append(r3, r3)
                r3 = 11
                r4 = 3
                r0.append(r3, r4)
                r5 = 0
                r0.append(r5, r1)
                r1 = 5
                r0.append(r2, r1)
                r2 = 8
                r5 = 6
                r0.append(r2, r5)
                r6 = 9
                r7 = 7
                r0.append(r6, r7)
                r0.append(r4, r6)
                r4 = 10
                r0.append(r4, r2)
                r0.append(r7, r3)
                r2 = 12
                r0.append(r5, r2)
                r0.append(r1, r4)
                return
        }
    }

    public h() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f57534e = r0
            r0 = 0
            r2.f57524f = r0
            r0 = -1
            r2.f57525g = r0
            r0 = 0
            r2.f57526h = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2.f57527i = r1
            r2.f57528j = r1
            r2.f57529k = r1
            r2.l = r1
            r2.f57530m = r1
            r2.f57531n = r1
            r2.f57532o = r0
            return
    }

    @Override // p113f2.d
    public final void a(java.util.HashMap<java.lang.String, p092e2.d> r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p113f2.d
    public final p113f2.d b() {
            r2 = this;
            f2.h r0 = new f2.h
            r0.<init>()
            super.c(r2)
            java.lang.String r1 = r2.f57524f
            r0.f57524f = r1
            int r1 = r2.f57525g
            r0.f57525g = r1
            int r1 = r2.f57526h
            r0.f57526h = r1
            float r1 = r2.f57527i
            r0.f57527i = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f57528j = r1
            float r1 = r2.f57529k
            r0.f57529k = r1
            float r1 = r2.l
            r0.l = r1
            float r1 = r2.f57530m
            r0.f57530m = r1
            float r2 = r2.f57531n
            r0.f57531n = r2
            return r0
    }

    @Override // p113f2.d
    public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            f2.d r0 = r0.b()
            return r0
    }

    @Override // p113f2.d
    public final void e(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            int[] r0 = p134g2.d.f58514i
            android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r8, r0)
            android.util.SparseIntArray r8 = f2.h.a.f57533a
            int r8 = r7.getIndexCount()
            r0 = 0
            r1 = r0
        Le:
            if (r1 >= r8) goto Ld3
            int r2 = r7.getIndex(r1)
            android.util.SparseIntArray r3 = f2.h.a.f57533a
            int r4 = r3.get(r2)
            r5 = 3
            switch(r4) {
                case 1: goto La2;
                case 2: goto L99;
                case 3: goto L7f;
                case 4: goto L76;
                case 5: goto L6d;
                case 6: goto L64;
                case 7: goto L5a;
                case 8: goto L4e;
                case 9: goto L44;
                case 10: goto L3a;
                case 11: goto L30;
                case 12: goto L26;
                default: goto L1e;
            }
        L1e:
            java.lang.Integer.toHexString(r2)
            r3.get(r2)
            goto Lcf
        L26:
            float r3 = r6.f57528j
            float r2 = r7.getFloat(r2, r3)
            r6.f57528j = r2
            goto Lcf
        L30:
            float r3 = r6.f57527i
            float r2 = r7.getFloat(r2, r3)
            r6.f57527i = r2
            goto Lcf
        L3a:
            int r3 = r6.f57525g
            int r2 = r7.getInt(r2, r3)
            r6.f57525g = r2
            goto Lcf
        L44:
            int r3 = r6.f57532o
            int r2 = r7.getInt(r2, r3)
            r6.f57532o = r2
            goto Lcf
        L4e:
            float r3 = r6.f57528j
            float r2 = r7.getFloat(r2, r3)
            r6.f57527i = r2
            r6.f57528j = r2
            goto Lcf
        L5a:
            float r3 = r6.l
            float r2 = r7.getFloat(r2, r3)
            r6.l = r2
            goto Lcf
        L64:
            float r3 = r6.f57529k
            float r2 = r7.getFloat(r2, r3)
            r6.f57529k = r2
            goto Lcf
        L6d:
            int r3 = r6.f57526h
            int r2 = r7.getInt(r2, r3)
            r6.f57526h = r2
            goto Lcf
        L76:
            int r3 = r6.f57534e
            int r2 = r7.getInteger(r2, r3)
            r6.f57534e = r2
            goto Lcf
        L7f:
            android.util.TypedValue r3 = r7.peekValue(r2)
            int r3 = r3.type
            if (r3 != r5) goto L8e
            java.lang.String r2 = r7.getString(r2)
            r6.f57524f = r2
            goto Lcf
        L8e:
            java.lang.String[] r3 = X1.c.f25410c
            int r2 = r7.getInteger(r2, r0)
            r2 = r3[r2]
            r6.f57524f = r2
            goto Lcf
        L99:
            int r3 = r6.f57485a
            int r2 = r7.getInt(r2, r3)
            r6.f57485a = r2
            goto Lcf
        La2:
            boolean r3 = p113f2.q.f57622i1
            if (r3 == 0) goto Lb8
            int r3 = r6.f57486b
            int r3 = r7.getResourceId(r2, r3)
            r6.f57486b = r3
            r4 = -1
            if (r3 != r4) goto Lcf
            java.lang.String r2 = r7.getString(r2)
            r6.f57487c = r2
            goto Lcf
        Lb8:
            android.util.TypedValue r3 = r7.peekValue(r2)
            int r3 = r3.type
            if (r3 != r5) goto Lc7
            java.lang.String r2 = r7.getString(r2)
            r6.f57487c = r2
            goto Lcf
        Lc7:
            int r3 = r6.f57486b
            int r2 = r7.getResourceId(r2, r3)
            r6.f57486b = r2
        Lcf:
            int r1 = r1 + 1
            goto Le
        Ld3:
            return
    }
}
