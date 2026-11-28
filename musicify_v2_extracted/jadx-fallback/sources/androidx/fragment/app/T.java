package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.fragment.app.U f31004a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.fragment.app.Y f31005b = null;

    static {
            androidx.fragment.app.U r0 = new androidx.fragment.app.U
            r0.<init>()
            androidx.fragment.app.T.f31004a = r0
            java.lang.Class<v5.h> r0 = p433v5.h.class
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L19
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch: java.lang.Exception -> L19
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L19
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L19
            androidx.fragment.app.Y r0 = (androidx.fragment.app.Y) r0     // Catch: java.lang.Exception -> L19
            goto L1a
        L19:
            r0 = 0
        L1a:
            androidx.fragment.app.T.f31005b = r0
            return
    }

    public static final void a(androidx.fragment.app.ComponentCallbacksC2867o r1, androidx.fragment.app.ComponentCallbacksC2867o r2, boolean r3, F.C1093a r4) {
            java.lang.String r0 = "inFragment"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "outFragment"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L11
            k2.w r1 = r2.getEnterTransitionCallback()
            goto L15
        L11:
            k2.w r1 = r1.getEnterTransitionCallback()
        L15:
            if (r1 == 0) goto L65
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r4.f3590c
            r1.<init>(r2)
            java.util.Set r2 = r4.entrySet()
            F.a$a r2 = (F.C1093a.C0045a) r2
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3e
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            android.view.View r3 = (android.view.View) r3
            r1.add(r3)
            goto L28
        L3e:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r4.f3590c
            r1.<init>(r2)
            java.util.Set r2 = r4.entrySet()
            F.a$a r2 = (F.C1093a.C0045a) r2
            java.util.Iterator r2 = r2.iterator()
        L4f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L65
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            java.lang.String r3 = (java.lang.String) r3
            r1.add(r3)
            goto L4f
        L65:
            return
    }

    public static final java.lang.String b(F.C1093a<java.lang.String, java.lang.String> r3, java.lang.String r4) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r3 = r3.entrySet()
            F.a$a r3 = (F.C1093a.C0045a) r3
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto Lf
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto Lf
        L31:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.size()
            r3.<init>(r4)
            java.util.Set r4 = r0.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r3.add(r0)
            goto L42
        L58:
            java.lang.Object r3 = p042bi.v.d0(r3)
            java.lang.String r3 = (java.lang.String) r3
            return r3
    }

    public static final void c(int r1, java.util.ArrayList r2) {
            java.util.Iterator r2 = r2.iterator()
        L4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r2.next()
            android.view.View r0 = (android.view.View) r0
            r0.setVisibility(r1)
            goto L4
        L14:
            return
    }
}
