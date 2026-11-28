package p218k5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p256m5.b f61874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p218k5.a.C0736a f61875b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(p218k5.e r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        android.os.Bundle a();
    }

    public c(p256m5.b r1) {
            r0 = this;
            r0.<init>()
            r0.f61874a = r1
            return
    }

    public final android.os.Bundle a(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            m5.b r3 = r3.f61874a
            boolean r0 = r3.f65103g
            if (r0 == 0) goto L29
            android.os.Bundle r0 = r3.f65102f
            r1 = 0
            if (r0 != 0) goto L11
            return r1
        L11:
            boolean r2 = r0.containsKey(r4)
            if (r2 == 0) goto L1c
            android.os.Bundle r2 = p218k5.b.b(r4, r0)
            goto L1d
        L1c:
            r2 = r1
        L1d:
            r0.remove(r4)
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L28
            r3.f65102f = r1
        L28:
            return r2
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state"
            r3.<init>(r4)
            throw r3
    }

    public final k5.c.b b() {
            r5 = this;
            java.lang.String r0 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            m5.b r5 = r5.f61874a
            Re.M r1 = r5.f65099c
            monitor-enter(r1)
            java.util.LinkedHashMap r5 = r5.f65100d     // Catch: java.lang.Throwable -> L34
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L34
        L11:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L34
            r3 = 0
            if (r2 == 0) goto L36
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L34
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L34
            java.lang.Object r4 = r2.getKey()     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L34
            k5.c$b r2 = (k5.c.b) r2     // Catch: java.lang.Throwable -> L34
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L31
            r3 = r2
        L31:
            if (r3 == 0) goto L11
            goto L36
        L34:
            r5 = move-exception
            goto L38
        L36:
            monitor-exit(r1)
            return r3
        L38:
            monitor-exit(r1)
            throw r5
    }

    public final void c(java.lang.String r3, k5.c.b r4) {
            r2 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r4, r0)
            m5.b r2 = r2.f61874a
            Re.M r0 = r2.f65099c
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r2.f65100d     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            java.util.LinkedHashMap r2 = r2.f65100d     // Catch: java.lang.Throwable -> L1b
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> L1b
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return
        L1b:
            r2 = move-exception
            goto L25
        L1d:
            java.lang.String r2 = "SavedStateProvider with the given key is already registered"
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L1b
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1b
            throw r3     // Catch: java.lang.Throwable -> L1b
        L25:
            monitor-exit(r0)
            throw r2
    }

    public final void d() {
            r4 = this;
            java.lang.Class<androidx.lifecycle.r$a> r0 = androidx.lifecycle.r.a.class
            m5.b r1 = r4.f61874a
            boolean r1 = r1.f65104h
            if (r1 == 0) goto L45
            k5.a$a r1 = r4.f61875b
            if (r1 != 0) goto L11
            k5.a$a r1 = new k5.a$a
            r1.<init>(r4)
        L11:
            r4.f61875b = r1
            r1 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L27
            r0.getDeclaredConstructor(r1)     // Catch: java.lang.NoSuchMethodException -> L27
            k5.a$a r4 = r4.f61875b
            if (r4 == 0) goto L26
            java.lang.String r0 = r0.getName()
            java.util.LinkedHashSet r4 = r4.f61873a
            r4.add(r0)
        L26:
            return
        L27:
            r4 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Class "
            r2.<init>(r3)
            java.lang.String r0 = r0.getSimpleName()
            r2.append(r0)
            java.lang.String r0 = " must have default constructor in order to be automatically recreated"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0, r4)
            throw r1
        L45:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Can not perform this action after onSaveInstanceState"
            r4.<init>(r0)
            throw r4
    }
}
