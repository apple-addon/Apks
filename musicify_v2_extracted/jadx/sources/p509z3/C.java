package p509z3;

import C3.d0;
import F3.m;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86440c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f86441b;

    static {
        int i10 = d0.f1720a;
        f86440c = Integer.toString(1, 36);
    }

    public C() {
        this.f86441b = -1.0f;
    }

    @Override // p509z3.G
    public final boolean b() {
        return this.f86441b != -1.0f;
    }

    @Override // p509z3.G
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(G.f86478a, 1);
        bundle.putFloat(f86440c, this.f86441b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f86441b == ((C) obj).f86441b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.f86441b));
    }

    public C(float f10) {
        m.m("percent must be in the range of [0, 100]", f10 >= 0.0f && f10 <= 100.0f);
        this.f86441b = f10;
    }
}
