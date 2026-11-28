package p402T4;

import androidx.recyclerview.widget.C9444m;

/* JADX INFO: renamed from: T4.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6322h0 extends C9444m.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC6320g0<Object> f21258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6320g0<Object> f21259b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9444m.e<Object> f21260c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f21261d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21262e;

    public C6322h0(InterfaceC6320g0<Object> interfaceC6320g0, InterfaceC6320g0<Object> interfaceC6320g1, C9444m.e<Object> eVar, int i10, int i11) {
        this.f21258a = interfaceC6320g0;
        this.f21259b = interfaceC6320g1;
        this.f21260c = eVar;
        this.f21261d = i10;
        this.f21262e = i11;
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: a */
    public final boolean mo8634a(int i10, int i11) {
        Object item = this.f21258a.getItem(i10);
        Object item2 = this.f21259b.getItem(i11);
        if (item == item2) {
            return true;
        }
        return this.f21260c.mo13735a(item, item2);
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: b */
    public final boolean mo8635b(int i10, int i11) {
        Object item = this.f21258a.getItem(i10);
        Object item2 = this.f21259b.getItem(i11);
        if (item == item2) {
            return true;
        }
        return this.f21260c.mo13736b(item, item2);
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: c */
    public final Object mo8636c(int i10, int i11) {
        Object item = this.f21258a.getItem(i10);
        Object item2 = this.f21259b.getItem(i11);
        return item == item2 ? Boolean.TRUE : this.f21260c.mo13737c(item, item2);
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: d */
    public final int mo8637d() {
        return this.f21262e;
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: e */
    public final int mo8638e() {
        return this.f21261d;
    }
}
