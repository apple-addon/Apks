package p757m1;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: m1.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lm1/C;", "Lo1/Y;", "Lm1/E;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C20462C extends AbstractC20986Y<C20466E> {

    /* JADX INFO: renamed from: a */
    public final Object f66475a;

    public C20462C(Object obj) {
        this.f66475a = obj;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C20466E c20466e = new C20466E();
        c20466e.f66476L = this.f66475a;
        return c20466e;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C20466E) cVar).f66476L = this.f66475a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20462C) && C19981l.m26521c(this.f66475a, ((C20462C) obj).f66475a);
    }

    public final int hashCode() {
        return this.f66475a.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f66475a + ')';
    }
}
