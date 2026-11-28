package p987z3;

import android.os.Bundle;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25702C extends AbstractC25706G {

    /* JADX INFO: renamed from: c */
    public static final String f88358c;

    /* JADX INFO: renamed from: b */
    public final float f88359b;

    static {
        int i10 = C0519d0.f1713a;
        f88358c = Integer.toString(1, 36);
    }

    public C25702C() {
        this.f88359b = -1.0f;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: b */
    public final boolean mo32074b() {
        return this.f88359b != -1.0f;
    }

    @Override // p987z3.AbstractC25706G
    /* JADX INFO: renamed from: c */
    public final Bundle mo32075c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC25706G.f88397a, 1);
        bundle.putFloat(f88358c, this.f88359b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25702C) {
            return this.f88359b == ((C25702C) obj).f88359b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.f88359b));
    }

    public C25702C(float f10) {
        C1255m.m2199m("percent must be in the range of [0, 100]", f10 >= 0.0f && f10 <= 100.0f);
        this.f88359b = f10;
    }
}
