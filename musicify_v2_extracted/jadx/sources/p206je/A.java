package p206je;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;
import p441ve.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends a {
    public static final Parcelable.Creator<A> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f61120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61123g;

    public A(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.f61117a = str;
        this.f61118b = z10;
        this.f61119c = z11;
        this.f61120d = (Context) b.j1(p441ve.a.AbstractBinderC0855a.A(iBinder));
        this.f61121e = z12;
        this.f61122f = z13;
        this.f61123g = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f61117a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f61118b ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f61119c ? 1 : 0);
        C4609h0.m(parcel, 4, new b(this.f61120d));
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f61121e ? 1 : 0);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f61122f ? 1 : 0);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f61123g ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
