package p426uj;

import Bi.m;
import Ei.InterfaceC1075h;
import Ei.g0;
import Vi.F;
import com.apple.android.music.library3.C3706q;
import com.apple.android.music.library3.librarypin.o;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import p042bi.v;
import p042bi.x;
import p288nj.w;
import p308oi.l;
import p484xj.e;

/* JADX INFO: renamed from: uj.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6332y implements Y, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC6333z f77085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet<AbstractC6333z> f77086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77087c;

    /* JADX INFO: renamed from: uj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f77088a;

        public a(l lVar) {
            this.f77088a = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            AbstractC6333z abstractC6333z = (AbstractC6333z) t9;
            kotlin.jvm.internal.l.d(abstractC6333z);
            l lVar = this.f77088a;
            String string = lVar.invoke(abstractC6333z).toString();
            AbstractC6333z abstractC6333z2 = (AbstractC6333z) t10;
            kotlin.jvm.internal.l.d(abstractC6333z2);
            return o.g(string, lVar.invoke(abstractC6333z2).toString());
        }
    }

    public C6332y() {
        throw null;
    }

    public C6332y(AbstractCollection typesToIntersect) {
        kotlin.jvm.internal.l.g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<AbstractC6333z> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f77086b = linkedHashSet;
        this.f77087c = linkedHashSet.hashCode();
    }

    @Override // p426uj.Y
    public final Collection<AbstractC6333z> b() {
        return this.f77086b;
    }

    @Override // p426uj.Y
    public final InterfaceC1075h d() {
        return null;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6332y) {
            return kotlin.jvm.internal.l.c(this.f77086b, ((C6332y) obj).f77086b);
        }
        return false;
    }

    public final H f() {
        W.f77019b.getClass();
        return C.e(W.f77020c, this, x.f36258a, false, w.a.a("member scope for intersection type", this.f77086b), new F(this, 1));
    }

    public final String g(l<? super AbstractC6333z, ? extends Object> getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.l.g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return v.j0(v.E0(this.f77086b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", new C3706q(getProperTypeRelatedToStringify, 1), 24);
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        return x.f36258a;
    }

    public final int hashCode() {
        return this.f77087c;
    }

    @Override // p426uj.Y
    public final m j() {
        m mVarJ = this.f77086b.iterator().next().n0().j();
        kotlin.jvm.internal.l.f(mVarJ, "getBuiltIns(...)");
        return mVarJ;
    }

    public final String toString() {
        return g(C6331x.f77084a);
    }
}
