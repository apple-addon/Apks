package p412Te;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20810D;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Te.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6455i extends AbstractC21206a {
    public static final Parcelable.Creator<C6455i> CREATOR = new C6456j();

    /* JADX INFO: renamed from: a */
    public final int f21730a;

    /* JADX INFO: renamed from: b */
    public final C20810D f21731b;

    public C6455i(int i10, C20810D c20810d) {
        this.f21730a = i10;
        this.f21731b = c20810d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f21730a);
        C17167h0.m21490r(parcel, 2, this.f21731b, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
