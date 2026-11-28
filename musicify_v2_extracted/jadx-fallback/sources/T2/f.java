package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T2.f.b f20803a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends T2.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.widget.TextView f20804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T2.d f20805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f20806c;

        public a(android.widget.TextView r2) {
                r1 = this;
                r1.<init>()
                r1.f20804a = r2
                r0 = 1
                r1.f20806c = r0
                T2.d r0 = new T2.d
                r0.<init>(r2)
                r1.f20805b = r0
                return
        }

        @Override // T2.f.b
        public final android.text.InputFilter[] a(android.text.InputFilter[] r7) {
                r6 = this;
                boolean r0 = r6.f20806c
                r1 = 0
                r2 = 1
                if (r0 != 0) goto L3e
                android.util.SparseArray r6 = new android.util.SparseArray
                r6.<init>(r2)
                r0 = r1
            Lc:
                int r2 = r7.length
                if (r0 >= r2) goto L1b
                r2 = r7[r0]
                boolean r3 = r2 instanceof T2.d
                if (r3 == 0) goto L18
                r6.put(r0, r2)
            L18:
                int r0 = r0 + 1
                goto Lc
            L1b:
                int r0 = r6.size()
                if (r0 != 0) goto L22
                return r7
            L22:
                int r0 = r7.length
                int r2 = r7.length
                int r3 = r6.size()
                int r2 = r2 - r3
                android.text.InputFilter[] r2 = new android.text.InputFilter[r2]
                r3 = r1
            L2c:
                if (r1 >= r0) goto L3d
                int r4 = r6.indexOfKey(r1)
                if (r4 >= 0) goto L3a
                r4 = r7[r1]
                r2[r3] = r4
                int r3 = r3 + 1
            L3a:
                int r1 = r1 + 1
                goto L2c
            L3d:
                return r2
            L3e:
                int r0 = r7.length
                r3 = r1
            L40:
                T2.d r4 = r6.f20805b
                if (r3 >= r0) goto L4c
                r5 = r7[r3]
                if (r5 != r4) goto L49
                return r7
            L49:
                int r3 = r3 + 1
                goto L40
            L4c:
                int r6 = r7.length
                int r6 = r6 + r2
                android.text.InputFilter[] r6 = new android.text.InputFilter[r6]
                java.lang.System.arraycopy(r7, r1, r6, r1, r0)
                r6[r0] = r4
                return r6
        }

        @Override // T2.f.b
        public final boolean b() {
                r0 = this;
                boolean r0 = r0.f20806c
                return r0
        }

        @Override // T2.f.b
        public final void c(boolean r2) {
                r1 = this;
                if (r2 == 0) goto Lf
                android.widget.TextView r2 = r1.f20804a
                android.text.method.TransformationMethod r0 = r2.getTransformationMethod()
                android.text.method.TransformationMethod r1 = r1.e(r0)
                r2.setTransformationMethod(r1)
            Lf:
                return
        }

        @Override // T2.f.b
        public final void d(boolean r2) {
                r1 = this;
                r1.f20806c = r2
                android.widget.TextView r2 = r1.f20804a
                android.text.method.TransformationMethod r0 = r2.getTransformationMethod()
                android.text.method.TransformationMethod r0 = r1.e(r0)
                r2.setTransformationMethod(r0)
                android.text.InputFilter[] r0 = r2.getFilters()
                android.text.InputFilter[] r1 = r1.a(r0)
                r2.setFilters(r1)
                return
        }

        @Override // T2.f.b
        public final android.text.method.TransformationMethod e(android.text.method.TransformationMethod r1) {
                r0 = this;
                boolean r0 = r0.f20806c
                if (r0 == 0) goto L14
                boolean r0 = r1 instanceof T2.h
                if (r0 == 0) goto L9
                return r1
            L9:
                boolean r0 = r1 instanceof android.text.method.PasswordTransformationMethod
                if (r0 == 0) goto Le
                return r1
            Le:
                T2.h r0 = new T2.h
                r0.<init>(r1)
                return r0
            L14:
                boolean r0 = r1 instanceof T2.h
                if (r0 == 0) goto L1d
                T2.h r1 = (T2.h) r1
                android.text.method.TransformationMethod r0 = r1.f20812a
                return r0
            L1d:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public android.text.InputFilter[] a(android.text.InputFilter[] r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public boolean b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void c(boolean r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public void d(boolean r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public android.text.method.TransformationMethod e(android.text.method.TransformationMethod r1) {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends T2.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T2.f.a f20807a;

        public c(android.widget.TextView r2) {
                r1 = this;
                r1.<init>()
                T2.f$a r0 = new T2.f$a
                r0.<init>(r2)
                r1.f20807a = r0
                return
        }

        @Override // T2.f.b
        public final android.text.InputFilter[] a(android.text.InputFilter[] r2) {
                r1 = this;
                boolean r0 = androidx.emoji2.text.c.d()
                if (r0 != 0) goto L7
                return r2
            L7:
                T2.f$a r1 = r1.f20807a
                android.text.InputFilter[] r1 = r1.a(r2)
                return r1
        }

        @Override // T2.f.b
        public final boolean b() {
                r0 = this;
                T2.f$a r0 = r0.f20807a
                boolean r0 = r0.f20806c
                return r0
        }

        @Override // T2.f.b
        public final void c(boolean r2) {
                r1 = this;
                boolean r0 = androidx.emoji2.text.c.d()
                if (r0 != 0) goto L7
                return
            L7:
                T2.f$a r1 = r1.f20807a
                r1.c(r2)
                return
        }

        @Override // T2.f.b
        public final void d(boolean r2) {
                r1 = this;
                boolean r0 = androidx.emoji2.text.c.d()
                T2.f$a r1 = r1.f20807a
                if (r0 != 0) goto Lb
                r1.f20806c = r2
                return
            Lb:
                r1.d(r2)
                return
        }

        @Override // T2.f.b
        public final android.text.method.TransformationMethod e(android.text.method.TransformationMethod r2) {
                r1 = this;
                boolean r0 = androidx.emoji2.text.c.d()
                if (r0 != 0) goto L7
                return r2
            L7:
                T2.f$a r1 = r1.f20807a
                android.text.method.TransformationMethod r1 = r1.e(r2)
                return r1
        }
    }

    public f(android.widget.TextView r2) {
            r1 = this;
            r1.<init>()
            T2.f$c r0 = new T2.f$c
            r0.<init>(r2)
            r1.f20803a = r0
            return
    }
}
