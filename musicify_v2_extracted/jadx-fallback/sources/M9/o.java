package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static M9.o f12357a;

    public static void a(android.content.Context r1) {
            M9.r r1 = e(r1)
            if (r1 != 0) goto L8
            r1 = 0
            goto Lc
        L8:
            androidx.navigation.fragment.NavHostFragment r1 = r1.b()
        Lc:
            if (r1 != 0) goto Lf
            goto L2c
        Lf:
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L1a
            goto L2c
        L1a:
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            int r0 = r0.H()
            if (r0 == 0) goto L2c
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            r0.U()
            goto L1a
        L2c:
            return
    }

    public static M9.o b() {
            M9.o r0 = M9.o.f12357a
            if (r0 != 0) goto Lb
            M9.o r0 = new M9.o
            r0.<init>()
            M9.o.f12357a = r0
        Lb:
            M9.o r0 = M9.o.f12357a
            return r0
    }

    public static boolean c(android.content.Context r5, int r6) {
            M9.r r5 = e(r5)
            if (r5 != 0) goto L8
            r5 = 0
            goto Lc
        L8:
            androidx.navigation.fragment.NavHostFragment r5 = r5.b()
        Lc:
            r0 = 0
            if (r5 != 0) goto L10
            goto L3c
        L10:
            androidx.fragment.app.G r1 = r5.getChildFragmentManager()
            int r1 = r1.H()
            r2 = r0
        L19:
            if (r2 >= r1) goto L3c
            androidx.fragment.app.G r3 = r5.getChildFragmentManager()
            java.util.ArrayList<androidx.fragment.app.a> r3 = r3.f30884d
            java.lang.Object r3 = r3.get(r2)
            androidx.fragment.app.G$k r3 = (androidx.fragment.app.G.k) r3
            java.lang.String r3 = r3.getName()
            java.lang.String r4 = java.lang.String.valueOf(r6)
            if (r3 == 0) goto L39
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L39
            r5 = 1
            return r5
        L39:
            int r2 = r2 + 1
            goto L19
        L3c:
            return r0
    }

    public static void d(android.content.Context r1, int r2) {
            com.apple.android.music.common.activity.BaseActivity r0 = D1.v.j(r1)
            if (r0 == 0) goto L11
            androidx.fragment.app.H r0 = r0.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L11
            goto L22
        L11:
            androidx.navigation.fragment.NavHostFragment r1 = M9.p.g(r1)
            if (r1 != 0) goto L18
            goto L22
        L18:
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L23
        L22:
            return
        L23:
            O4.J r1 = r1.d1()
            r0 = 0
            r1.g(r2, r0)
            return
    }

    public static M9.r e(android.content.Context r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof android.app.Activity
            if (r1 == 0) goto L21
            boolean r0 = r2 instanceof M9.r
            if (r0 == 0) goto Lf
            M9.r r2 = (M9.r) r2
            return r2
        Lf:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.Class<M9.r> r0 = M9.r.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "Please attach "
            java.lang.String r0 = r1.concat(r0)
            r2.<init>(r0)
            throw r2
        L21:
            boolean r1 = r2 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L30
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            M9.r r2 = e(r2)
            return r2
        L30:
            return r0
    }
}
