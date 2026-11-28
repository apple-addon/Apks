package Nj;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p108ei.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13563b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13564a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<F> {
    }

    public F(String str) {
        super(f13563b);
        this.f13564a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F) && kotlin.jvm.internal.l.c(this.f13564a, ((F) obj).f13564a);
    }

    public final int hashCode() {
        return this.f13564a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("CoroutineName("), this.f13564a, ')');
    }
}
