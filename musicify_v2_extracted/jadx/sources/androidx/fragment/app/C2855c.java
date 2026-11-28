package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C2855c implements Parcelable {
    public static final Parcelable.Creator<C2855c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f31045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31046b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C2855c> {
        @Override // android.os.Parcelable.Creator
        public final C2855c createFromParcel(Parcel parcel) {
            return new C2855c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C2855c[] newArray(int i10) {
            return new C2855c[i10];
        }
    }

    public C2855c(ArrayList arrayList, ArrayList arrayList2) {
        this.f31045a = arrayList;
        this.f31046b = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f31045a);
        parcel.writeTypedList(this.f31046b);
    }

    public C2855c(Parcel parcel) {
        this.f31045a = parcel.createStringArrayList();
        this.f31046b = parcel.createTypedArrayList(C2854b.CREATOR);
    }
}
