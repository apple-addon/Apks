package Aj;

import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class y implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<Bi.m, AbstractC6333z> f566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f567b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f568c = new a("Boolean", x.f565a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f569c = new b("Int", z.f571a);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends y {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f570c = new c("Unit", A.f496a);
    }

    public y(String str, p308oi.l lVar) {
        this.f566a = lVar;
        this.f567b = "must return ".concat(str);
    }

    @Override // Aj.f
    public final String a(Pi.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // Aj.f
    public final boolean b(Pi.e eVar) {
        return kotlin.jvm.internal.l.c(eVar.f6354g, this.f566a.invoke(p232kj.d.e(eVar)));
    }

    @Override // Aj.f
    public final String getDescription() {
        return this.f567b;
    }
}
