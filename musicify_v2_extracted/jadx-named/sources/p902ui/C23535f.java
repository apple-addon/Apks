package p902ui;

/* JADX INFO: renamed from: ui.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23535f extends C23533d implements InterfaceC23532c<Integer> {

    /* JADX INFO: renamed from: d */
    public static final C23535f f78739d = new C23535f(1, 0, 1);

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: e */
    public final Comparable mo29855e() {
        return Integer.valueOf(this.f78732a);
    }

    @Override // p902ui.C23533d
    public final boolean equals(Object obj) {
        if (!(obj instanceof C23535f)) {
            return false;
        }
        if (isEmpty() && ((C23535f) obj).isEmpty()) {
            return true;
        }
        C23535f c23535f = (C23535f) obj;
        if (this.f78732a == c23535f.f78732a) {
            return this.f78733b == c23535f.f78733b;
        }
        return false;
    }

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: f */
    public final Comparable mo29856f() {
        return Integer.valueOf(this.f78733b);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29857g(int i10) {
        return this.f78732a <= i10 && i10 <= this.f78733b;
    }

    @Override // p902ui.C23533d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f78732a * 31) + this.f78733b;
    }

    @Override // p902ui.C23533d, p902ui.InterfaceC23532c
    public final boolean isEmpty() {
        return this.f78732a > this.f78733b;
    }

    @Override // p902ui.C23533d
    public final String toString() {
        return this.f78732a + ".." + this.f78733b;
    }
}
