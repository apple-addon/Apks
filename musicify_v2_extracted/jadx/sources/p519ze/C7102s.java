package p519ze;

import F9.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.Q0;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5538m;

/* JADX INFO: renamed from: ze.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7102s extends p304oe.a {
    public static final Parcelable.Creator<C7102s> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f87501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f87502b;

    /* JADX INFO: renamed from: ze.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");

        public static final Parcelable.Creator<a> CREATOR = new S();
        private final String zzb;

        a(String str) {
            this.zzb = str;
        }

        public static a a(String str) throws b {
            for (a aVar : values()) {
                if (str.equals(aVar.zzb)) {
                    return aVar;
                }
            }
            throw new b(j.c("TokenBindingStatus ", str, " not supported"));
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.zzb;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.zzb);
        }
    }

    /* JADX INFO: renamed from: ze.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Exception {
    }

    static {
        new C7102s(a.SUPPORTED.toString(), null);
        new C7102s(a.NOT_SUPPORTED.toString(), null);
    }

    public C7102s(String str, String str2) {
        C5538m.h(str);
        try {
            this.f87501a = a.a(str);
            this.f87502b = str2;
        } catch (b e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7102s)) {
            return false;
        }
        C7102s c7102s = (C7102s) obj;
        return Q0.J(this.f87501a, c7102s.f87501a) && Q0.J(this.f87502b, c7102s.f87502b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87501a, this.f87502b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f87501a.toString());
        C4609h0.s(parcel, 3, this.f87502b);
        C4609h0.y(parcel, iX);
    }
}
