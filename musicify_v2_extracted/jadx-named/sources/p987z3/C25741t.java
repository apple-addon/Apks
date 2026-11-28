package p987z3;

import android.os.Bundle;
import java.util.Objects;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25741t extends AbstractC25706G {

    /* JADX INFO: renamed from: d */
    public static final String f88910d;

    /* JADX INFO: renamed from: e */
    public static final String f88911e;

    /* JADX INFO: renamed from: b */
    public final boolean f88912b;

    /* JADX INFO: renamed from: c */
    public final boolean f88913c;

    static {
        int i10 = C0519d0.f1713a;
        f88910d = Integer.toString(1, 36);
        f88911e = Integer.toString(2, 36);
    }

    public C25741t() {
        this.f88912b = false;
        this.f88913c = false;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: b */
    public final boolean mo32074b() {
        return this.f88912b;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: c */
    public final Bundle mo32075c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC25706G.f88397a, 0);
        bundle.putBoolean(f88910d, this.f88912b);
        bundle.putBoolean(f88911e, this.f88913c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25741t)) {
            return false;
        }
        C25741t c25741t = (C25741t) obj;
        return this.f88913c == c25741t.f88913c && this.f88912b == c25741t.f88912b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f88912b), Boolean.valueOf(this.f88913c));
    }

    public C25741t(boolean z10) {
        this.f88912b = true;
        this.f88913c = z10;
    }
}
