package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"RestrictedApi"})
public abstract class b implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Of.b> CREATOR = null;

    static {
            Of.d r0 = new Of.d
            r0.<init>()
            Of.b.CREATOR = r0
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract android.app.PendingIntent a();

    public abstract boolean b();

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            android.app.PendingIntent r3 = r1.a()
            r0 = 0
            r2.writeParcelable(r3, r0)
            boolean r1 = r1.b()
            r2.writeInt(r1)
            return
    }
}
