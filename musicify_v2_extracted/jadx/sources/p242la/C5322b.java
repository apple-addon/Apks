package p242la;

import V0.C2558y;
import java.util.List;
import kotlin.Pair;
import p042bi.o;

/* JADX INFO: renamed from: la.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5322b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Pair<Float, C2558y>> f63858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f63859b;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        long j10 = C2558y.f23310h;
        Pair pair = new Pair(fValueOf, new C2558y(j10));
        Pair pair2 = new Pair(Float.valueOf(0.4f), new C2558y(j10));
        Float fValueOf2 = Float.valueOf(0.5f);
        long j11 = C2558y.f23307e;
        f63858a = o.t(pair, pair2, new Pair(fValueOf2, new C2558y(C2558y.b(j11, 0.0625f))), new Pair(Float.valueOf(0.75f), new C2558y(C2558y.b(j11, 0.4f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(j11, 0.625f))));
        f63859b = 211.99998f;
    }
}
