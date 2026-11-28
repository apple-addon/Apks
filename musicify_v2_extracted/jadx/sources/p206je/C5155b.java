package p206je;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: je.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5155b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f61142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f61144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C5155b f61139f = new C5155b(0, null, null);
    public static final Parcelable.Creator<C5155b> CREATOR = new m();

    public C5155b(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f61140a = i10;
        this.f61141b = i11;
        this.f61142c = pendingIntent;
        this.f61143d = str;
        this.f61144e = num;
    }

    public static String b0(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i10);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public final boolean a0() {
        return this.f61141b == 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5155b)) {
            return false;
        }
        C5155b c5155b = (C5155b) obj;
        return this.f61141b == c5155b.f61141b && C5537l.a(this.f61142c, c5155b.f61142c) && C5537l.a(this.f61143d, c5155b.f61143d) && C5537l.a(this.f61144e, c5155b.f61144e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f61141b), this.f61142c, this.f61143d, this.f61144e});
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        aVar.a(b0(this.f61141b), AMSException.ErrorStatusCode);
        aVar.a(this.f61142c, "resolution");
        aVar.a(this.f61143d, "message");
        aVar.a(this.f61144e, "clientMethodKey");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f61140a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f61141b);
        C4609h0.r(parcel, 3, this.f61142c, i10);
        C4609h0.s(parcel, 4, this.f61143d);
        C4609h0.p(parcel, 5, this.f61144e);
        C4609h0.y(parcel, iX);
    }

    public C5155b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }
}
