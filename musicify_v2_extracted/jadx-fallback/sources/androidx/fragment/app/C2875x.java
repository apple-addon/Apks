package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2875x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.b0<java.lang.ClassLoader, F.b0<java.lang.String, java.lang.Class<?>>> f31158a = null;

    static {
            F.b0 r0 = new F.b0
            r0.<init>()
            androidx.fragment.app.C2875x.f31158a = r0
            return
    }

    public static java.lang.Class<?> b(java.lang.ClassLoader r2, java.lang.String r3) throws java.lang.ClassNotFoundException {
            F.b0<java.lang.ClassLoader, F.b0<java.lang.String, java.lang.Class<?>>> r0 = androidx.fragment.app.C2875x.f31158a
            java.lang.Object r1 = r0.get(r2)
            F.b0 r1 = (F.b0) r1
            if (r1 != 0) goto L12
            F.b0 r1 = new F.b0
            r1.<init>()
            r0.put(r2, r1)
        L12:
            java.lang.Object r0 = r1.get(r3)
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L23
            r0 = 0
            java.lang.Class r2 = java.lang.Class.forName(r3, r0, r2)
            r1.put(r3, r2)
            return r2
        L23:
            return r0
    }

    public static java.lang.Class<? extends androidx.fragment.app.ComponentCallbacksC2867o> c(java.lang.ClassLoader r3, java.lang.String r4) {
            java.lang.String r0 = "Unable to instantiate fragment "
            java.lang.Class r3 = b(r3, r4)     // Catch: java.lang.ClassCastException -> L7 java.lang.ClassNotFoundException -> L14
            return r3
        L7:
            r3 = move-exception
            androidx.fragment.app.o$l r1 = new androidx.fragment.app.o$l
            java.lang.String r2 = ": make sure class is a valid subclass of Fragment"
            java.lang.String r4 = F9.j.c(r0, r4, r2)
            r1.<init>(r4, r3)
            throw r1
        L14:
            r3 = move-exception
            androidx.fragment.app.o$l r1 = new androidx.fragment.app.o$l
            java.lang.String r2 = ": make sure class name exists"
            java.lang.String r4 = F9.j.c(r0, r4, r2)
            r1.<init>(r4, r3)
            throw r1
    }

    public androidx.fragment.app.ComponentCallbacksC2867o a(java.lang.String r1) {
            r0 = this;
            r0 = 0
            throw r0
    }
}
