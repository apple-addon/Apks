package je;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: je.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19512b extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final int f62729a;

    /* JADX INFO: renamed from: b */
    public final int f62730b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f62731c;

    /* JADX INFO: renamed from: d */
    public final String f62732d;

    /* JADX INFO: renamed from: e */
    public final Integer f62733e;

    /* JADX INFO: renamed from: f */
    public static final C19512b f62728f = new C19512b(0, null, null);
    public static final Parcelable.Creator<C19512b> CREATOR = new C19523m();

    public C19512b(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f62729a = i10;
        this.f62730b = i11;
        this.f62731c = pendingIntent;
        this.f62732d = str;
        this.f62733e = num;
    }

    /* JADX INFO: renamed from: b0 */
    public static String m25881b0(int i10) {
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

    /* JADX INFO: renamed from: a0 */
    public final boolean m25882a0() {
        return this.f62730b == 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C19512b)) {
            return false;
        }
        C19512b c19512b = (C19512b) obj;
        return this.f62730b == c19512b.f62730b && C20854l.m27418a(this.f62731c, c19512b.f62731c) && C20854l.m27418a(this.f62732d, c19512b.f62732d) && C20854l.m27418a(this.f62733e, c19512b.f62733e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f62730b), this.f62731c, this.f62732d, this.f62733e});
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        aVar.m27419a(m25881b0(this.f62730b), AMSException.ErrorStatusCode);
        aVar.m27419a(this.f62731c, "resolution");
        aVar.m27419a(this.f62732d, "message");
        aVar.m27419a(this.f62733e, "clientMethodKey");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f62729a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f62730b);
        C17167h0.m21490r(parcel, 3, this.f62731c, i10);
        C17167h0.m21491s(parcel, 4, this.f62732d);
        C17167h0.m21488p(parcel, 5, this.f62733e);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C19512b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }
}
