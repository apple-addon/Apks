package p067D1;

import bi.C10076o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p110F1.C1235a;
import p195J3.C2533x;

/* JADX INFO: renamed from: D1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0761p implements Comparable<C0761p> {

    /* JADX INFO: renamed from: b */
    public static final C0761p f2514b;

    /* JADX INFO: renamed from: c */
    public static final C0761p f2515c;

    /* JADX INFO: renamed from: d */
    public static final C0761p f2516d;

    /* JADX INFO: renamed from: e */
    public static final C0761p f2517e;

    /* JADX INFO: renamed from: f */
    public static final C0761p f2518f;

    /* JADX INFO: renamed from: g */
    public static final List<C0761p> f2519g;

    /* JADX INFO: renamed from: a */
    public final int f2520a;

    static {
        C0761p c0761p = new C0761p(100);
        C0761p c0761p2 = new C0761p(200);
        C0761p c0761p3 = new C0761p(C13449BR.negativeOptionDrawable);
        C0761p c0761p4 = new C0761p(C13449BR.sidePadding);
        C0761p c0761p5 = new C0761p(500);
        C0761p c0761p6 = new C0761p(EnumC15503K.SMALLEST_WIDTH_TABLET);
        f2514b = c0761p6;
        C0761p c0761p7 = new C0761p(700);
        C0761p c0761p8 = new C0761p(800);
        C0761p c0761p9 = new C0761p(900);
        f2515c = c0761p3;
        f2516d = c0761p4;
        f2517e = c0761p5;
        f2518f = c0761p7;
        f2519g = C10076o.m14390t(c0761p, c0761p2, c0761p3, c0761p4, c0761p5, c0761p6, c0761p7, c0761p8, c0761p9);
    }

    public C0761p(int i10) {
        this.f2520a = i10;
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        C1235a.m2146a("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0761p c0761p) {
        return C19981l.m26526h(this.f2520a, c0761p.f2520a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0761p) {
            return this.f2520a == ((C0761p) obj).f2520a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2520a;
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("FontWeight(weight="), this.f2520a, ')');
    }
}
