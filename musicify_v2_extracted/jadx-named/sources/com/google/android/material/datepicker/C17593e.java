package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17593e implements C17589a.c {
    public static final Parcelable.Creator<C17593e> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final long f56115a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C17593e> {
        @Override // android.os.Parcelable.Creator
        public final C17593e createFromParcel(Parcel parcel) {
            return new C17593e(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final C17593e[] newArray(int i10) {
            return new C17593e[i10];
        }
    }

    public C17593e(long j10) {
        this.f56115a = j10;
    }

    @Override // com.google.android.material.datepicker.C17589a.c
    /* JADX INFO: renamed from: H */
    public final boolean mo22365H(long j10) {
        return j10 >= this.f56115a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C17593e) && this.f56115a == ((C17593e) obj).f56115a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f56115a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f56115a);
    }
}
