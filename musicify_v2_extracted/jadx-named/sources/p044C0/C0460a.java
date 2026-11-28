package p044C0;

import bi.AbstractC10064c;
import java.util.List;
import p066D0.AbstractC0733c;
import p899ue.C23512a;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0460a<E> extends AbstractC10064c<E> {

    /* JADX INFO: renamed from: a */
    public final AbstractC0733c f1545a;

    /* JADX INFO: renamed from: b */
    public final int f1546b;

    /* JADX INFO: renamed from: c */
    public final int f1547c;

    public C0460a(AbstractC0733c abstractC0733c, int i10, int i11) {
        this.f1545a = abstractC0733c;
        this.f1546b = i10;
        C23512a.m29826f(i10, i11, abstractC0733c.mo822d());
        this.f1547c = i11 - i10;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f1547c;
    }

    @Override // java.util.List
    public final E get(int i10) {
        C23512a.m29823c(i10, this.f1547c);
        return this.f1545a.get(this.f1546b + i10);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final List subList(int i10, int i11) {
        C23512a.m29826f(i10, i11, this.f1547c);
        int i12 = this.f1546b;
        return new C0460a(this.f1545a, i10 + i12, i12 + i11);
    }
}
