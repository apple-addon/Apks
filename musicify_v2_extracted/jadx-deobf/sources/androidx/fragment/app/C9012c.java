package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C9012c implements Parcelable {
    public static final Parcelable.Creator<C9012c> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final ArrayList f31507a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f31508b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C9012c> {
        @Override // android.os.Parcelable.Creator
        public final C9012c createFromParcel(Parcel parcel) {
            return new C9012c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C9012c[] newArray(int i10) {
            return new C9012c[i10];
        }
    }

    public C9012c(ArrayList arrayList, ArrayList arrayList2) {
        this.f31507a = arrayList;
        this.f31508b = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f31507a);
        parcel.writeTypedList(this.f31508b);
    }

    public C9012c(Parcel parcel) {
        this.f31507a = parcel.createStringArrayList();
        this.f31508b = parcel.createTypedArrayList(C9010b.CREATOR);
    }
}
