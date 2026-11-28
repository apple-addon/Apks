package p146ge;

/* JADX INFO: renamed from: ge.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC5002k extends com.google.android.gms.internal.cast.I implements p146ge.l {
    public AbstractBinderC5002k() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.cast.internal.ICastDeviceControllerListener"
            r1.<init>(r0)
            return
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r5, android.os.Parcel r6, android.os.Parcel r7) throws android.os.RemoteException {
            r4 = this;
            r7 = 1
            r0 = 0
            switch(r5) {
                case 1: goto Ld4;
                case 2: goto Lb6;
                case 3: goto Lab;
                case 4: goto L99;
                case 5: goto L8a;
                case 6: goto L7b;
                case 7: goto L70;
                case 8: goto L65;
                case 9: goto L5a;
                case 10: goto L48;
                case 11: goto L3a;
                case 12: goto L2b;
                case 13: goto L1c;
                case 14: goto L11;
                case 15: goto L6;
                default: goto L5;
            }
        L5:
            return r0
        L6:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.p(r5)
            return r7
        L11:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.C0(r5)
            return r7
        L1c:
            android.os.Parcelable$Creator<ge.f> r5 = p146ge.C4997f.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.cast.C4369c0.a(r6, r5)
            ge.f r5 = (p146ge.C4997f) r5
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.t0(r5)
            return r7
        L2b:
            android.os.Parcelable$Creator<ge.c> r5 = p146ge.C4994c.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.cast.C4369c0.a(r6, r5)
            ge.c r5 = (p146ge.C4994c) r5
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.A0(r5)
            return r7
        L3a:
            r6.readString()
            long r0 = r6.readLong()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.D3(r0)
            return r7
        L48:
            r6.readString()
            long r0 = r6.readLong()
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.l3(r5, r0)
            return r7
        L5a:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.q(r5)
            return r7
        L65:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.z1(r5)
            return r7
        L70:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.N1(r5)
            return r7
        L7b:
            java.lang.String r5 = r6.readString()
            byte[] r0 = r6.createByteArray()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.T(r5, r0)
            return r7
        L8a:
            java.lang.String r5 = r6.readString()
            java.lang.String r0 = r6.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.m2(r5, r0)
            return r7
        L99:
            r6.readString()
            r6.readDouble()
            int r5 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.I0()
            return r7
        Lab:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.m(r5)
            return r7
        Lb6:
            android.os.Parcelable$Creator<be.d> r5 = p038be.C3115d.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.cast.C4369c0.a(r6, r5)
            be.d r5 = (p038be.C3115d) r5
            java.lang.String r1 = r6.readString()
            java.lang.String r2 = r6.readString()
            int r3 = r6.readInt()
            if (r3 == 0) goto Lcd
            r0 = r7
        Lcd:
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.Q1(r5, r1, r2, r0)
            return r7
        Ld4:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            r4.m0(r5)
            return r7
    }
}
