package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4847e implements C4843a.c {
    public static final Parcelable.Creator<C4847e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f54660a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C4847e> {
        @Override // android.os.Parcelable.Creator
        public final C4847e createFromParcel(Parcel parcel) {
            return new C4847e(parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final C4847e[] newArray(int i10) {
            return new C4847e[i10];
        }
    }

    public C4847e(long j10) {
        this.f54660a = j10;
    }

    @Override // com.google.android.material.datepicker.C4843a.c
    public final boolean H(long j10) {
        return j10 >= this.f54660a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4847e) && this.f54660a == ((C4847e) obj).f54660a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f54660a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f54660a);
    }
}
