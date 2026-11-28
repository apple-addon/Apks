package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T extends com.google.android.gms.internal.measurement.V implements Re.U {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r10, android.os.Parcel r11, android.os.Parcel r12) throws android.os.RemoteException {
            r9 = this;
            r1 = 0
            r2 = 1
            r0 = 0
            switch(r10) {
                case 1: goto L35f;
                case 2: goto L343;
                case 3: goto L6;
                case 4: goto L32f;
                case 5: goto L306;
                case 6: goto L2f2;
                case 7: goto L279;
                case 8: goto L6;
                case 9: goto L25d;
                case 10: goto L240;
                case 11: goto L228;
                case 12: goto L20c;
                case 13: goto L1dc;
                case 14: goto L1b3;
                case 15: goto L18e;
                case 16: goto L16e;
                case 17: goto L152;
                case 18: goto L13e;
                case 19: goto L122;
                case 20: goto L10e;
                case 21: goto Led;
                case 22: goto L6;
                case 23: goto L6;
                case 24: goto Lcd;
                case 25: goto Lb9;
                case 26: goto La5;
                case 27: goto L91;
                case 28: goto L6;
                case 29: goto L5a;
                case 30: goto L3e;
                case 31: goto L7;
                default: goto L6;
            }
        L6:
            return r0
        L7:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            android.os.IBinder r3 = r11.readStrongBinder()
            if (r3 != 0) goto L1e
            goto L32
        L1e:
            java.lang.String r1 = "com.google.android.gms.measurement.internal.ITriggerUrisCallback"
            android.os.IInterface r4 = r3.queryLocalInterface(r1)
            boolean r5 = r4 instanceof Re.V
            if (r5 == 0) goto L2c
            r1 = r4
            Re.V r1 = (Re.V) r1
            goto L32
        L2c:
            Re.X r4 = new Re.X
            r4.<init>(r3, r1)
            r1 = r4
        L32:
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.y1(r10, r0, r1)
            r12.writeNoException()
            return r2
        L3e:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            android.os.Parcelable$Creator<Re.g> r0 = Re.C1916g.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.g r0 = (Re.C1916g) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.J(r10, r0)
            r12.writeNoException()
            return r2
        L5a:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            android.os.Parcelable$Creator<Re.U3> r0 = Re.U3.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.U3 r0 = (Re.U3) r0
            android.os.IBinder r3 = r11.readStrongBinder()
            if (r3 != 0) goto L71
            goto L85
        L71:
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IUploadBatchesCallback"
            android.os.IInterface r4 = r3.queryLocalInterface(r1)
            boolean r5 = r4 instanceof Re.InterfaceC1887a0
            if (r5 == 0) goto L7f
            r1 = r4
            Re.a0 r1 = (Re.InterfaceC1887a0) r1
            goto L85
        L7f:
            Re.c0 r4 = new Re.c0
            r4.<init>(r3, r1)
            r1 = r4
        L85:
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.G3(r10, r0, r1)
            r12.writeNoException()
            return r2
        L91:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.l0(r10)
            r12.writeNoException()
            return r2
        La5:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.k3(r10)
            r12.writeNoException()
            return r2
        Lb9:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.K2(r10)
            r12.writeNoException()
            return r2
        Lcd:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.util.List r9 = r9.C(r10, r0)
            r12.writeNoException()
            r12.writeTypedList(r9)
            return r2
        Led:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            Re.m r9 = r9.L0(r10)
            r12.writeNoException()
            if (r9 != 0) goto L107
            r12.writeInt(r0)
            return r2
        L107:
            r12.writeInt(r2)
            r9.writeToParcel(r12, r2)
            return r2
        L10e:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.r3(r10)
            r12.writeNoException()
            return r2
        L122:
            android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            android.os.Bundle r10 = (android.os.Bundle) r10
            android.os.Parcelable$Creator<Re.k4> r0 = Re.k4.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.k4 r0 = (Re.k4) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.mo6C(r0, r10)
            r12.writeNoException()
            return r2
        L13e:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.K3(r10)
            r12.writeNoException()
            return r2
        L152:
            java.lang.String r10 = r11.readString()
            java.lang.String r0 = r11.readString()
            java.lang.String r1 = r11.readString()
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.util.List r9 = r9.E0(r10, r0, r1)
            r12.writeNoException()
            r12.writeTypedList(r9)
            return r2
        L16e:
            java.lang.String r10 = r11.readString()
            java.lang.String r0 = r11.readString()
            android.os.Parcelable$Creator<Re.k4> r1 = Re.k4.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r11, r1)
            Re.k4 r1 = (Re.k4) r1
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.util.List r9 = r9.J3(r10, r0, r1)
            r12.writeNoException()
            r12.writeTypedList(r9)
            return r2
        L18e:
            java.lang.String r10 = r11.readString()
            java.lang.String r1 = r11.readString()
            java.lang.String r3 = r11.readString()
            java.lang.ClassLoader r4 = com.google.android.gms.internal.measurement.U.f53608a
            int r4 = r11.readInt()
            if (r4 == 0) goto L1a3
            r0 = r2
        L1a3:
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.util.List r9 = r9.b0(r10, r1, r3, r0)
            r12.writeNoException()
            r12.writeTypedList(r9)
            return r2
        L1b3:
            java.lang.String r10 = r11.readString()
            java.lang.String r1 = r11.readString()
            java.lang.ClassLoader r3 = com.google.android.gms.internal.measurement.U.f53608a
            int r3 = r11.readInt()
            if (r3 == 0) goto L1c4
            r0 = r2
        L1c4:
            android.os.Parcelable$Creator<Re.k4> r3 = Re.k4.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.measurement.U.a(r11, r3)
            Re.k4 r3 = (Re.k4) r3
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.util.List r9 = r9.E3(r10, r1, r0, r3)
            r12.writeNoException()
            r12.writeTypedList(r9)
            return r2
        L1dc:
            android.os.Parcelable$Creator<Re.i> r10 = Re.C1926i.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.i r10 = (Re.C1926i) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            p283ne.C5538m.h(r10)
            Re.i4 r11 = r10.f17868c
            p283ne.C5538m.h(r11)
            java.lang.String r11 = r10.f17866a
            p283ne.C5538m.e(r11)
            java.lang.String r11 = r10.f17866a
            r9.j1(r11, r2)
            Re.i r11 = new Re.i
            r11.<init>(r10)
            Re.g1 r10 = new Re.g1
            r10.<init>(r9, r11)
            r9.N3(r10)
            r12.writeNoException()
            return r2
        L20c:
            android.os.Parcelable$Creator<Re.i> r10 = Re.C1926i.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.i r10 = (Re.C1926i) r10
            android.os.Parcelable$Creator<Re.k4> r0 = Re.k4.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.k4 r0 = (Re.k4) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.o2(r10, r0)
            r12.writeNoException()
            return r2
        L228:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            java.lang.String r9 = r9.x0(r10)
            r12.writeNoException()
            r12.writeString(r9)
            return r2
        L240:
            long r4 = r11.readLong()
            java.lang.String r6 = r11.readString()
            java.lang.String r7 = r11.readString()
            java.lang.String r8 = r11.readString()
            com.google.android.gms.internal.measurement.U.d(r11)
            r3 = r9
            Re.V0 r3 = (Re.V0) r3
            r3.B0(r4, r6, r7, r8)
            r12.writeNoException()
            return r2
        L25d:
            android.os.Parcelable$Creator<Re.G> r10 = Re.G.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.G r10 = (Re.G) r10
            java.lang.String r0 = r11.readString()
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            byte[] r9 = r9.m3(r10, r0)
            r12.writeNoException()
            r12.writeByteArray(r9)
            return r2
        L279:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            int r3 = r11.readInt()
            if (r3 == 0) goto L288
            r0 = r2
        L288:
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.M3(r10)
            java.lang.String r10 = r10.f17942a
            p283ne.C5538m.h(r10)
            Re.c4 r11 = r9.f17654f
            Re.O0 r3 = r11.k()
            Re.c1 r4 = new Re.c1
            r4.<init>(r9, r10)
            Re.P0 r9 = r3.m(r4)
            java.lang.Object r9 = r9.get()     // Catch: java.lang.Throwable -> L2ce
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L2ce
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2ce
            int r4 = r9.size()     // Catch: java.lang.Throwable -> L2ce
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2ce
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L2ce
        L2b7:
            boolean r4 = r9.hasNext()     // Catch: java.lang.Throwable -> L2ce
            if (r4 == 0) goto L2da
            java.lang.Object r4 = r9.next()     // Catch: java.lang.Throwable -> L2ce
            Re.l4 r4 = (Re.l4) r4     // Catch: java.lang.Throwable -> L2ce
            if (r0 != 0) goto L2d1
            java.lang.String r5 = r4.f17983c     // Catch: java.lang.Throwable -> L2ce
            boolean r5 = Re.o4.m0(r5)     // Catch: java.lang.Throwable -> L2ce
            if (r5 != 0) goto L2b7
            goto L2d1
        L2ce:
            r0 = move-exception
            r9 = r0
            goto L2dc
        L2d1:
            Re.i4 r5 = new Re.i4     // Catch: java.lang.Throwable -> L2ce
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2ce
            r3.add(r5)     // Catch: java.lang.Throwable -> L2ce
            goto L2b7
        L2da:
            r1 = r3
            goto L2eb
        L2dc:
            Re.m0 r11 = r11.j()
            Re.n0 r10 = Re.C1947m0.m(r10)
            Re.o0 r11 = r11.f17991f
            java.lang.String r0 = "Failed to get user properties. appId"
            r11.c(r0, r10, r9)
        L2eb:
            r12.writeNoException()
            r12.writeTypedList(r1)
            return r2
        L2f2:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.V2(r10)
            r12.writeNoException()
            return r2
        L306:
            android.os.Parcelable$Creator<Re.G> r10 = Re.G.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.G r10 = (Re.G) r10
            java.lang.String r0 = r11.readString()
            r11.readString()
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            p283ne.C5538m.h(r10)
            p283ne.C5538m.e(r0)
            r9.j1(r0, r2)
            Re.r1 r11 = new Re.r1
            r11.<init>(r9, r10, r0)
            r9.N3(r11)
            r12.writeNoException()
            return r2
        L32f:
            android.os.Parcelable$Creator<Re.k4> r10 = Re.k4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.k4 r10 = (Re.k4) r10
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.Q(r10)
            r12.writeNoException()
            return r2
        L343:
            android.os.Parcelable$Creator<Re.i4> r10 = Re.i4.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.i4 r10 = (Re.i4) r10
            android.os.Parcelable$Creator<Re.k4> r0 = Re.k4.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.k4 r0 = (Re.k4) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.M0(r10, r0)
            r12.writeNoException()
            return r2
        L35f:
            android.os.Parcelable$Creator<Re.G> r10 = Re.G.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.measurement.U.a(r11, r10)
            Re.G r10 = (Re.G) r10
            android.os.Parcelable$Creator<Re.k4> r0 = Re.k4.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.U.a(r11, r0)
            Re.k4 r0 = (Re.k4) r0
            com.google.android.gms.internal.measurement.U.d(r11)
            Re.V0 r9 = (Re.V0) r9
            r9.C2(r10, r0)
            r12.writeNoException()
            return r2
    }
}
