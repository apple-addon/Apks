package p622ed;

import p108F.C1199a;

/* JADX INFO: renamed from: ed.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18269b<K, V> extends C1199a<K, V> {

    /* JADX INFO: renamed from: g */
    public int f58739g;

    @Override // p108F.C1202b0, java.util.Map
    public final void clear() {
        this.f58739g = 0;
        super.clear();
    }

    @Override // p108F.C1202b0, java.util.Map
    public final int hashCode() {
        if (this.f58739g == 0) {
            this.f58739g = super.hashCode();
        }
        return this.f58739g;
    }

    @Override // p108F.C1202b0
    /* JADX INFO: renamed from: i */
    public final void mo2096i(C1199a c1199a) {
        this.f58739g = 0;
        super.mo2096i(c1199a);
    }

    @Override // p108F.C1202b0
    /* JADX INFO: renamed from: j */
    public final V mo2097j(int i10) {
        this.f58739g = 0;
        return (V) super.mo2097j(i10);
    }

    @Override // p108F.C1202b0
    /* JADX INFO: renamed from: k */
    public final V mo2098k(int i10, V v9) {
        this.f58739g = 0;
        return (V) super.mo2098k(i10, v9);
    }

    @Override // p108F.C1202b0, java.util.Map
    public final V put(K k10, V v9) {
        this.f58739g = 0;
        return (V) super.put(k10, v9);
    }
}
