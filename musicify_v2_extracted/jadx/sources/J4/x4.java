package J4;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x4 implements w4.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f9106k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f9107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f9108n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f9109o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f9110p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f9111q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f9112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f9113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f9114t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ComponentName f9121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IBinder f9122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f9123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediaSession.Token f9124j;

    static {
        int i10 = C3.d0.f1720a;
        f9106k = Integer.toString(0, 36);
        l = Integer.toString(1, 36);
        f9107m = Integer.toString(2, 36);
        f9108n = Integer.toString(3, 36);
        f9109o = Integer.toString(4, 36);
        f9110p = Integer.toString(5, 36);
        f9111q = Integer.toString(6, 36);
        f9112r = Integer.toString(7, 36);
        f9113s = Integer.toString(8, 36);
        f9114t = Integer.toString(9, 36);
    }

    public x4(int i10, int i11, int i12, int i13, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle, MediaSession.Token token) {
        this.f9115a = i10;
        this.f9116b = i11;
        this.f9117c = i12;
        this.f9118d = i13;
        this.f9119e = str;
        this.f9120f = str2;
        this.f9121g = componentName;
        this.f9122h = iBinder;
        this.f9123i = bundle;
        this.f9124j = token;
    }

    @Override // J4.w4.a
    public final ComponentName A() {
        return this.f9121g;
    }

    @Override // J4.w4.a
    public final boolean B() {
        return false;
    }

    @Override // J4.w4.a
    public final MediaSession.Token C() {
        return this.f9124j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return this.f9115a == x4Var.f9115a && this.f9116b == x4Var.f9116b && this.f9117c == x4Var.f9117c && this.f9118d == x4Var.f9118d && TextUtils.equals(this.f9119e, x4Var.f9119e) && TextUtils.equals(this.f9120f, x4Var.f9120f) && Objects.equals(this.f9121g, x4Var.f9121g) && Objects.equals(this.f9122h, x4Var.f9122h) && Objects.equals(this.f9124j, x4Var.f9124j);
    }

    @Override // J4.w4.a
    public final int getType() {
        return this.f9116b;
    }

    @Override // J4.w4.a
    public final int getUid() {
        return this.f9115a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9115a), Integer.valueOf(this.f9116b), Integer.valueOf(this.f9117c), Integer.valueOf(this.f9118d), this.f9119e, this.f9120f, this.f9121g, this.f9122h, this.f9124j);
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f9119e + " type=" + this.f9116b + " libraryVersion=" + this.f9117c + " interfaceVersion=" + this.f9118d + " service=" + this.f9120f + " IMediaSession=" + this.f9122h + " extras=" + this.f9123i + "}";
    }

    @Override // J4.w4.a
    public final Bundle u() {
        return new Bundle(this.f9123i);
    }

    @Override // J4.w4.a
    public final String v() {
        return this.f9119e;
    }

    @Override // J4.w4.a
    public final Object w() {
        return this.f9122h;
    }

    @Override // J4.w4.a
    public final String x() {
        return this.f9120f;
    }

    @Override // J4.w4.a
    public final int y() {
        return this.f9118d;
    }

    @Override // J4.w4.a
    public final Bundle z() {
        Bundle bundle = new Bundle();
        bundle.putInt(f9106k, this.f9115a);
        bundle.putInt(l, this.f9116b);
        bundle.putInt(f9107m, this.f9117c);
        bundle.putString(f9108n, this.f9119e);
        bundle.putString(f9109o, this.f9120f);
        bundle.putBinder(f9111q, this.f9122h);
        bundle.putParcelable(f9110p, this.f9121g);
        bundle.putBundle(f9112r, this.f9123i);
        bundle.putInt(f9113s, this.f9118d);
        MediaSession.Token token = this.f9124j;
        if (token != null) {
            bundle.putParcelable(f9114t, token);
        }
        return bundle;
    }
}
