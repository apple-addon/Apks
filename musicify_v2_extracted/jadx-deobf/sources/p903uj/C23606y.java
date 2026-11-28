package p903uj;

import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.C13028q;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p456Vi.C7226F;
import p782nj.C20908w;
import p803oi.InterfaceC21233l;
import p960xj.InterfaceC25194e;

/* JADX INFO: renamed from: uj.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23606y implements InterfaceC23563Y, InterfaceC25194e {

    /* JADX INFO: renamed from: a */
    public AbstractC23607z f78841a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet<AbstractC23607z> f78842b;

    /* JADX INFO: renamed from: c */
    public final int f78843c;

    /* JADX INFO: renamed from: uj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l f78844a;

        public a(InterfaceC21233l interfaceC21233l) {
            this.f78844a = interfaceC21233l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            AbstractC23607z abstractC23607z = (AbstractC23607z) t9;
            C19981l.m26522d(abstractC23607z);
            InterfaceC21233l interfaceC21233l = this.f78844a;
            String string = interfaceC21233l.invoke(abstractC23607z).toString();
            AbstractC23607z abstractC23607z2 = (AbstractC23607z) t10;
            C19981l.m26522d(abstractC23607z2);
            return C13017o.m16732g(string, interfaceC21233l.invoke(abstractC23607z2).toString());
        }
    }

    public C23606y() {
        throw null;
    }

    public C23606y(AbstractCollection typesToIntersect) {
        C19981l.m26525g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<AbstractC23607z> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f78842b = linkedHashSet;
        this.f78843c = linkedHashSet.hashCode();
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo3337b() {
        return this.f78842b;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final InterfaceC1144h mo1235d() {
        return null;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23606y) {
            return C19981l.m26521c(this.f78842b, ((C23606y) obj).f78842b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC23547H m29962f() {
        C23561W.f78775b.getClass();
        return C23542C.m29872e(C23561W.f78776c, this, C10085x.f36819a, false, C20908w.a.m27465a("member scope for intersection type", this.f78842b), new C7226F(this, 1));
    }

    /* JADX INFO: renamed from: g */
    public final String m29963g(InterfaceC21233l<? super AbstractC23607z, ? extends Object> getProperTypeRelatedToStringify) {
        C19981l.m26525g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return C10083v.m14454j0(C10083v.m14418E0(this.f78842b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", new C13028q(getProperTypeRelatedToStringify, 1), 24);
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return C10085x.f36819a;
    }

    public final int hashCode() {
        return this.f78843c;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        AbstractC0422m abstractC0422mMo3338j = this.f78842b.iterator().next().mo25157n0().mo3338j();
        C19981l.m26524f(abstractC0422mMo3338j, "getBuiltIns(...)");
        return abstractC0422mMo3338j;
    }

    public final String toString() {
        return m29963g(C23605x.f78840a);
    }
}
