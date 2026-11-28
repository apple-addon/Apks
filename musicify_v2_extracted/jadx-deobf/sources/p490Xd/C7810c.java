package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7810c extends AbstractC21206a {
    public static final Parcelable.Creator<C7810c> CREATOR = new C7818k();

    /* JADX INFO: renamed from: a */
    public final int f26695a;

    public C7810c(int i10) {
        this.f26695a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7810c) {
            return C20854l.m27418a(Integer.valueOf(this.f26695a), Integer.valueOf(((C7810c) obj).f26695a));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f26695a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f26695a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
