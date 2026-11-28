package p987z3;

import android.os.Bundle;
import java.util.Objects;
import p047C3.C0519d0;

/* JADX INFO: renamed from: z3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25709J extends AbstractC25706G {

    /* JADX INFO: renamed from: d */
    public static final String f88408d;

    /* JADX INFO: renamed from: e */
    public static final String f88409e;

    /* JADX INFO: renamed from: b */
    public final boolean f88410b;

    /* JADX INFO: renamed from: c */
    public final boolean f88411c;

    static {
        int i10 = C0519d0.f1713a;
        f88408d = Integer.toString(1, 36);
        f88409e = Integer.toString(2, 36);
    }

    public C25709J() {
        this.f88410b = false;
        this.f88411c = false;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: b */
    public final boolean mo32074b() {
        return this.f88410b;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: c */
    public final Bundle mo32075c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC25706G.f88397a, 3);
        bundle.putBoolean(f88408d, this.f88410b);
        bundle.putBoolean(f88409e, this.f88411c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25709J)) {
            return false;
        }
        C25709J c25709j = (C25709J) obj;
        return this.f88411c == c25709j.f88411c && this.f88410b == c25709j.f88410b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f88410b), Boolean.valueOf(this.f88411c));
    }

    public C25709J(boolean z10) {
        this.f88410b = true;
        this.f88411c = z10;
    }
}
