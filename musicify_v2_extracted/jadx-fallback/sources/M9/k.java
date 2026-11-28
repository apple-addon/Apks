package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M9.l f12345a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12346a = null;

        static {
                androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                M9.k.a.f12346a = r0
                return
        }
    }

    public k(M9.l r1) {
            r0 = this;
            r0.<init>()
            r0.f12345a = r1
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r6, androidx.lifecycle.AbstractC2922u.a r7) {
            r5 = this;
            int[] r0 = M9.k.a.f12346a
            int r7 = r7.ordinal()
            r7 = r0[r7]
            r0 = 1
            M9.l r1 = r5.f12345a
            if (r7 == r0) goto Lf0
            r0 = 2
            r2 = 0
            if (r7 == r0) goto Lb5
            r0 = 3
            if (r7 == r0) goto L5b
            r0 = 4
            if (r7 == r0) goto L19
            goto L12a
        L19:
            androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
            O4.U r7 = r1.b()
            Qj.l0 r7 = r7.f14703f
            Qj.j0 r7 = r7.f16135a
            java.lang.Object r7 = r7.getValue()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L2d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r7.next()
            r3 = r0
            O4.s r3 = (O4.C1808s) r3
            java.lang.String r3 = r3.f14725f
            java.lang.String r4 = r6.getTag()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2d
            r2 = r0
            goto L2d
        L48:
            O4.s r2 = (O4.C1808s) r2
            if (r2 == 0) goto L53
            O4.U r7 = r1.b()
            r7.b(r2)
        L53:
            androidx.lifecycle.u r6 = r6.getLifecycle()
            r6.d(r5)
            return
        L5b:
            androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
            android.app.Dialog r5 = r6.requireDialog()
            boolean r5 = r5.isShowing()
            if (r5 != 0) goto L12a
            O4.U r5 = r1.b()
            Qj.l0 r5 = r5.f14702e
            Qj.j0 r5 = r5.f16135a
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            int r7 = r5.size()
            java.util.ListIterator r7 = r5.listIterator(r7)
        L7d:
            boolean r0 = r7.hasPrevious()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r7.previous()
            O4.s r0 = (O4.C1808s) r0
            java.lang.String r0 = r0.f14725f
            java.lang.String r2 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L7d
            int r7 = r7.nextIndex()
            goto L9b
        L9a:
            r7 = -1
        L9b:
            java.lang.Object r0 = p042bi.v.e0(r7, r5)
            O4.s r0 = (O4.C1808s) r0
            java.lang.Object r5 = p042bi.v.m0(r5)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
            if (r5 != 0) goto Lae
            r6.toString()
        Lae:
            if (r0 == 0) goto L12a
            r5 = 0
            r1.l(r7, r0, r5)
            return
        Lb5:
            androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
            O4.U r5 = r1.b()
            Qj.l0 r5 = r5.f14703f
            Qj.j0 r5 = r5.f16135a
            java.lang.Object r5 = r5.getValue()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Lc9:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Le4
            java.lang.Object r7 = r5.next()
            r0 = r7
            O4.s r0 = (O4.C1808s) r0
            java.lang.String r0 = r0.f14725f
            java.lang.String r3 = r6.getTag()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto Lc9
            r2 = r7
            goto Lc9
        Le4:
            O4.s r2 = (O4.C1808s) r2
            if (r2 == 0) goto L12a
            O4.U r5 = r1.b()
            r5.b(r2)
            return
        Lf0:
            androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
            O4.U r5 = r1.b()
            Qj.l0 r5 = r5.f14702e
            Qj.j0 r5 = r5.f16135a
            java.lang.Object r5 = r5.getValue()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r7 = r5 instanceof java.util.Collection
            if (r7 == 0) goto L10e
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L10e
            goto L12b
        L10e:
            java.util.Iterator r5 = r5.iterator()
        L112:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L12b
            java.lang.Object r7 = r5.next()
            O4.s r7 = (O4.C1808s) r7
            java.lang.String r7 = r7.f14725f
            java.lang.String r0 = r6.getTag()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
            if (r7 == 0) goto L112
        L12a:
            return
        L12b:
            com.apple.android.music.utils.ExtensionsKt.w(r6)
            return
    }
}
