package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.C12947Q0;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20856m;
import p118F9.C1364j;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25897s extends AbstractC21206a {
    public static final Parcelable.Creator<C25897s> CREATOR = new C25863T();

    /* JADX INFO: renamed from: a */
    public final a f89452a;

    /* JADX INFO: renamed from: b */
    public final String f89453b;

    /* JADX INFO: renamed from: ze.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a implements Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");

        public static final Parcelable.Creator<a> CREATOR = new C25862S();
        private final String zzb;

        a(String str) {
            this.zzb = str;
        }

        /* JADX INFO: renamed from: a */
        public static a m32253a(String str) throws b {
            for (a aVar : values()) {
                if (str.equals(aVar.zzb)) {
                    return aVar;
                }
            }
            throw new b(C1364j.m2297c("TokenBindingStatus ", str, " not supported"));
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
        new C25897s(a.SUPPORTED.toString(), null);
        new C25897s(a.NOT_SUPPORTED.toString(), null);
    }

    public C25897s(String str, String str2) {
        C20856m.m27427h(str);
        try {
            this.f89452a = a.m32253a(str);
            this.f89453b = str2;
        } catch (b e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25897s)) {
            return false;
        }
        C25897s c25897s = (C25897s) obj;
        return C12947Q0.m16672J(this.f89452a, c25897s.f89452a) && C12947Q0.m16672J(this.f89453b, c25897s.f89453b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89452a, this.f89453b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f89452a.toString());
        C17167h0.m21491s(parcel, 3, this.f89453b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
