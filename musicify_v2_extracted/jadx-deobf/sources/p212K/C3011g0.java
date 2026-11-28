package p212K;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p293O.EnumC4150D0;
import p295O1.C4298l;

/* JADX INFO: renamed from: K.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3011g0 {

    /* JADX INFO: renamed from: a */
    public final Context f9789a;

    /* JADX INFO: renamed from: b */
    public final int f9790b;

    /* JADX INFO: renamed from: c */
    public long f9791c = 0;

    /* JADX INFO: renamed from: d */
    public EdgeEffect f9792d;

    /* JADX INFO: renamed from: e */
    public EdgeEffect f9793e;

    /* JADX INFO: renamed from: f */
    public EdgeEffect f9794f;

    /* JADX INFO: renamed from: g */
    public EdgeEffect f9795g;

    /* JADX INFO: renamed from: h */
    public EdgeEffect f9796h;

    /* JADX INFO: renamed from: i */
    public EdgeEffect f9797i;

    /* JADX INFO: renamed from: j */
    public EdgeEffect f9798j;

    /* JADX INFO: renamed from: k */
    public EdgeEffect f9799k;

    public C3011g0(Context context, int i10) {
        this.f9789a = context;
        this.f9790b = i10;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4839f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4840g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C3052u.m4878b(edgeEffect) : 0.0f) == 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final EdgeEffect m4841a(EnumC4150D0 enumC4150D0) {
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f9789a;
        EdgeEffect edgeEffectM4877a = i10 >= 31 ? C3052u.m4877a(context) : new C3035o0(context);
        edgeEffectM4877a.setColor(this.f9790b);
        if (!C4298l.m6491b(this.f9791c, 0L)) {
            if (enumC4150D0 == EnumC4150D0.Vertical) {
                long j10 = this.f9791c;
                edgeEffectM4877a.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
                return edgeEffectM4877a;
            }
            long j11 = this.f9791c;
            edgeEffectM4877a.setSize((int) (j11 & 4294967295L), (int) (j11 >> 32));
        }
        return edgeEffectM4877a;
    }

    /* JADX INFO: renamed from: b */
    public final EdgeEffect m4842b() {
        EdgeEffect edgeEffect = this.f9793e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4841a = m4841a(EnumC4150D0.Vertical);
        this.f9793e = edgeEffectM4841a;
        return edgeEffectM4841a;
    }

    /* JADX INFO: renamed from: c */
    public final EdgeEffect m4843c() {
        EdgeEffect edgeEffect = this.f9794f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4841a = m4841a(EnumC4150D0.Horizontal);
        this.f9794f = edgeEffectM4841a;
        return edgeEffectM4841a;
    }

    /* JADX INFO: renamed from: d */
    public final EdgeEffect m4844d() {
        EdgeEffect edgeEffect = this.f9795g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4841a = m4841a(EnumC4150D0.Horizontal);
        this.f9795g = edgeEffectM4841a;
        return edgeEffectM4841a;
    }

    /* JADX INFO: renamed from: e */
    public final EdgeEffect m4845e() {
        EdgeEffect edgeEffect = this.f9792d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM4841a = m4841a(EnumC4150D0.Vertical);
        this.f9792d = edgeEffectM4841a;
        return edgeEffectM4841a;
    }
}
