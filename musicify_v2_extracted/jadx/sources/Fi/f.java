package Fi;

import Bi.s;
import kotlin.Pair;
import p042bi.H;
import p190ij.C5078a;
import p190ij.C5079b;
import p190ij.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.f f4443a = p087dj.f.o("message");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.f f4444b = p087dj.f.o("replaceWith");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p087dj.f f4445c = p087dj.f.o("level");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p087dj.f f4446d = p087dj.f.o("expression");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.f f4447e = p087dj.f.o("imports");

    public static final k a(Bi.m mVar, String message, String replaceWith, String str) {
        kotlin.jvm.internal.l.g(mVar, "<this>");
        kotlin.jvm.internal.l.g(message, "message");
        kotlin.jvm.internal.l.g(replaceWith, "replaceWith");
        k kVar = new k(mVar, s.a.f1536o, H.s(new Pair(f4446d, new x(replaceWith)), new Pair(f4447e, new C5079b(p042bi.x.f36258a, new e(mVar, 0)))));
        p087dj.c cVar = s.a.f1534m;
        Pair pair = new Pair(f4443a, new x(message));
        Pair pair2 = new Pair(f4444b, new C5078a(kVar));
        p087dj.c topLevelFqName = s.a.f1535n;
        kotlin.jvm.internal.l.g(topLevelFqName, "topLevelFqName");
        return new k(mVar, cVar, H.s(pair, pair2, new Pair(f4445c, new p190ij.j(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()), p087dj.f.o(str)))));
    }
}
