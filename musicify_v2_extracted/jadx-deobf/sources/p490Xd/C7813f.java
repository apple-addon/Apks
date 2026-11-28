package p490Xd;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7813f extends AbstractC21206a {
    public static final Parcelable.Creator<C7813f> CREATOR = new C7825r();

    /* JADX INFO: renamed from: a */
    public final PendingIntent f26705a;

    public C7813f(PendingIntent pendingIntent) {
        C20856m.m27427h(pendingIntent);
        this.f26705a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7813f) {
            return C20854l.m27418a(this.f26705a, ((C7813f) obj).f26705a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26705a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f26705a, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
