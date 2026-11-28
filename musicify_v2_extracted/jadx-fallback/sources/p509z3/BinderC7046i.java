package p509z3;

/* JADX INFO: renamed from: z3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7046i extends android.os.Binder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uf.E<android.os.Bundle> f86752f;

    public BinderC7046i(java.util.List<android.os.Bundle> r1) {
            r0 = this;
            r0.<init>()
            Uf.E r1 = Uf.E.y(r1)
            r0.f86752f = r1
            return
    }

    public static Uf.E<android.os.Bundle> a(android.os.IBinder r7) {
            r0 = 1
            boolean r1 = r7 instanceof p509z3.BinderC7046i
            if (r1 == 0) goto La
            z3.i r7 = (p509z3.BinderC7046i) r7
            Uf.E<android.os.Bundle> r7 = r7.f86752f
            return r7
        La:
            Uf.E$b r1 = Uf.E.f22670b
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r2 = 0
            r3 = r0
            r4 = r2
        L14:
            if (r3 == 0) goto L4e
            android.os.Parcel r3 = android.os.Parcel.obtain()
            android.os.Parcel r5 = android.os.Parcel.obtain()
            r3.writeInt(r4)     // Catch: java.lang.Throwable -> L36
            r7.transact(r0, r3, r5, r2)     // Catch: java.lang.Throwable -> L36 android.os.RemoteException -> L40
        L24:
            int r6 = r5.readInt()     // Catch: java.lang.Throwable -> L36
            if (r6 != r0) goto L38
            android.os.Bundle r6 = r5.readBundle()     // Catch: java.lang.Throwable -> L36
            r6.getClass()     // Catch: java.lang.Throwable -> L36
            r1.c(r6)     // Catch: java.lang.Throwable -> L36
            int r4 = r4 + r0
            goto L24
        L36:
            r7 = move-exception
            goto L47
        L38:
            r5.recycle()
            r3.recycle()
            r3 = r6
            goto L14
        L40:
            r7 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L36
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L36
            throw r0     // Catch: java.lang.Throwable -> L36
        L47:
            r5.recycle()
            r3.recycle()
            throw r7
        L4e:
            Uf.l0 r7 = r1.g()
            return r7
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
            r3 = this;
            r0 = 1
            if (r4 == r0) goto L8
            boolean r3 = super.onTransact(r4, r5, r6, r7)
            return r3
        L8:
            r4 = 0
            if (r6 != 0) goto Lc
            return r4
        Lc:
            Uf.E<android.os.Bundle> r3 = r3.f86752f
            int r7 = r3.size()
            int r5 = r5.readInt()
        L16:
            if (r5 >= r7) goto L2f
            int r1 = r6.dataSize()
            int r2 = p509z3.C7048k.f86764a
            if (r1 >= r2) goto L2f
            r6.writeInt(r0)
            java.lang.Object r1 = r3.get(r5)
            android.os.Bundle r1 = (android.os.Bundle) r1
            r6.writeBundle(r1)
            int r5 = r5 + 1
            goto L16
        L2f:
            if (r5 >= r7) goto L32
            r4 = 2
        L32:
            r6.writeInt(r4)
            return r0
    }
}
