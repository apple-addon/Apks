package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import ge.C18732b;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9982c extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final long f36530a;

    /* JADX INFO: renamed from: b */
    public final long f36531b;

    /* JADX INFO: renamed from: c */
    public final String f36532c;

    /* JADX INFO: renamed from: d */
    public final String f36533d;

    /* JADX INFO: renamed from: e */
    public final long f36534e;

    /* JADX INFO: renamed from: f */
    public static final C18732b f36529f = new C18732b("AdBreakStatus", null);
    public static final Parcelable.Creator<C9982c> CREATOR = new C9983c0();

    public C9982c(long j10, long j11, String str, String str2, long j12) {
        this.f36530a = j10;
        this.f36531b = j11;
        this.f36532c = str;
        this.f36533d = str2;
        this.f36534e = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9982c)) {
            return false;
        }
        C9982c c9982c = (C9982c) obj;
        return this.f36530a == c9982c.f36530a && this.f36531b == c9982c.f36531b && C18731a.m24853d(this.f36532c, c9982c.f36532c) && C18731a.m24853d(this.f36533d, c9982c.f36533d) && this.f36534e == c9982c.f36534e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f36530a), Long.valueOf(this.f36531b), this.f36532c, this.f36533d, Long.valueOf(this.f36534e)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f36530a);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f36531b);
        C17167h0.m21491s(parcel, 4, this.f36532c);
        C17167h0.m21491s(parcel, 5, this.f36533d);
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeLong(this.f36534e);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
