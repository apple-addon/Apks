package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4843a implements Parcelable {
    public static final Parcelable.Creator<C4843a> CREATOR = new C0635a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f54636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f54637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f54638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f54639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f54641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f54642g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0635a implements Parcelable.Creator<C4843a> {
        @Override // android.os.Parcelable.Creator
        public final C4843a createFromParcel(Parcel parcel) {
            return new C4843a((v) parcel.readParcelable(v.class.getClassLoader()), (v) parcel.readParcelable(v.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (v) parcel.readParcelable(v.class.getClassLoader()), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C4843a[] newArray(int i10) {
            return new C4843a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f54643c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f54644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f54645b;

        static {
            E.a(v.a(1900, 0).f54737f);
            E.a(v.a(2100, 11).f54737f);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends Parcelable {
        boolean H(long j10);
    }

    public C4843a(v vVar, v vVar2, c cVar, v vVar3, int i10) {
        Objects.requireNonNull(vVar, "start cannot be null");
        Objects.requireNonNull(vVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f54636a = vVar;
        this.f54637b = vVar2;
        this.f54639d = vVar3;
        this.f54640e = i10;
        this.f54638c = cVar;
        if (vVar3 != null && vVar.f54732a.compareTo(vVar3.f54732a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (vVar3 != null && vVar3.f54732a.compareTo(vVar2.f54732a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > E.e(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f54642g = vVar.p(vVar2) + 1;
        this.f54641f = (vVar2.f54734c - vVar.f54734c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4843a)) {
            return false;
        }
        C4843a c4843a = (C4843a) obj;
        return this.f54636a.equals(c4843a.f54636a) && this.f54637b.equals(c4843a.f54637b) && Objects.equals(this.f54639d, c4843a.f54639d) && this.f54640e == c4843a.f54640e && this.f54638c.equals(c4843a.f54638c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f54636a, this.f54637b, this.f54639d, Integer.valueOf(this.f54640e), this.f54638c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f54636a, 0);
        parcel.writeParcelable(this.f54637b, 0);
        parcel.writeParcelable(this.f54639d, 0);
        parcel.writeParcelable(this.f54638c, 0);
        parcel.writeInt(this.f54640e);
    }
}
