package p127Fi;

import bi.C10056H;
import bi.C10085x;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p699ij.C19221a;
import p699ij.C19222b;
import p699ij.C19230j;
import p699ij.C19244x;

/* JADX INFO: renamed from: Fi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1440f {

    /* JADX INFO: renamed from: a */
    public static final C18167f f4463a = C18167f.m24182o("message");

    /* JADX INFO: renamed from: b */
    public static final C18167f f4464b = C18167f.m24182o("replaceWith");

    /* JADX INFO: renamed from: c */
    public static final C18167f f4465c = C18167f.m24182o("level");

    /* JADX INFO: renamed from: d */
    public static final C18167f f4466d = C18167f.m24182o("expression");

    /* JADX INFO: renamed from: e */
    public static final C18167f f4467e = C18167f.m24182o("imports");

    /* JADX INFO: renamed from: a */
    public static final C1445k m2477a(AbstractC0422m abstractC0422m, String message, String replaceWith, String str) {
        C19981l.m26525g(abstractC0422m, "<this>");
        C19981l.m26525g(message, "message");
        C19981l.m26525g(replaceWith, "replaceWith");
        C1445k c1445k = new C1445k(abstractC0422m, C0428s.a.f1526o, C10056H.m14324s(new Pair(f4466d, new C19244x(replaceWith)), new Pair(f4467e, new C19222b(C10085x.f36819a, new C1439e(abstractC0422m, 0)))));
        C18164c c18164c = C0428s.a.f1524m;
        Pair pair = new Pair(f4463a, new C19244x(message));
        Pair pair2 = new Pair(f4464b, new C19221a(c1445k));
        C18164c topLevelFqName = C0428s.a.f1525n;
        C19981l.m26525g(topLevelFqName, "topLevelFqName");
        return new C1445k(abstractC0422m, c18164c, C10056H.m14324s(pair, pair2, new Pair(f4465c, new C19230j(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()), C18167f.m24182o(str)))));
    }
}
