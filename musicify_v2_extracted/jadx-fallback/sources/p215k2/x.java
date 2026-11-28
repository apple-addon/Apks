package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements java.lang.Iterable<android.content.Intent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<android.content.Intent> f61837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f61838b;

    public x(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f61837a = r0
            r1.f61838b = r2
            return
    }

    public final void d(android.content.Intent r2) {
            r1 = this;
            android.content.ComponentName r0 = r2.getComponent()
            if (r0 != 0) goto L10
            android.content.Context r0 = r1.f61838b
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.ComponentName r0 = r2.resolveActivity(r0)
        L10:
            if (r0 == 0) goto L15
            r1.e(r0)
        L15:
            java.util.ArrayList<android.content.Intent> r1 = r1.f61837a
            r1.add(r2)
            return
    }

    public final void e(android.content.ComponentName r3) {
            r2 = this;
            android.content.Context r0 = r2.f61838b
            java.util.ArrayList<android.content.Intent> r2 = r2.f61837a
            int r1 = r2.size()
            android.content.Intent r3 = p215k2.i.a(r0, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
        Lc:
            if (r3 == 0) goto L1a
            r2.add(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            android.content.ComponentName r3 = r3.getComponent()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            android.content.Intent r3 = p215k2.i.a(r0, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            goto Lc
        L1a:
            return
        L1b:
            r2 = move-exception
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>(r2)
            throw r3
    }

    public final void f() {
            r4 = this;
            java.util.ArrayList<android.content.Intent> r0 = r4.f61837a
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L28
            r1 = 0
            android.content.Intent[] r2 = new android.content.Intent[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            android.content.Intent[] r0 = (android.content.Intent[]) r0
            android.content.Intent r2 = new android.content.Intent
            r3 = r0[r1]
            r2.<init>(r3)
            r3 = 268484608(0x1000c000, float:2.539146E-29)
            android.content.Intent r2 = r2.addFlags(r3)
            r0[r1] = r2
            android.content.Context r4 = r4.f61838b
            r1 = 0
            r4.startActivities(r0, r1)
            return
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "No intents added to TaskStackBuilder; cannot startActivities"
            r4.<init>(r0)
            throw r4
    }

    @Override // java.lang.Iterable
    @java.lang.Deprecated
    public final java.util.Iterator<android.content.Intent> iterator() {
            r0 = this;
            java.util.ArrayList<android.content.Intent> r0 = r0.f61837a
            java.util.Iterator r0 = r0.iterator()
            return r0
    }
}
