package p132G2;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: G2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public abstract class AbstractC1485a implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f4562a;

    /* JADX INFO: renamed from: b */
    public static final a f4561b = new a();
    public static final Parcelable.Creator<AbstractC1485a> CREATOR = new b();

    /* JADX INFO: renamed from: G2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC1485a {
    }

    public AbstractC1485a() {
        this.f4562a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f4562a, i10);
    }

    /* JADX INFO: renamed from: G2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Parcelable.ClassLoaderCreator<AbstractC1485a> {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            if (parcel.readParcelable(null) == null) {
                return AbstractC1485a.f4561b;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new AbstractC1485a[i10];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final AbstractC1485a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC1485a.f4561b;
            }
            throw new IllegalStateException("superState must be null");
        }
    }

    public AbstractC1485a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f4562a = parcelable == f4561b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC1485a(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f4562a = parcelable == null ? f4561b : parcelable;
    }
}
