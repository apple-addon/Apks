package p196J4;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p138G8.C1592m;

/* JADX INFO: renamed from: J4.y4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2817y4 implements C2805w4.a {

    /* JADX INFO: renamed from: f */
    public static final String f9246f;

    /* JADX INFO: renamed from: g */
    public static final String f9247g;

    /* JADX INFO: renamed from: h */
    public static final String f9248h;

    /* JADX INFO: renamed from: i */
    public static final String f9249i;

    /* JADX INFO: renamed from: j */
    public static final String f9250j;

    /* JADX INFO: renamed from: k */
    public static final String f9251k;

    /* JADX INFO: renamed from: a */
    public final int f9252a;

    /* JADX INFO: renamed from: b */
    public final int f9253b;

    /* JADX INFO: renamed from: c */
    public final ComponentName f9254c;

    /* JADX INFO: renamed from: d */
    public final String f9255d;

    /* JADX INFO: renamed from: e */
    public final Bundle f9256e;

    static {
        int i10 = C0519d0.f1713a;
        f9246f = Integer.toString(0, 36);
        f9247g = Integer.toString(1, 36);
        f9248h = Integer.toString(2, 36);
        f9249i = Integer.toString(3, 36);
        f9250j = Integer.toString(4, 36);
        f9251k = Integer.toString(5, 36);
    }

    public C2817y4(ComponentName componentName, int i10) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        C1255m.m2200n((Build.MANUFACTURER.equals("samsung") && Build.VERSION.SDK_INT == 36) || !TextUtils.isEmpty(packageName));
        this.f9252a = i10;
        this.f9253b = 101;
        this.f9254c = componentName;
        this.f9255d = packageName;
        this.f9256e = bundle;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: A */
    public final ComponentName mo4658A() {
        return this.f9254c;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: B */
    public final boolean mo4659B() {
        return true;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: C */
    public final MediaSession.Token mo4660C() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2817y4)) {
            return false;
        }
        C2817y4 c2817y4 = (C2817y4) obj;
        int i10 = c2817y4.f9253b;
        int i11 = this.f9253b;
        if (i11 != i10) {
            return false;
        }
        if (i11 == 100) {
            return true;
        }
        if (i11 != 101) {
            return false;
        }
        return Objects.equals(this.f9254c, c2817y4.f9254c);
    }

    @Override // p196J4.C2805w4.a
    public final int getType() {
        return this.f9253b != 101 ? 0 : 2;
    }

    @Override // p196J4.C2805w4.a
    public final int getUid() {
        return this.f9252a;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9253b), this.f9254c, null);
    }

    public final String toString() {
        return C1592m.m2677b(this.f9252a, "}", new StringBuilder("SessionToken {legacy, uid="));
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: u */
    public final Bundle mo4661u() {
        return new Bundle(this.f9256e);
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: v */
    public final String mo4662v() {
        return this.f9255d;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: w */
    public final Object mo4663w() {
        return null;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: x */
    public final String mo4664x() {
        ComponentName componentName = this.f9254c;
        return componentName == null ? "" : componentName.getClassName();
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: y */
    public final int mo4665y() {
        return 0;
    }

    @Override // p196J4.C2805w4.a
    /* JADX INFO: renamed from: z */
    public final Bundle mo4666z() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f9246f, null);
        bundle.putInt(f9247g, this.f9252a);
        bundle.putInt(f9248h, this.f9253b);
        bundle.putParcelable(f9249i, this.f9254c);
        bundle.putString(f9250j, this.f9255d);
        bundle.putBundle(f9251k, this.f9256e);
        return bundle;
    }
}
