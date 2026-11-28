package K;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: K.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1535g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9679c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f9680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f9681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f9682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f9683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f9684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f9685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f9686j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f9687k;

    public C1535g0(Context context, int i10) {
        this.f9677a = context;
        this.f9678b = i10;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C1561u.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a(O.D0 d10) {
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f9677a;
        EdgeEffect edgeEffectA = i10 >= 31 ? C1561u.a(context) : new C1551o0(context);
        edgeEffectA.setColor(this.f9678b);
        if (!O1.l.b(this.f9679c, 0L)) {
            if (d10 == O.D0.Vertical) {
                long j10 = this.f9679c;
                edgeEffectA.setSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
                return edgeEffectA;
            }
            long j11 = this.f9679c;
            edgeEffectA.setSize((int) (j11 & 4294967295L), (int) (j11 >> 32));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f9681e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(O.D0.Vertical);
        this.f9681e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f9682f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(O.D0.Horizontal);
        this.f9682f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f9683g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(O.D0.Horizontal);
        this.f9683g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f9680d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a(O.D0.Vertical);
        this.f9680d = edgeEffectA;
        return edgeEffectA;
    }
}
