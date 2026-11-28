package p808p1;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: p1.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lp1/b1;", "Lo1/Y;", "Lp1/d1;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C21433b1 extends AbstractC20986Y<C21439d1> {

    /* JADX INFO: renamed from: a */
    public final String f69571a;

    public C21433b1(String str) {
        this.f69571a = str;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C21439d1 c21439d1 = new C21439d1();
        c21439d1.f69586L = this.f69571a;
        return c21439d1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C21439d1) cVar).f69586L = this.f69571a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21433b1)) {
            return false;
        }
        return C19981l.m26521c(this.f69571a, ((C21433b1) obj).f69571a);
    }

    public final int hashCode() {
        return this.f69571a.hashCode();
    }
}
