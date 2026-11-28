package p903uj;

import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p127Fi.C1443i;
import p127Fi.InterfaceC1441g;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: uj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23579h extends AbstractC23559U<C23579h> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1441g f78809a;

    public C23579h(InterfaceC1441g annotations) {
        C19981l.m26525g(annotations, "annotations");
        this.f78809a = annotations;
    }

    @Override // p903uj.AbstractC23559U
    /* JADX INFO: renamed from: a */
    public final C23579h mo29893a(AbstractC23559U abstractC23559U) {
        C23579h c23579h = (C23579h) abstractC23559U;
        return c23579h == null ? this : new C23579h(C1443i.m2485e(this.f78809a, c23579h.f78809a));
    }

    @Override // p903uj.AbstractC23559U
    /* JADX INFO: renamed from: b */
    public final InterfaceC23815d<? extends C23579h> mo29894b() {
        return C19965G.f64588a.mo26494b(C23579h.class);
    }

    @Override // p903uj.AbstractC23559U
    /* JADX INFO: renamed from: c */
    public final C23579h mo29895c(AbstractC23559U abstractC23559U) {
        if (C19981l.m26521c((C23579h) abstractC23559U, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C23579h) {
            return C19981l.m26521c(((C23579h) obj).f78809a, this.f78809a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f78809a.hashCode();
    }
}
