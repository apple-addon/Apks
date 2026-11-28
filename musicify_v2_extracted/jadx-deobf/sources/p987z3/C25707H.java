package p987z3;

import android.os.Bundle;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25707H extends AbstractC25706G {

    /* JADX INFO: renamed from: d */
    public static final String f88398d;

    /* JADX INFO: renamed from: e */
    public static final String f88399e;

    /* JADX INFO: renamed from: b */
    public final int f88400b;

    /* JADX INFO: renamed from: c */
    public final float f88401c;

    static {
        int i10 = C0519d0.f1713a;
        f88398d = Integer.toString(1, 36);
        f88399e = Integer.toString(2, 36);
    }

    public C25707H(int i10) {
        C1255m.m2199m("maxStars must be a positive integer", i10 > 0);
        this.f88400b = i10;
        this.f88401c = -1.0f;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: b */
    public final boolean mo32074b() {
        return this.f88401c != -1.0f;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: c */
    public final Bundle mo32075c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC25706G.f88397a, 2);
        bundle.putInt(f88398d, this.f88400b);
        bundle.putFloat(f88399e, this.f88401c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25707H)) {
            return false;
        }
        C25707H c25707h = (C25707H) obj;
        return this.f88400b == c25707h.f88400b && this.f88401c == c25707h.f88401c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f88400b), Float.valueOf(this.f88401c));
    }

    public C25707H(int i10, float f10) {
        boolean z10 = false;
        C1255m.m2199m("maxStars must be a positive integer", i10 > 0);
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        C1255m.m2199m("starRating is out of range [0, maxStars]", z10);
        this.f88400b = i10;
        this.f88401c = f10;
    }
}
