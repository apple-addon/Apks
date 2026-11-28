package p402T4;

import androidx.paging.AbstractC9335o0;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: T4.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6355y {

    /* JADX INFO: renamed from: a */
    public final int f21402a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9335o0 f21403b;

    public C6355y(int i10, AbstractC9335o0 hint) {
        C19981l.m26525g(hint, "hint");
        this.f21402a = i10;
        this.f21403b = hint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6355y)) {
            return false;
        }
        C6355y c6355y = (C6355y) obj;
        return this.f21402a == c6355y.f21402a && C19981l.m26521c(this.f21403b, c6355y.f21403b);
    }

    public final int hashCode() {
        return this.f21403b.hashCode() + (Integer.hashCode(this.f21402a) * 31);
    }

    public final String toString() {
        return "GenerationalViewportHint(generationId=" + this.f21402a + ", hint=" + this.f21403b + ')';
    }
}
