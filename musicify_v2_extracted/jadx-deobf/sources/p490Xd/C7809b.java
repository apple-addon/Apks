package p490Xd;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7809b extends AbstractC21206a {
    public static final Parcelable.Creator<C7809b> CREATOR = new C7816i();

    /* JADX INFO: renamed from: a */
    public final PendingIntent f26694a;

    public C7809b(PendingIntent pendingIntent) {
        C20856m.m27427h(pendingIntent);
        this.f26694a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f26694a, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
