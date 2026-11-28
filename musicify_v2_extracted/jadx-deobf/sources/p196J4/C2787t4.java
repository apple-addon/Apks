package p196J4;

import android.os.Bundle;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: J4.t4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2787t4 {

    /* JADX INFO: renamed from: d */
    public static final String f9120d;

    /* JADX INFO: renamed from: e */
    public static final String f9121e;

    /* JADX INFO: renamed from: f */
    public static final String f9122f;

    /* JADX INFO: renamed from: a */
    public final int f9123a;

    /* JADX INFO: renamed from: b */
    public final String f9124b;

    /* JADX INFO: renamed from: c */
    public final Bundle f9125c;

    static {
        int i10 = C0519d0.f1713a;
        f9120d = Integer.toString(0, 36);
        f9121e = Integer.toString(1, 36);
        f9122f = Integer.toString(2, 36);
    }

    public C2787t4(int i10) {
        this("no error message provided", i10, Bundle.EMPTY);
    }

    /* JADX INFO: renamed from: a */
    public static C2787t4 m4643a(Bundle bundle) {
        int i10 = bundle.getInt(f9120d, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        String string = bundle.getString(f9121e, "");
        Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f9122f));
        if (bundleM1000n == null) {
            bundleM1000n = Bundle.EMPTY;
        }
        return new C2787t4(string, i10, bundleM1000n);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4644b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9120d, this.f9123a);
        bundle.putString(f9121e, this.f9124b);
        Bundle bundle2 = this.f9125c;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f9122f, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2787t4)) {
            return false;
        }
        C2787t4 c2787t4 = (C2787t4) obj;
        return this.f9123a == c2787t4.f9123a && Objects.equals(this.f9124b, c2787t4.f9124b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9123a), this.f9124b);
    }

    public C2787t4(String str, int i10, Bundle bundle) {
        boolean z10 = true;
        if (i10 >= 0 && i10 != 1) {
            z10 = false;
        }
        C1255m.m2200n(z10);
        this.f9123a = i10;
        this.f9124b = str;
        this.f9125c = bundle;
    }
}
