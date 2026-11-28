package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<p186ie.l> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Messenger f59807a;

    static {
            ie.j r0 = new ie.j
            r0.<init>()
            p186ie.l.CREATOR = r0
            return
    }

    public l(android.os.IBinder r2) {
            r1 = this;
            r1.<init>()
            android.os.Messenger r0 = new android.os.Messenger
            r0.<init>(r2)
            r1.f59807a = r0
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != 0) goto L3
            goto L1c
        L3:
            android.os.Messenger r0 = r0.f59807a     // Catch: java.lang.ClassCastException -> L1c
            r0.getClass()     // Catch: java.lang.ClassCastException -> L1c
            android.os.IBinder r0 = r0.getBinder()     // Catch: java.lang.ClassCastException -> L1c
            ie.l r1 = (p186ie.l) r1     // Catch: java.lang.ClassCastException -> L1c
            android.os.Messenger r1 = r1.f59807a     // Catch: java.lang.ClassCastException -> L1c
            r1.getClass()     // Catch: java.lang.ClassCastException -> L1c
            android.os.IBinder r1 = r1.getBinder()     // Catch: java.lang.ClassCastException -> L1c
            boolean r0 = r0.equals(r1)     // Catch: java.lang.ClassCastException -> L1c
            return r0
        L1c:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            android.os.Messenger r0 = r0.f59807a
            r0.getClass()
            android.os.IBinder r0 = r0.getBinder()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            android.os.Messenger r0 = r0.f59807a
            r0.getClass()
            android.os.IBinder r0 = r0.getBinder()
            r1.writeStrongBinder(r0)
            return
    }
}
