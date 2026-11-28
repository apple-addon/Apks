package p441ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p441ve.a.AbstractBinderC0855a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f77664f;

    public b(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.dynamic.IObjectWrapper"
            r1.<init>(r0)
            r1.f77664f = r2
            return
    }

    public static <T> T j1(p441ve.a r7) {
            boolean r0 = r7 instanceof p441ve.b
            if (r0 == 0) goto L9
            ve.b r7 = (p441ve.b) r7
            java.lang.Object r7 = r7.f77664f
            return r7
        L9:
            android.os.IBinder r7 = r7.asBinder()
            java.lang.Class r0 = r7.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
            r3 = 0
            r4 = r3
            r3 = r2
        L1a:
            if (r2 >= r1) goto L2a
            r5 = r0[r2]
            boolean r6 = r5.isSynthetic()
            if (r6 != 0) goto L27
            int r3 = r3 + 1
            r4 = r5
        L27:
            int r2 = r2 + 1
            goto L1a
        L2a:
            r1 = 1
            if (r3 != r1) goto L58
            p283ne.C5538m.h(r4)
            boolean r0 = r4.isAccessible()
            if (r0 != 0) goto L50
            r4.setAccessible(r1)
            java.lang.Object r7 = r4.get(r7)     // Catch: java.lang.IllegalAccessException -> L3e java.lang.NullPointerException -> L47
            return r7
        L3e:
            r7 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Could not access the field in remoteBinder."
            r0.<init>(r1, r7)
            throw r0
        L47:
            r7 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Binder object is null."
            r0.<init>(r1, r7)
            throw r0
        L50:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "IObjectWrapper declared field not private!"
            r7.<init>(r0)
            throw r7
        L58:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            int r0 = r0.length
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 53
            r2.<init>(r1)
            java.lang.String r1 = "Unexpected number of IObjectWrapper declared fields: "
            java.lang.String r0 = C3.c0.a(r0, r1, r2)
            r7.<init>(r0)
            throw r7
    }
}
