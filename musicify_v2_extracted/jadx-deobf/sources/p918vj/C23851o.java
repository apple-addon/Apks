package p918vj;

import kotlin.jvm.internal.C19981l;
import p659gj.C18793l;
import p903uj.AbstractC23607z;
import p903uj.C23573e;

/* JADX INFO: renamed from: vj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23851o implements InterfaceC23850n {

    /* JADX INFO: renamed from: c */
    public final AbstractC23843g.a f79690c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23841e f79691d;

    /* JADX INFO: renamed from: e */
    public final C18793l f79692e;

    public C23851o(AbstractC23843g.a kotlinTypeRefiner) {
        AbstractC23841e.a kotlinTypePreparator = AbstractC23841e.a.f79669b;
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        C19981l.m26525g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f79690c = kotlinTypeRefiner;
        this.f79691d = kotlinTypePreparator;
        this.f79692e = new C18793l(C18793l.f60438f, kotlinTypeRefiner, kotlinTypePreparator);
    }

    @Override // p918vj.InterfaceC23850n
    /* JADX INFO: renamed from: a */
    public final C18793l mo30244a() {
        return this.f79692e;
    }

    @Override // p918vj.InterfaceC23850n
    /* JADX INFO: renamed from: b */
    public final AbstractC23843g mo30245b() {
        return this.f79690c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30246c(AbstractC23607z a10, AbstractC23607z b10) {
        C19981l.m26525g(a10, "a");
        C19981l.m26525g(b10, "b");
        return C23573e.m29917e(C23837a.m30184a(false, this.f79691d, this.f79690c, 6), a10.mo29958K0(), b10.mo29958K0());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m30247d(AbstractC23607z subtype, AbstractC23607z supertype) {
        C19981l.m26525g(subtype, "subtype");
        C19981l.m26525g(supertype, "supertype");
        return C23573e.m29921i(C23573e.f78800a, C23837a.m30184a(true, this.f79691d, this.f79690c, 6), subtype.mo29958K0(), supertype.mo29958K0());
    }
}
