package G5;

import H.C1151a;
import android.graphics.Rect;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F5.b f5053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5054b;

    public o(Rect rect, float f10) {
        this.f5053a = new F5.b(rect);
        this.f5054b = f10;
    }

    public final Rect a() {
        F5.b bVar = this.f5053a;
        bVar.getClass();
        return new Rect(bVar.f3877a, bVar.f3878b, bVar.f3879c, bVar.f3880d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        o oVar = (o) obj;
        return kotlin.jvm.internal.l.c(this.f5053a, oVar.f5053a) && this.f5054b == oVar.f5054b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5054b) + (this.f5053a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WindowMetrics(_bounds=");
        sb2.append(this.f5053a);
        sb2.append(", density=");
        return C1151a.e(sb2, this.f5054b, ')');
    }
}
