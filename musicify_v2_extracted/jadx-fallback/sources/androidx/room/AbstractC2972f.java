package androidx.room;

/* JADX INFO: renamed from: androidx.room.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001c\u0010\u001eJ/\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 J1\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u001f\u0010!J/\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a¢\u0006\u0004\b#\u0010%¨\u0006&"}, d2 = {"Landroidx/room/f;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "insert", "(Lo5/a;Ljava/lang/Object;)V", "", "entities", "(Lo5/a;[Ljava/lang/Object;)V", "", "(Lo5/a;Ljava/lang/Iterable;)V", "", "insertAndReturnId", "(Lo5/a;Ljava/lang/Object;)J", "", "", "insertAndReturnIdsArray", "(Lo5/a;Ljava/util/Collection;)[J", "(Lo5/a;[Ljava/lang/Object;)[J", "insertAndReturnIdsArrayBox", "(Lo5/a;Ljava/util/Collection;)[Ljava/lang/Long;", "(Lo5/a;[Ljava/lang/Object;)[Ljava/lang/Long;", "", "insertAndReturnIdsList", "(Lo5/a;[Ljava/lang/Object;)Ljava/util/List;", "(Lo5/a;Ljava/util/Collection;)Ljava/util/List;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2972f<T> {
    public AbstractC2972f() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void bind(p295o5.c r1, T r2);

    public abstract java.lang.String createQuery();

    public final void insert(p295o5.a r2, java.lang.Iterable<? extends T> r3) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L8
            return
        L8:
            java.lang.String r0 = r1.createQuery()
            o5.c r2 = r2.J0(r0)
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L2a
        L14:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L14
            r1.bind(r2, r0)     // Catch: java.lang.Throwable -> L2a
            r2.H0()     // Catch: java.lang.Throwable -> L2a
            r2.reset()     // Catch: java.lang.Throwable -> L2a
            goto L14
        L2a:
            r1 = move-exception
            goto L33
        L2c:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            N5.b0.b(r2, r1)
            return
        L33:
            throw r1     // Catch: java.lang.Throwable -> L34
        L34:
            r3 = move-exception
            N5.b0.b(r2, r1)
            throw r3
    }

    public final void insert(p295o5.a r2, T r3) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L8
            return
        L8:
            java.lang.String r0 = r1.createQuery()
            o5.c r2 = r2.J0(r0)
            r1.bind(r2, r3)     // Catch: java.lang.Throwable -> L1a
            r2.H0()     // Catch: java.lang.Throwable -> L1a
            r2.close()
            return
        L1a:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            N5.b0.b(r2, r1)
            throw r3
    }

    public final void insert(p295o5.a r2, T[] r3) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L8
            return
        L8:
            java.lang.String r0 = r1.createQuery()
            o5.c r2 = r2.J0(r0)
            kotlin.jvm.internal.b r3 = D1.c.s(r3)     // Catch: java.lang.Throwable -> L2a
        L14:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L14
            r1.bind(r2, r0)     // Catch: java.lang.Throwable -> L2a
            r2.H0()     // Catch: java.lang.Throwable -> L2a
            r2.reset()     // Catch: java.lang.Throwable -> L2a
            goto L14
        L2a:
            r1 = move-exception
            goto L33
        L2c:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            N5.b0.b(r2, r1)
            return
        L33:
            throw r1     // Catch: java.lang.Throwable -> L34
        L34:
            r3 = move-exception
            N5.b0.b(r2, r1)
            throw r3
    }

    public final long insertAndReturnId(p295o5.a r2, T r3) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto La
            r1 = -1
            return r1
        La:
            java.lang.String r0 = r1.createQuery()
            o5.c r0 = r2.J0(r0)
            r1.bind(r0, r3)     // Catch: java.lang.Throwable -> L20
            r0.H0()     // Catch: java.lang.Throwable -> L20
            r0.close()
            long r1 = D0.n.f(r2)
            return r1
        L20:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L22
        L22:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

    public final long[] insertAndReturnIdsArray(p295o5.a r7, java.util.Collection<? extends T> r8) {
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            if (r8 != 0) goto Lb
            long[] r6 = new long[r0]
            return r6
        Lb:
            java.lang.String r1 = r6.createQuery()
            o5.c r1 = r7.J0(r1)
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L34
            long[] r3 = new long[r2]     // Catch: java.lang.Throwable -> L34
        L19:
            if (r0 >= r2) goto L3d
            r4 = r8
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L34
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r4 = p042bi.v.X(r0, r4)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L36
            r6.bind(r1, r4)     // Catch: java.lang.Throwable -> L34
            r1.H0()     // Catch: java.lang.Throwable -> L34
            r1.reset()     // Catch: java.lang.Throwable -> L34
            long r4 = D0.n.f(r7)     // Catch: java.lang.Throwable -> L34
            goto L38
        L34:
            r6 = move-exception
            goto L42
        L36:
            r4 = -1
        L38:
            r3[r0] = r4     // Catch: java.lang.Throwable -> L34
            int r0 = r0 + 1
            goto L19
        L3d:
            r6 = 0
            N5.b0.b(r1, r6)
            return r3
        L42:
            throw r6     // Catch: java.lang.Throwable -> L43
        L43:
            r7 = move-exception
            N5.b0.b(r1, r6)
            throw r7
    }

    public final long[] insertAndReturnIdsArray(p295o5.a r7, T[] r8) {
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            if (r8 != 0) goto Lb
            long[] r6 = new long[r0]
            return r6
        Lb:
            java.lang.String r1 = r6.createQuery()
            o5.c r1 = r7.J0(r1)
            int r2 = r8.length     // Catch: java.lang.Throwable -> L2a
            long[] r3 = new long[r2]     // Catch: java.lang.Throwable -> L2a
        L16:
            if (r0 >= r2) goto L33
            r4 = r8[r0]     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L2c
            r6.bind(r1, r4)     // Catch: java.lang.Throwable -> L2a
            r1.H0()     // Catch: java.lang.Throwable -> L2a
            r1.reset()     // Catch: java.lang.Throwable -> L2a
            long r4 = D0.n.f(r7)     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2a:
            r6 = move-exception
            goto L38
        L2c:
            r4 = -1
        L2e:
            r3[r0] = r4     // Catch: java.lang.Throwable -> L2a
            int r0 = r0 + 1
            goto L16
        L33:
            r6 = 0
            N5.b0.b(r1, r6)
            return r3
        L38:
            throw r6     // Catch: java.lang.Throwable -> L39
        L39:
            r7 = move-exception
            N5.b0.b(r1, r6)
            throw r7
    }

    public final java.lang.Long[] insertAndReturnIdsArrayBox(p295o5.a r7, java.util.Collection<? extends T> r8) {
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            if (r8 != 0) goto Lb
            java.lang.Long[] r6 = new java.lang.Long[r0]
            return r6
        Lb:
            java.lang.String r1 = r6.createQuery()
            o5.c r1 = r7.J0(r1)
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L34
            java.lang.Long[] r3 = new java.lang.Long[r2]     // Catch: java.lang.Throwable -> L34
        L19:
            if (r0 >= r2) goto L41
            r4 = r8
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L34
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r4 = p042bi.v.X(r0, r4)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L36
            r6.bind(r1, r4)     // Catch: java.lang.Throwable -> L34
            r1.H0()     // Catch: java.lang.Throwable -> L34
            r1.reset()     // Catch: java.lang.Throwable -> L34
            long r4 = D0.n.f(r7)     // Catch: java.lang.Throwable -> L34
            goto L38
        L34:
            r6 = move-exception
            goto L46
        L36:
            r4 = -1
        L38:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L34
            r3[r0] = r4     // Catch: java.lang.Throwable -> L34
            int r0 = r0 + 1
            goto L19
        L41:
            r6 = 0
            N5.b0.b(r1, r6)
            return r3
        L46:
            throw r6     // Catch: java.lang.Throwable -> L47
        L47:
            r7 = move-exception
            N5.b0.b(r1, r6)
            throw r7
    }

    public final java.lang.Long[] insertAndReturnIdsArrayBox(p295o5.a r7, T[] r8) {
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            if (r8 != 0) goto Lb
            java.lang.Long[] r6 = new java.lang.Long[r0]
            return r6
        Lb:
            java.lang.String r1 = r6.createQuery()
            o5.c r1 = r7.J0(r1)
            int r2 = r8.length     // Catch: java.lang.Throwable -> L2a
            java.lang.Long[] r3 = new java.lang.Long[r2]     // Catch: java.lang.Throwable -> L2a
        L16:
            if (r0 >= r2) goto L37
            r4 = r8[r0]     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L2c
            r6.bind(r1, r4)     // Catch: java.lang.Throwable -> L2a
            r1.H0()     // Catch: java.lang.Throwable -> L2a
            r1.reset()     // Catch: java.lang.Throwable -> L2a
            long r4 = D0.n.f(r7)     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2a:
            r6 = move-exception
            goto L3c
        L2c:
            r4 = -1
        L2e:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L2a
            r3[r0] = r4     // Catch: java.lang.Throwable -> L2a
            int r0 = r0 + 1
            goto L16
        L37:
            r6 = 0
            N5.b0.b(r1, r6)
            return r3
        L3c:
            throw r6     // Catch: java.lang.Throwable -> L3d
        L3d:
            r7 = move-exception
            N5.b0.b(r1, r6)
            throw r7
    }

    public final java.util.List<java.lang.Long> insertAndReturnIdsList(p295o5.a r5, java.util.Collection<? extends T> r6) {
            r4 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r6 != 0) goto La
            bi.x r4 = p042bi.x.f36258a
            return r4
        La:
            ci.b r0 = Bd.c.i()
            java.lang.String r1 = r4.createQuery()
            o5.c r1 = r5.J0(r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L3d
        L1c:
            boolean r2 = r6.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L49
            java.lang.Object r2 = r6.next()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L3f
            r4.bind(r1, r2)     // Catch: java.lang.Throwable -> L3d
            r1.H0()     // Catch: java.lang.Throwable -> L3d
            r1.reset()     // Catch: java.lang.Throwable -> L3d
            long r2 = D0.n.f(r5)     // Catch: java.lang.Throwable -> L3d
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L3d
            r0.add(r2)     // Catch: java.lang.Throwable -> L3d
            goto L1c
        L3d:
            r4 = move-exception
            goto L54
        L3f:
            r2 = -1
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L3d
            r0.add(r2)     // Catch: java.lang.Throwable -> L3d
            goto L1c
        L49:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3d
            r4 = 0
            N5.b0.b(r1, r4)
            ci.b r4 = Bd.c.d(r0)
            return r4
        L54:
            throw r4     // Catch: java.lang.Throwable -> L55
        L55:
            r5 = move-exception
            N5.b0.b(r1, r4)
            throw r5
    }

    public final java.util.List<java.lang.Long> insertAndReturnIdsList(p295o5.a r7, T[] r8) {
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r7, r0)
            if (r8 != 0) goto La
            bi.x r6 = p042bi.x.f36258a
            return r6
        La:
            ci.b r0 = Bd.c.i()
            java.lang.String r1 = r6.createQuery()
            o5.c r1 = r7.J0(r1)
            int r2 = r8.length     // Catch: java.lang.Throwable -> L33
            r3 = 0
        L18:
            if (r3 >= r2) goto L41
            r4 = r8[r3]     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L35
            r6.bind(r1, r4)     // Catch: java.lang.Throwable -> L33
            r1.H0()     // Catch: java.lang.Throwable -> L33
            r1.reset()     // Catch: java.lang.Throwable -> L33
            long r4 = D0.n.f(r7)     // Catch: java.lang.Throwable -> L33
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L33
            r0.add(r4)     // Catch: java.lang.Throwable -> L33
            goto L3e
        L33:
            r6 = move-exception
            goto L4c
        L35:
            r4 = -1
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L33
            r0.add(r4)     // Catch: java.lang.Throwable -> L33
        L3e:
            int r3 = r3 + 1
            goto L18
        L41:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L33
            r6 = 0
            N5.b0.b(r1, r6)
            ci.b r6 = Bd.c.d(r0)
            return r6
        L4c:
            throw r6     // Catch: java.lang.Throwable -> L4d
        L4d:
            r7 = move-exception
            N5.b0.b(r1, r6)
            throw r7
    }
}
