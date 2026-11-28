package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: renamed from: androidx.databinding.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8882k extends AbstractC8873b implements Parcelable, Serializable {
    public static final Parcelable.Creator<C8882k> CREATOR = new a();
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public int f31042a;

    /* JADX INFO: renamed from: androidx.databinding.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C8882k> {
        @Override // android.os.Parcelable.Creator
        public final C8882k createFromParcel(Parcel parcel) {
            return new C8882k(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C8882k[] newArray(int i10) {
            return new C8882k[i10];
        }
    }

    public C8882k(int i10) {
        this.f31042a = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31042a);
    }
}
