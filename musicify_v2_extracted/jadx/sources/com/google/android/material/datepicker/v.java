package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Comparable<v>, Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f54732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f54737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f54738g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<v> {
        @Override // android.os.Parcelable.Creator
        public final v createFromParcel(Parcel parcel) {
            return v.a(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final v[] newArray(int i10) {
            return new v[i10];
        }
    }

    public v(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = E.c(calendar);
        this.f54732a = calendarC;
        this.f54733b = calendarC.get(2);
        this.f54734c = calendarC.get(1);
        this.f54735d = calendarC.getMaximum(7);
        this.f54736e = calendarC.getActualMaximum(5);
        this.f54737f = calendarC.getTimeInMillis();
    }

    public static v a(int i10, int i11) {
        Calendar calendarE = E.e(null);
        calendarE.set(1, i10);
        calendarE.set(2, i11);
        return new v(calendarE);
    }

    public static v n(long j10) {
        Calendar calendarE = E.e(null);
        calendarE.setTimeInMillis(j10);
        return new v(calendarE);
    }

    @Override // java.lang.Comparable
    public final int compareTo(v vVar) {
        return this.f54732a.compareTo(vVar.f54732a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f54733b == vVar.f54733b && this.f54734c == vVar.f54734c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f54733b), Integer.valueOf(this.f54734c)});
    }

    public final String o() {
        if (this.f54738g == null) {
            this.f54738g = E.b("yMMMM", Locale.getDefault()).format(new Date(this.f54732a.getTimeInMillis()));
        }
        return this.f54738g;
    }

    public final int p(v vVar) {
        if (!(this.f54732a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (vVar.f54733b - this.f54733b) + ((vVar.f54734c - this.f54734c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f54734c);
        parcel.writeInt(this.f54733b);
    }
}
