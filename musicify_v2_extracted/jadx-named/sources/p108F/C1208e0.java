package p108F;

import bi.AbstractC10052D;

/* JADX INFO: renamed from: F.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1208e0 extends AbstractC10052D {

    /* JADX INFO: renamed from: a */
    public int f3624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1204c0<Object> f3625b;

    public C1208e0(C1204c0<Object> c1204c0) {
        this.f3625b = c1204c0;
    }

    @Override // bi.AbstractC10052D
    /* JADX INFO: renamed from: a */
    public final int mo2110a() {
        int i10 = this.f3624a;
        this.f3624a = i10 + 1;
        return this.f3625b.m2105f(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3624a < this.f3625b.m2107h();
    }
}
