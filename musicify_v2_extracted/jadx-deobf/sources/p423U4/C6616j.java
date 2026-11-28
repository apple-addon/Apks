package p423U4;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;

/* JADX INFO: renamed from: U4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C6616j implements Parcelable {
    public static final Parcelable.Creator<C6616j> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final int f22365a;

    /* JADX INFO: renamed from: U4.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Parcelable.Creator<C6616j> {
        @Override // android.os.Parcelable.Creator
        public final C6616j createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new C6616j(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C6616j[] newArray(int i10) {
            return new C6616j[i10];
        }
    }

    public C6616j(int i10) {
        this.f22365a = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6616j) && this.f22365a == ((C6616j) obj).f22365a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22365a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("PagingPlaceholderKey(index="), this.f22365a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        C19981l.m26525g(parcel, "parcel");
        parcel.writeInt(this.f22365a);
    }
}
