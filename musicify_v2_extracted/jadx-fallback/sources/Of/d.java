package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r2) {
            r1 = this;
            java.lang.Class<Of.b> r1 = Of.b.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r2.readParcelable(r1)
            android.app.PendingIntent r1 = (android.app.PendingIntent) r1
            int r2 = r2.readInt()
            if (r2 == 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            Of.c r0 = new Of.c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            Of.b[] r0 = new Of.b[r1]
            return r0
    }
}
