package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: renamed from: androidx.databinding.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8880i extends AbstractC8873b implements Parcelable, Serializable {
    public static final Parcelable.Creator<C8880i> CREATOR = new a();
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public boolean f31040a;

    /* JADX INFO: renamed from: androidx.databinding.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C8880i> {
        @Override // android.os.Parcelable.Creator
        public final C8880i createFromParcel(Parcel parcel) {
            return new C8880i(parcel.readInt() == 1);
        }

        @Override // android.os.Parcelable.Creator
        public final C8880i[] newArray(int i10) {
            return new C8880i[i10];
        }
    }

    public C8880i(boolean z10) {
        this.f31040a = z10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m11717k(boolean z10) {
        if (z10 != this.f31040a) {
            this.f31040a = z10;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31040a ? 1 : 0);
    }
}
