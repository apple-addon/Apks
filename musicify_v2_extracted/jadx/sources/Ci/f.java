package Ci;

import Bi.s;
import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f2184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2185b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f2186c = new a(s.l, "Function");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f2187c = new b(s.f1485i, "KFunction");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f2188c = new c(s.f1485i, "KSuspendFunction");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f2189c = new d(s.f1482f, "SuspendFunction");
    }

    public f(p087dj.c packageFqName, String str) {
        l.g(packageFqName, "packageFqName");
        this.f2184a = packageFqName;
        this.f2185b = str;
    }

    public final p087dj.f a(int i10) {
        return p087dj.f.o(this.f2185b + i10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2184a);
        sb2.append('.');
        return C1151a.f(sb2, this.f2185b, 'N');
    }
}
