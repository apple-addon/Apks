package p196J4;

import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: J4.r4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2775r4 {

    /* JADX INFO: renamed from: d */
    public static final C6809l0 f9092d = AbstractC6765E.m9119E(40010);

    /* JADX INFO: renamed from: e */
    public static final C6809l0 f9093e;

    /* JADX INFO: renamed from: f */
    public static final String f9094f;

    /* JADX INFO: renamed from: g */
    public static final String f9095g;

    /* JADX INFO: renamed from: h */
    public static final String f9096h;

    /* JADX INFO: renamed from: a */
    public final int f9097a;

    /* JADX INFO: renamed from: b */
    public final String f9098b;

    /* JADX INFO: renamed from: c */
    public final Bundle f9099c;

    static {
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        C13019q.m16759g(7, objArr);
        f9093e = AbstractC6765E.m9123s(7, objArr);
        int i10 = C0519d0.f1713a;
        f9094f = Integer.toString(0, 36);
        f9095g = Integer.toString(1, 36);
        f9096h = Integer.toString(2, 36);
    }

    public C2775r4(int i10) {
        C1255m.m2199m("commandCode shouldn't be COMMAND_CODE_CUSTOM", i10 != 0);
        this.f9097a = i10;
        this.f9098b = "";
        this.f9099c = Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: a */
    public static C2775r4 m4613a(Bundle bundle) {
        int i10 = bundle.getInt(f9094f, 0);
        if (i10 != 0) {
            return new C2775r4(i10);
        }
        String string = bundle.getString(f9095g);
        string.getClass();
        Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f9096h));
        if (bundleM1000n == null) {
            bundleM1000n = Bundle.EMPTY;
        }
        return new C2775r4(string, bundleM1000n);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m4614b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9094f, this.f9097a);
        bundle.putString(f9095g, this.f9098b);
        bundle.putBundle(f9096h, this.f9099c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2775r4)) {
            return false;
        }
        C2775r4 c2775r4 = (C2775r4) obj;
        return this.f9097a == c2775r4.f9097a && TextUtils.equals(this.f9098b, c2775r4.f9098b);
    }

    public final int hashCode() {
        return Objects.hash(this.f9098b, Integer.valueOf(this.f9097a));
    }

    public C2775r4(String str, Bundle bundle) {
        this.f9097a = 0;
        str.getClass();
        this.f9098b = str;
        bundle.getClass();
        this.f9099c = new Bundle(bundle);
    }
}
