package p062Ci;

import dj.C18164c;
import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p150H.C1787a;

/* JADX INFO: renamed from: Ci.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0649f {

    /* JADX INFO: renamed from: a */
    public final C18164c f2182a;

    /* JADX INFO: renamed from: b */
    public final String f2183b;

    /* JADX INFO: renamed from: Ci.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0649f {

        /* JADX INFO: renamed from: c */
        public static final a f2184c = new a(C0428s.f1476l, "Function");
    }

    /* JADX INFO: renamed from: Ci.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0649f {

        /* JADX INFO: renamed from: c */
        public static final b f2185c = new b(C0428s.f1473i, "KFunction");
    }

    /* JADX INFO: renamed from: Ci.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC0649f {

        /* JADX INFO: renamed from: c */
        public static final c f2186c = new c(C0428s.f1473i, "KSuspendFunction");
    }

    /* JADX INFO: renamed from: Ci.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC0649f {

        /* JADX INFO: renamed from: c */
        public static final d f2187c = new d(C0428s.f1470f, "SuspendFunction");
    }

    public AbstractC0649f(C18164c packageFqName, String str) {
        C19981l.m26525g(packageFqName, "packageFqName");
        this.f2182a = packageFqName;
        this.f2183b = str;
    }

    /* JADX INFO: renamed from: a */
    public final C18167f m1245a(int i10) {
        return C18167f.m24182o(this.f2183b + i10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2182a);
        sb2.append('.');
        return C1787a.m3020f(sb2, this.f2183b, 'N');
    }
}
