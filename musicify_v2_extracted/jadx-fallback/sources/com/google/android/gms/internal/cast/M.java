package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class M extends com.google.android.gms.internal.cast.I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r7, android.os.Parcel r8, android.os.Parcel r9) throws android.os.RemoteException {
            r6 = this;
            java.lang.String r0 = "There is no default route.  The media router has not yet been fully initialized."
            r1 = 0
            r2 = 1
            r3 = 0
            switch(r7) {
                case 1: goto L273;
                case 2: goto L238;
                case 3: goto L201;
                case 4: goto L1d9;
                case 5: goto L196;
                case 6: goto L177;
                case 7: goto L14a;
                case 8: goto L10e;
                case 9: goto Lfa;
                case 10: goto Lf0;
                case 11: goto Lbb;
                case 12: goto L91;
                case 13: goto L7c;
                case 14: goto L9;
                default: goto L8;
            }
        L8:
            return r3
        L9:
            java.lang.String r7 = r8.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.b()
            N4.a r6 = N4.m.c()
            java.util.ArrayList r6 = r6.e()
            java.util.Iterator r6 = r6.iterator()
        L26:
            boolean r8 = r6.hasNext()
            ge.b r0 = com.google.android.gms.internal.cast.Z.f53037m
            if (r8 == 0) goto L5a
            java.lang.Object r8 = r6.next()
            N4.m$d r8 = (N4.m.d) r8
            java.lang.String r4 = r8.f12853c
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L26
            java.lang.Object[] r4 = new java.lang.Object[]{r8}
            java.lang.String r5 = "clean up the connectedGroupRoute = %s"
            r0.a(r5, r4)
            N4.m.b()
            N4.a r0 = N4.m.c()
            java.util.HashMap r0 = r0.f12727k
            java.lang.String r8 = r8.f12853c
            java.lang.Object r8 = r0.get(r8)
            N4.a$g r8 = (N4.a.g) r8
            if (r8 != 0) goto L59
            goto L26
        L59:
            throw r1
        L5a:
            N4.m$g r6 = N4.m.g()
            if (r6 == 0) goto L78
            boolean r8 = r6.f12858h
            if (r8 != 0) goto L78
            java.lang.String r8 = r6.f12853c
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L78
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "clean up the selected route = %s"
            r0.a(r7, r6)
            N4.m.m(r3)
        L78:
            r9.writeNoException()
            return r2
        L7c:
            int r7 = r8.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.m(r7)
            r9.writeNoException()
            return r2
        L91:
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.b()
            N4.a r6 = N4.m.c()
            N4.m$g r6 = r6.f12738x
            if (r6 == 0) goto Lb2
            N4.m$g r7 = N4.m.g()
            java.lang.String r7 = r7.f12853c
            java.lang.String r6 = r6.f12853c
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto Lb2
            r3 = r2
        Lb2:
            r9.writeNoException()
            int r6 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r9.writeInt(r3)
            return r2
        Lbb:
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            java.util.HashMap r7 = r6.f53040h
            java.util.Collection r8 = r7.values()
            java.util.Iterator r8 = r8.iterator()
        Lc7:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Le9
            java.lang.Object r0 = r8.next()
            java.util.Set r0 = (java.util.Set) r0
            java.util.Iterator r0 = r0.iterator()
        Ld7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc7
            java.lang.Object r1 = r0.next()
            N4.m$a r1 = (N4.m.a) r1
            N4.m r3 = r6.f53038f
            r3.j(r1)
            goto Ld7
        Le9:
            r7.clear()
            r9.writeNoException()
            return r2
        Lf0:
            r9.writeNoException()
            r6 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r9.writeInt(r6)
            return r2
        Lfa:
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m$g r6 = N4.m.g()
            java.lang.String r6 = r6.f12853c
            r9.writeNoException()
            r9.writeString(r6)
            return r2
        L10e:
            java.lang.String r7 = r8.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            java.util.ArrayList r6 = N4.m.f()
            java.util.Iterator r6 = r6.iterator()
        L124:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L13a
            java.lang.Object r8 = r6.next()
            N4.m$g r8 = (N4.m.g) r8
            java.lang.String r0 = r8.f12853c
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L124
            android.os.Bundle r1 = r8.f12868s
        L13a:
            r9.writeNoException()
            if (r1 != 0) goto L143
            r9.writeInt(r3)
            return r2
        L143:
            r9.writeInt(r2)
            r1.writeToParcel(r9, r2)
            return r2
        L14a:
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.b()
            N4.a r6 = N4.m.c()
            N4.m$g r6 = r6.w
            if (r6 == 0) goto L171
            N4.m$g r7 = N4.m.g()
            java.lang.String r7 = r7.f12853c
            java.lang.String r6 = r6.f12853c
            boolean r6 = r7.equals(r6)
            r9.writeNoException()
            int r7 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r9.writeInt(r6)
            return r2
        L171:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
            throw r6
        L177:
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.b()
            N4.a r6 = N4.m.c()
            N4.m$g r6 = r6.w
            if (r6 == 0) goto L190
            r6.l(r2)
            r9.writeNoException()
            return r2
        L190:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
            throw r6
        L196:
            java.lang.String r7 = r8.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            java.lang.Object[] r8 = new java.lang.Object[]{r7}
            ge.b r0 = com.google.android.gms.internal.cast.Z.f53037m
            java.lang.String r1 = "select route with routeId = %s"
            r0.a(r1, r8)
            N4.m r6 = r6.f53038f
            r6.getClass()
            java.util.ArrayList r6 = N4.m.f()
            java.util.Iterator r6 = r6.iterator()
        L1b7:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L1d5
            java.lang.Object r8 = r6.next()
            N4.m$g r8 = (N4.m.g) r8
            java.lang.String r1 = r8.f12853c
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L1b7
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "media route is found and selected"
            r0.a(r7, r6)
            r8.l(r2)
        L1d5:
            r9.writeNoException()
            return r2
        L1d9:
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.cast.C4369c0.a(r8, r7)
            android.os.Bundle r7 = (android.os.Bundle) r7
            int r0 = r8.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.l r7 = N4.l.b(r7)
            if (r7 != 0) goto L1f1
            goto L1fa
        L1f1:
            N4.m r6 = r6.f53038f
            r6.getClass()
            boolean r3 = N4.m.i(r7, r0)
        L1fa:
            r9.writeNoException()
            r9.writeInt(r3)
            return r2
        L201:
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.cast.C4369c0.a(r8, r7)
            android.os.Bundle r7 = (android.os.Bundle) r7
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.l r7 = N4.l.b(r7)
            if (r7 != 0) goto L215
            goto L234
        L215:
            android.os.Looper r8 = android.os.Looper.myLooper()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            if (r8 != r0) goto L223
            r6.N3(r7)
            goto L234
        L223:
            com.google.android.gms.internal.cast.s0 r8 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r8.<init>(r0)
            Ve.y r0 = new Ve.y
            r0.<init>(r6, r7)
            r8.post(r0)
        L234:
            r9.writeNoException()
            return r2
        L238:
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.cast.C4369c0.a(r8, r7)
            android.os.Bundle r7 = (android.os.Bundle) r7
            int r0 = r8.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.l r7 = N4.l.b(r7)
            if (r7 != 0) goto L250
            goto L26f
        L250:
            android.os.Looper r8 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r8 != r1) goto L25e
            r6.M3(r7, r0)
            goto L26f
        L25e:
            com.google.android.gms.internal.cast.s0 r8 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r8.<init>(r1)
            com.google.android.gms.internal.cast.Y r1 = new com.google.android.gms.internal.cast.Y
            r1.<init>(r6, r7, r0)
            r8.post(r1)
        L26f:
            r9.writeNoException()
            return r2
        L273:
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.cast.C4369c0.a(r8, r7)
            android.os.Bundle r7 = (android.os.Bundle) r7
            android.os.IBinder r0 = r8.readStrongBinder()
            if (r0 != 0) goto L282
            goto L296
        L282:
            java.lang.String r1 = "com.google.android.gms.cast.framework.internal.IMediaRouterCallback"
            android.os.IInterface r3 = r0.queryLocalInterface(r1)
            boolean r4 = r3 instanceof com.google.android.gms.internal.cast.O
            if (r4 == 0) goto L290
            r1 = r3
            com.google.android.gms.internal.cast.O r1 = (com.google.android.gms.internal.cast.O) r1
            goto L296
        L290:
            com.google.android.gms.internal.cast.N r3 = new com.google.android.gms.internal.cast.N
            r3.<init>(r0, r1)
            r1 = r3
        L296:
            com.google.android.gms.internal.cast.C4369c0.d(r8)
            com.google.android.gms.internal.cast.Z r6 = (com.google.android.gms.internal.cast.Z) r6
            N4.l r7 = N4.l.b(r7)
            if (r7 != 0) goto L2a2
            goto L2c2
        L2a2:
            java.util.HashMap r8 = r6.f53040h
            boolean r0 = r8.containsKey(r7)
            if (r0 != 0) goto L2b2
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r8.put(r7, r0)
        L2b2:
            java.lang.Object r7 = r8.get(r7)
            java.util.Set r7 = (java.util.Set) r7
            com.google.android.gms.internal.cast.P r8 = new com.google.android.gms.internal.cast.P
            com.google.android.gms.internal.cast.d0 r0 = r6.f53041i
            r8.<init>(r1, r6, r0)
            r7.add(r8)
        L2c2:
            r9.writeNoException()
            return r2
    }
}
