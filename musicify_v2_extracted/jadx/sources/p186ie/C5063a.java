package p186ie;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: ie.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5063a extends a {
    public static final Parcelable.Creator<C5063a> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f59787a;

    public C5063a(Intent intent) {
        this.f59787a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f59787a, i10);
        C4609h0.y(parcel, iX);
    }
}
