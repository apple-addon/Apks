package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.datepicker.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17610v implements Comparable<C17610v>, Parcelable {
    public static final Parcelable.Creator<C17610v> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final Calendar f56189a;

    /* JADX INFO: renamed from: b */
    public final int f56190b;

    /* JADX INFO: renamed from: c */
    public final int f56191c;

    /* JADX INFO: renamed from: d */
    public final int f56192d;

    /* JADX INFO: renamed from: e */
    public final int f56193e;

    /* JADX INFO: renamed from: f */
    public final long f56194f;

    /* JADX INFO: renamed from: g */
    public String f56195g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C17610v> {
        @Override // android.os.Parcelable.Creator
        public final C17610v createFromParcel(Parcel parcel) {
            return C17610v.m22386a(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C17610v[] newArray(int i10) {
            return new C17610v[i10];
        }
    }

    public C17610v(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM22360c = C17586E.m22360c(calendar);
        this.f56189a = calendarM22360c;
        this.f56190b = calendarM22360c.get(2);
        this.f56191c = calendarM22360c.get(1);
        this.f56192d = calendarM22360c.getMaximum(7);
        this.f56193e = calendarM22360c.getActualMaximum(5);
        this.f56194f = calendarM22360c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: a */
    public static C17610v m22386a(int i10, int i11) {
        Calendar calendarM22362e = C17586E.m22362e(null);
        calendarM22362e.set(1, i10);
        calendarM22362e.set(2, i11);
        return new C17610v(calendarM22362e);
    }

    /* JADX INFO: renamed from: n */
    public static C17610v m22387n(long j10) {
        Calendar calendarM22362e = C17586E.m22362e(null);
        calendarM22362e.setTimeInMillis(j10);
        return new C17610v(calendarM22362e);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C17610v c17610v) {
        return this.f56189a.compareTo(c17610v.f56189a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17610v)) {
            return false;
        }
        C17610v c17610v = (C17610v) obj;
        return this.f56190b == c17610v.f56190b && this.f56191c == c17610v.f56191c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f56190b), Integer.valueOf(this.f56191c)});
    }

    /* JADX INFO: renamed from: o */
    public final String m22388o() {
        if (this.f56195g == null) {
            this.f56195g = C17586E.m22359b("yMMMM", Locale.getDefault()).format(new Date(this.f56189a.getTimeInMillis()));
        }
        return this.f56195g;
    }

    /* JADX INFO: renamed from: p */
    public final int m22389p(C17610v c17610v) {
        if (!(this.f56189a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (c17610v.f56190b - this.f56190b) + ((c17610v.f56191c - this.f56191c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f56191c);
        parcel.writeInt(this.f56190b);
    }
}
