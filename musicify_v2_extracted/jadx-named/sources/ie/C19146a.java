package ie;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ie.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19146a extends AbstractC21206a {
    public static final Parcelable.Creator<C19146a> CREATOR = new C19149d();

    /* JADX INFO: renamed from: a */
    public final Intent f61355a;

    public C19146a(Intent intent) {
        this.f61355a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f61355a, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
