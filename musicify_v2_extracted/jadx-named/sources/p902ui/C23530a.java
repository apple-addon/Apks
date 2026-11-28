package p902ui;

/* JADX INFO: renamed from: ui.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23530a implements InterfaceC23531b<Float> {

    /* JADX INFO: renamed from: a */
    public final float f78730a;

    /* JADX INFO: renamed from: b */
    public final float f78731b;

    public C23530a(float f10, float f11) {
        this.f78730a = f10;
        this.f78731b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p902ui.InterfaceC23531b
    /* JADX INFO: renamed from: d */
    public final boolean mo29854d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: e */
    public final Comparable mo29855e() {
        return Float.valueOf(this.f78730a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C23530a)) {
            return false;
        }
        if (isEmpty() && ((C23530a) obj).isEmpty()) {
            return true;
        }
        C23530a c23530a = (C23530a) obj;
        return this.f78730a == c23530a.f78730a && this.f78731b == c23530a.f78731b;
    }

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: f */
    public final Comparable mo29856f() {
        return Float.valueOf(this.f78731b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Float.hashCode(this.f78731b) + (Float.hashCode(this.f78730a) * 31);
    }

    @Override // p902ui.InterfaceC23532c
    public final boolean isEmpty() {
        return this.f78730a > this.f78731b;
    }

    public final String toString() {
        return this.f78730a + ".." + this.f78731b;
    }
}
