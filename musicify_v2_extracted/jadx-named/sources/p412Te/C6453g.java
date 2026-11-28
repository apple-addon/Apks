package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import ke.InterfaceC19930k;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Te.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6453g extends AbstractC21206a implements InterfaceC19930k {
    public static final Parcelable.Creator<C6453g> CREATOR = new C6454h();

    /* JADX INFO: renamed from: a */
    public final ArrayList f21728a;

    /* JADX INFO: renamed from: b */
    public final String f21729b;

    public C6453g(String str, ArrayList arrayList) {
        this.f21728a = arrayList;
        this.f21729b = str;
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this.f21729b != null ? Status.f54256e : Status.f54260j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21492t(parcel, 1, this.f21728a);
        C17167h0.m21491s(parcel, 2, this.f21729b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
