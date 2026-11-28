package Ni;

import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.c f13537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.c[] f13538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f13539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f13540d;

    static {
        p087dj.c cVar = new p087dj.c("org.jspecify.nullness");
        p087dj.c cVar2 = new p087dj.c("org.jspecify.annotations");
        f13537a = cVar2;
        p087dj.c cVar3 = new p087dj.c("io.reactivex.rxjava3.annotations");
        p087dj.c cVar4 = new p087dj.c("org.checkerframework.checker.nullness.compatqual");
        String str = cVar3.f56897a.f56900a;
        f13538b = new p087dj.c[]{new p087dj.c(A.c.d(str, ".Nullable")), new p087dj.c(A.c.d(str, ".NonNull"))};
        p087dj.c cVar5 = new p087dj.c("org.jetbrains.annotations");
        v vVar = v.f13541d;
        Pair pair = new Pair(cVar5, vVar);
        Pair pair2 = new Pair(new p087dj.c("androidx.annotation"), vVar);
        Pair pair3 = new Pair(new p087dj.c("android.support.annotation"), vVar);
        Pair pair4 = new Pair(new p087dj.c("android.annotation"), vVar);
        Pair pair5 = new Pair(new p087dj.c("com.android.annotations"), vVar);
        Pair pair6 = new Pair(new p087dj.c("org.eclipse.jdt.annotation"), vVar);
        Pair pair7 = new Pair(new p087dj.c("org.checkerframework.checker.nullness.qual"), vVar);
        Pair pair8 = new Pair(cVar4, vVar);
        Pair pair9 = new Pair(new p087dj.c("javax.annotation"), vVar);
        Pair pair10 = new Pair(new p087dj.c("edu.umd.cs.findbugs.annotations"), vVar);
        Pair pair11 = new Pair(new p087dj.c("io.reactivex.annotations"), vVar);
        p087dj.c cVar6 = new p087dj.c("androidx.annotation.RecentlyNullable");
        F f10 = F.WARN;
        Pair pair12 = new Pair(cVar6, new v(f10, 4));
        Pair pair13 = new Pair(new p087dj.c("androidx.annotation.RecentlyNonNull"), new v(f10, 4));
        Pair pair14 = new Pair(new p087dj.c("lombok"), vVar);
        p020ai.j jVar = new p020ai.j(2, 1, 0);
        F f11 = F.STRICT;
        f13539c = new E(p042bi.H.s(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(cVar, new v(f10, jVar, f11)), new Pair(cVar2, new v(f10, new p020ai.j(2, 1, 0), f11)), new Pair(cVar3, new v(f10, new p020ai.j(1, 8, 0), f11))));
        f13540d = new v(f10, 4);
    }
}
