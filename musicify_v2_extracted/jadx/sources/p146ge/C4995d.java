package p146ge;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: ge.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4995d extends a {
    public static final Parcelable.Creator<C4995d> CREATOR = new C4996e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f58779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58781h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f58782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f58783k;

    public C4995d(int i10, boolean z10, boolean z11, String str, String str2, String str3, String str4, String str5, boolean z12, boolean z13) {
        this.f58774a = i10;
        this.f58775b = z10;
        this.f58776c = z11;
        this.f58777d = str;
        this.f58778e = str2;
        this.f58779f = str3;
        this.f58780g = str4;
        this.f58781h = str5;
        this.f58782j = z12;
        this.f58783k = z13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4995d)) {
            return false;
        }
        C4995d c4995d = (C4995d) obj;
        return this.f58774a == c4995d.f58774a && this.f58775b == c4995d.f58775b && this.f58776c == c4995d.f58776c && TextUtils.equals(this.f58777d, c4995d.f58777d) && TextUtils.equals(this.f58778e, c4995d.f58778e) && TextUtils.equals(this.f58779f, c4995d.f58779f) && TextUtils.equals(this.f58780g, c4995d.f58780g) && TextUtils.equals(this.f58781h, c4995d.f58781h) && this.f58782j == c4995d.f58782j && this.f58783k == c4995d.f58783k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f58774a), Boolean.valueOf(this.f58775b), Boolean.valueOf(this.f58776c), this.f58777d, this.f58778e, this.f58779f, this.f58780g, this.f58781h, Boolean.valueOf(this.f58782j), Boolean.valueOf(this.f58783k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f58774a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f58775b ? 1 : 0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f58776c ? 1 : 0);
        C4609h0.s(parcel, 5, this.f58777d);
        C4609h0.s(parcel, 6, this.f58778e);
        C4609h0.s(parcel, 7, this.f58779f);
        C4609h0.s(parcel, 8, this.f58780g);
        C4609h0.s(parcel, 9, this.f58781h);
        C4609h0.w(parcel, 10, 4);
        parcel.writeInt(this.f58782j ? 1 : 0);
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(this.f58783k ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
