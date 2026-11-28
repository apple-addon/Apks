package D1;

import J3.C1366x;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Comparable<p> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f2515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f2516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f2517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f2518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f2519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<p> f2520g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2521a;

    static {
        p pVar = new p(100);
        p pVar2 = new p(200);
        p pVar3 = new p(BR.negativeOptionDrawable);
        p pVar4 = new p(BR.sidePadding);
        p pVar5 = new p(500);
        p pVar6 = new p(K.SMALLEST_WIDTH_TABLET);
        f2515b = pVar6;
        p pVar7 = new p(700);
        p pVar8 = new p(800);
        p pVar9 = new p(900);
        f2516c = pVar3;
        f2517d = pVar4;
        f2518e = pVar5;
        f2519f = pVar7;
        f2520g = p042bi.o.t(pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9);
    }

    public p(int i10) {
        this.f2521a = i10;
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        F1.a.a("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    @Override // java.lang.Comparable
    public final int compareTo(p pVar) {
        return kotlin.jvm.internal.l.h(this.f2521a, pVar.f2521a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return this.f2521a == ((p) obj).f2521a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2521a;
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("FontWeight(weight="), this.f2521a, ')');
    }
}
