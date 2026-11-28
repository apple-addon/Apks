package p135G5;

import android.graphics.Rect;
import kotlin.jvm.internal.C19981l;
import p114F5.C1280b;
import p150H.C1787a;

/* JADX INFO: renamed from: G5.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1559o {

    /* JADX INFO: renamed from: a */
    public final C1280b f5091a;

    /* JADX INFO: renamed from: b */
    public final float f5092b;

    public C1559o(Rect rect, float f10) {
        this.f5091a = new C1280b(rect);
        this.f5092b = f10;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m2666a() {
        C1280b c1280b = this.f5091a;
        c1280b.getClass();
        return new Rect(c1280b.f3890a, c1280b.f3891b, c1280b.f3892c, c1280b.f3893d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C1559o.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C1559o c1559o = (C1559o) obj;
        return C19981l.m26521c(this.f5091a, c1559o.f5091a) && this.f5092b == c1559o.f5092b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5092b) + (this.f5091a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WindowMetrics(_bounds=");
        sb2.append(this.f5091a);
        sb2.append(", density=");
        return C1787a.m3019e(sb2, this.f5092b, ')');
    }
}
