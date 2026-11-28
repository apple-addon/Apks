package androidx.room;

/* JADX INFO: renamed from: androidx.room.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/room/e;", "T", "", "<init>", "()V", "", "createQuery", "()Ljava/lang/String;", "Lo5/c;", "statement", "entity", "", "bind", "(Lo5/c;Ljava/lang/Object;)V", "Lo5/a;", "connection", "", "handle", "(Lo5/a;Ljava/lang/Object;)I", "", "entities", "handleMultiple", "(Lo5/a;Ljava/lang/Iterable;)I", "", "(Lo5/a;[Ljava/lang/Object;)I", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AbstractC2971e<T> {
    public AbstractC2971e() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void bind(p295o5.c r1, T r2);

    public abstract java.lang.String createQuery();

    public final int handle(p295o5.a r2, T r3) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L9
            r1 = 0
            return r1
        L9:
            java.lang.String r0 = r1.createQuery()
            o5.c r0 = r2.J0(r0)
            r1.bind(r0, r3)     // Catch: java.lang.Throwable -> L1f
            r0.H0()     // Catch: java.lang.Throwable -> L1f
            r0.close()
            int r1 = D0.n.g(r2)
            return r1
        L1f:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L21
        L21:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

    public final int handleMultiple(p295o5.a r4, java.lang.Iterable<? extends T> r5) {
            r3 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = r3.createQuery()
            o5.c r1 = r4.J0(r1)
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L30
        L15:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L32
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L15
            r3.bind(r1, r2)     // Catch: java.lang.Throwable -> L30
            r1.H0()     // Catch: java.lang.Throwable -> L30
            r1.reset()     // Catch: java.lang.Throwable -> L30
            int r2 = D0.n.g(r4)     // Catch: java.lang.Throwable -> L30
            int r0 = r0 + r2
            goto L15
        L30:
            r3 = move-exception
            goto L39
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            r3 = 0
            N5.b0.b(r1, r3)
            return r0
        L39:
            throw r3     // Catch: java.lang.Throwable -> L3a
        L3a:
            r4 = move-exception
            N5.b0.b(r1, r3)
            throw r4
    }

    public final int handleMultiple(p295o5.a r4, T[] r5) {
            r3 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = r3.createQuery()
            o5.c r1 = r4.J0(r1)
            kotlin.jvm.internal.b r5 = D1.c.s(r5)     // Catch: java.lang.Throwable -> L30
        L15:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L32
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L15
            r3.bind(r1, r2)     // Catch: java.lang.Throwable -> L30
            r1.H0()     // Catch: java.lang.Throwable -> L30
            r1.reset()     // Catch: java.lang.Throwable -> L30
            int r2 = D0.n.g(r4)     // Catch: java.lang.Throwable -> L30
            int r0 = r0 + r2
            goto L15
        L30:
            r3 = move-exception
            goto L39
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            r3 = 0
            N5.b0.b(r1, r3)
            return r0
        L39:
            throw r3     // Catch: java.lang.Throwable -> L3a
        L3a:
            r4 = move-exception
            N5.b0.b(r1, r3)
            throw r4
    }
}
