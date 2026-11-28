package J4;

import android.os.Bundle;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f9012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f9013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f9014f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f9017c;

    static {
        int i10 = C3.d0.f1720a;
        f9012d = Integer.toString(0, 36);
        f9013e = Integer.toString(1, 36);
        f9014f = Integer.toString(2, 36);
    }

    public t4(int i10) {
        this("no error message provided", i10, Bundle.EMPTY);
    }

    public static t4 a(Bundle bundle) {
        int i10 = bundle.getInt(f9012d, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        String string = bundle.getString(f9013e, "");
        Bundle bundleN = C3.d0.n(bundle.getBundle(f9014f));
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        return new t4(string, i10, bundleN);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9012d, this.f9015a);
        bundle.putString(f9013e, this.f9016b);
        Bundle bundle2 = this.f9017c;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f9014f, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) obj;
        return this.f9015a == t4Var.f9015a && Objects.equals(this.f9016b, t4Var.f9016b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9015a), this.f9016b);
    }

    public t4(String str, int i10, Bundle bundle) {
        boolean z10 = true;
        if (i10 >= 0 && i10 != 1) {
            z10 = false;
        }
        F3.m.n(z10);
        this.f9015a = i10;
        this.f9016b = str;
        this.f9017c = bundle;
    }
}
