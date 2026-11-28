package p038be;

import J3.C1340h;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3119h extends a {
    public static final Parcelable.Creator<C3119h> CREATOR = new S();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3118g f36000d;

    public C3119h() {
        Locale locale = Locale.getDefault();
        Pattern pattern = C4992a.f58768a;
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb2.append('-');
            sb2.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb2.append('-');
            sb2.append(variant);
        }
        this(false, sb2.toString(), false, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3119h)) {
            return false;
        }
        C3119h c3119h = (C3119h) obj;
        return this.f35997a == c3119h.f35997a && C4992a.d(this.f35998b, c3119h.f35998b) && this.f35999c == c3119h.f35999c && C4992a.d(this.f36000d, c3119h.f36000d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f35997a), this.f35998b, Boolean.valueOf(this.f35999c), this.f36000d});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LaunchOptions(relaunchIfRunning=");
        sb2.append(this.f35997a);
        sb2.append(", language=");
        sb2.append(this.f35998b);
        sb2.append(", androidReceiverCompatible: ");
        return C1340h.b(sb2, this.f35999c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f35997a ? 1 : 0);
        C4609h0.s(parcel, 3, this.f35998b);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f35999c ? 1 : 0);
        C4609h0.r(parcel, 5, this.f36000d, i10);
        C4609h0.y(parcel, iX);
    }

    public C3119h(boolean z10, String str, boolean z11, C3118g c3118g) {
        this.f35997a = z10;
        this.f35998b = str;
        this.f35999c = z11;
        this.f36000d = c3118g;
    }
}
