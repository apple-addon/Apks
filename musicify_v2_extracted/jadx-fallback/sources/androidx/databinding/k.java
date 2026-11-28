package androidx.databinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends androidx.databinding.b implements android.os.Parcelable, java.io.Serializable {
    public static final android.os.Parcelable.Creator<androidx.databinding.k> CREATOR = null;
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30588a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.databinding.k> {
        @Override // android.os.Parcelable.Creator
        public final androidx.databinding.k createFromParcel(android.os.Parcel r1) {
                r0 = this;
                androidx.databinding.k r0 = new androidx.databinding.k
                int r1 = r1.readInt()
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.databinding.k[] newArray(int r1) {
                r0 = this;
                androidx.databinding.k[] r0 = new androidx.databinding.k[r1]
                return r0
        }
    }

    static {
            androidx.databinding.k$a r0 = new androidx.databinding.k$a
            r0.<init>()
            androidx.databinding.k.CREATOR = r0
            return
    }

    public k(int r1) {
            r0 = this;
            r0.<init>()
            r0.f30588a = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r0 = r0.f30588a
            r1.writeInt(r0)
            return
    }
}
