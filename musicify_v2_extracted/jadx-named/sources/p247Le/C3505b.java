package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C17167h0;
import ke.InterfaceC19930k;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Le.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3505b extends AbstractC21206a implements InterfaceC19930k {
    public static final Parcelable.Creator<C3505b> CREATOR;

    /* JADX INFO: renamed from: a */
    public final Status f11830a;

    static {
        new C3505b(Status.f54256e);
        CREATOR = new C3506c();
    }

    public C3505b(Status status) {
        this.f11830a = status;
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this.f11830a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f11830a, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
