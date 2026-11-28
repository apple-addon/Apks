package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements b<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76975b;

    public a(float f10, float f11) {
        this.f76974a = f10;
        this.f76975b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p425ui.b
    public final boolean d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    @Override // p425ui.c
    public final Comparable e() {
        return Float.valueOf(this.f76974a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f76974a == aVar.f76974a && this.f76975b == aVar.f76975b;
    }

    @Override // p425ui.c
    public final Comparable f() {
        return Float.valueOf(this.f76975b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Float.hashCode(this.f76975b) + (Float.hashCode(this.f76974a) * 31);
    }

    @Override // p425ui.c
    public final boolean isEmpty() {
        return this.f76974a > this.f76975b;
    }

    public final String toString() {
        return this.f76974a + ".." + this.f76975b;
    }
}
