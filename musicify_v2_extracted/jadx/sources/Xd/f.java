package Xd;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class f extends p304oe.a {
    public static final Parcelable.Creator<f> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f26352a;

    public f(PendingIntent pendingIntent) {
        C5538m.h(pendingIntent);
        this.f26352a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return C5537l.a(this.f26352a, ((f) obj).f26352a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26352a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f26352a, i10);
        C4609h0.y(parcel, iX);
    }
}
