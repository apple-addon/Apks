package J4;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y4 implements w4.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f9135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f9136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f9137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f9138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f9139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f9140k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentName f9143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f9145e;

    static {
        int i10 = C3.d0.f1720a;
        f9135f = Integer.toString(0, 36);
        f9136g = Integer.toString(1, 36);
        f9137h = Integer.toString(2, 36);
        f9138i = Integer.toString(3, 36);
        f9139j = Integer.toString(4, 36);
        f9140k = Integer.toString(5, 36);
    }

    public y4(ComponentName componentName, int i10) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        F3.m.n((Build.MANUFACTURER.equals("samsung") && Build.VERSION.SDK_INT == 36) || !TextUtils.isEmpty(packageName));
        this.f9141a = i10;
        this.f9142b = 101;
        this.f9143c = componentName;
        this.f9144d = packageName;
        this.f9145e = bundle;
    }

    @Override // J4.w4.a
    public final ComponentName A() {
        return this.f9143c;
    }

    @Override // J4.w4.a
    public final boolean B() {
        return true;
    }

    @Override // J4.w4.a
    public final MediaSession.Token C() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) obj;
        int i10 = y4Var.f9142b;
        int i11 = this.f9142b;
        if (i11 != i10) {
            return false;
        }
        if (i11 == 100) {
            return true;
        }
        if (i11 != 101) {
            return false;
        }
        return Objects.equals(this.f9143c, y4Var.f9143c);
    }

    @Override // J4.w4.a
    public final int getType() {
        return this.f9142b != 101 ? 0 : 2;
    }

    @Override // J4.w4.a
    public final int getUid() {
        return this.f9141a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9142b), this.f9143c, null);
    }

    public final String toString() {
        return G8.m.b(this.f9141a, "}", new StringBuilder("SessionToken {legacy, uid="));
    }

    @Override // J4.w4.a
    public final Bundle u() {
        return new Bundle(this.f9145e);
    }

    @Override // J4.w4.a
    public final String v() {
        return this.f9144d;
    }

    @Override // J4.w4.a
    public final Object w() {
        return null;
    }

    @Override // J4.w4.a
    public final String x() {
        ComponentName componentName = this.f9143c;
        return componentName == null ? "" : componentName.getClassName();
    }

    @Override // J4.w4.a
    public final int y() {
        return 0;
    }

    @Override // J4.w4.a
    public final Bundle z() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f9135f, null);
        bundle.putInt(f9136g, this.f9141a);
        bundle.putInt(f9137h, this.f9142b);
        bundle.putParcelable(f9138i, this.f9143c);
        bundle.putString(f9139j, this.f9144d);
        bundle.putBundle(f9140k, this.f9145e);
        return bundle;
    }
}
