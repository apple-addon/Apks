package Ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends android.os.Binder implements android.os.IInterface {
    @Override // android.os.IInterface
    public android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public boolean onTransact(int r5, android.os.Parcel r6, android.os.Parcel r7, int r8) throws android.os.RemoteException {
            r4 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = 1
            if (r5 <= r0) goto Ld
            boolean r8 = super.onTransact(r5, r6, r7, r8)
            if (r8 == 0) goto L14
            return r1
        Ld:
            java.lang.String r8 = r4.getInterfaceDescriptor()
            r6.enforceInterface(r8)
        L14:
            Ae.b r4 = (Ae.b) r4
            if (r5 == r1) goto L87
            r8 = 2
            r0 = 0
            if (r5 == r8) goto L6b
            r8 = 3
            if (r5 == r8) goto L54
            r8 = 4
            if (r5 == r8) goto L3d
            r8 = 5
            if (r5 == r8) goto L26
            return r0
        L26:
            java.lang.String r5 = r6.readString()
            java.lang.String r8 = r6.readString()
            int r6 = r6.readInt()
            java.lang.String r4 = r4.getStringFlagValue(r5, r8, r6)
            r7.writeNoException()
            r7.writeString(r4)
            return r1
        L3d:
            java.lang.String r5 = r6.readString()
            long r2 = r6.readLong()
            int r6 = r6.readInt()
            long r4 = r4.getLongFlagValue(r5, r2, r6)
            r7.writeNoException()
            r7.writeLong(r4)
            return r1
        L54:
            java.lang.String r5 = r6.readString()
            int r8 = r6.readInt()
            int r6 = r6.readInt()
            int r4 = r4.getIntFlagValue(r5, r8, r6)
            r7.writeNoException()
            r7.writeInt(r4)
            return r1
        L6b:
            java.lang.String r5 = r6.readString()
            int r8 = Ke.b.f10980a
            int r8 = r6.readInt()
            if (r8 == 0) goto L78
            r0 = r1
        L78:
            int r6 = r6.readInt()
            boolean r4 = r4.getBooleanFlagValue(r5, r0, r6)
            r7.writeNoException()
            r7.writeInt(r4)
            return r1
        L87:
            android.os.IBinder r5 = r6.readStrongBinder()
            ve.a r5 = p441ve.a.AbstractBinderC0855a.A(r5)
            r4.init(r5)
            r7.writeNoException()
            return r1
    }
}
