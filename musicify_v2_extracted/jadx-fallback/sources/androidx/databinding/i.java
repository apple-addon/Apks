package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.i> CREATOR = null;
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30586a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.databinding.i> {
        @Override // android.os.Parcelable.Creator
        public final androidx.databinding.i createFromParcel(android.os.Parcel r2) {
                r1 = this;
                androidx.databinding.i r1 = new androidx.databinding.i
                int r2 = r2.readInt()
                r0 = 1
                if (r2 != r0) goto La
                goto Lb
            La:
                r0 = 0
            Lb:
                r1.<init>(r0)
                return r1
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.databinding.i[] newArray(int r1) {
                r0 = this;
                androidx.databinding.i[] r0 = new androidx.databinding.i[r1]
                return r0
        }
    }

    static {
            androidx.databinding.i$a r0 = new androidx.databinding.i$a
            r0.<init>()
            androidx.databinding.i.CREATOR = r0
            return
    }

    public i(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f30586a = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void k(boolean r2) {
            r1 = this;
            boolean r0 = r1.f30586a
            if (r2 == r0) goto L9
            r1.f30586a = r2
            r1.notifyChange()
        L9:
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            boolean r0 = r0.f30586a
            r1.writeInt(r0)
            return
    }
}
