package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17589a implements Parcelable {
    public static final Parcelable.Creator<C17589a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final C17610v f56091a;

    /* JADX INFO: renamed from: b */
    public final C17610v f56092b;

    /* JADX INFO: renamed from: c */
    public final c f56093c;

    /* JADX INFO: renamed from: d */
    public final C17610v f56094d;

    /* JADX INFO: renamed from: e */
    public final int f56095e;

    /* JADX INFO: renamed from: f */
    public final int f56096f;

    /* JADX INFO: renamed from: g */
    public final int f56097g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C17589a> {
        @Override // android.os.Parcelable.Creator
        public final C17589a createFromParcel(Parcel parcel) {
            return new C17589a((C17610v) parcel.readParcelable(C17610v.class.getClassLoader()), (C17610v) parcel.readParcelable(C17610v.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (C17610v) parcel.readParcelable(C17610v.class.getClassLoader()), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final C17589a[] newArray(int i10) {
            return new C17589a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int f56098c = 0;

        /* JADX INFO: renamed from: a */
        public Long f56099a;

        /* JADX INFO: renamed from: b */
        public c f56100b;

        static {
            C17586E.m22358a(C17610v.m22386a(1900, 0).f56194f);
            C17586E.m22358a(C17610v.m22386a(2100, 11).f56194f);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends Parcelable {
        /* JADX INFO: renamed from: H */
        boolean mo22365H(long j10);
    }

    public C17589a(C17610v c17610v, C17610v c17610v2, c cVar, C17610v c17610v3, int i10) {
        Objects.requireNonNull(c17610v, "start cannot be null");
        Objects.requireNonNull(c17610v2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f56091a = c17610v;
        this.f56092b = c17610v2;
        this.f56094d = c17610v3;
        this.f56095e = i10;
        this.f56093c = cVar;
        if (c17610v3 != null && c17610v.f56189a.compareTo(c17610v3.f56189a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c17610v3 != null && c17610v3.f56189a.compareTo(c17610v2.f56189a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > C17586E.m22362e(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f56097g = c17610v.m22389p(c17610v2) + 1;
        this.f56096f = (c17610v2.f56191c - c17610v.f56191c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17589a)) {
            return false;
        }
        C17589a c17589a = (C17589a) obj;
        return this.f56091a.equals(c17589a.f56091a) && this.f56092b.equals(c17589a.f56092b) && Objects.equals(this.f56094d, c17589a.f56094d) && this.f56095e == c17589a.f56095e && this.f56093c.equals(c17589a.f56093c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f56091a, this.f56092b, this.f56094d, Integer.valueOf(this.f56095e), this.f56093c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f56091a, 0);
        parcel.writeParcelable(this.f56092b, 0);
        parcel.writeParcelable(this.f56094d, 0);
        parcel.writeParcelable(this.f56093c, 0);
        parcel.writeInt(this.f56095e);
    }
}
