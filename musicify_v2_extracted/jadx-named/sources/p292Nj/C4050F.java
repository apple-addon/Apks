package p292Nj;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4050F extends AbstractC18306a {

    /* JADX INFO: renamed from: b */
    public static final a f13737b = new a();

    /* JADX INFO: renamed from: a */
    public final String f13738a;

    /* JADX INFO: renamed from: Nj.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18310e.b<C4050F> {
    }

    public C4050F(String str) {
        super(f13737b);
        this.f13738a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4050F) && C19981l.m26521c(this.f13738a, ((C4050F) obj).f13738a);
    }

    public final int hashCode() {
        return this.f13738a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("CoroutineName("), this.f13738a, ')');
    }
}
