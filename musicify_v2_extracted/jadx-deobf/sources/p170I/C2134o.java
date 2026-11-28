package p170I;

/* JADX INFO: renamed from: I.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2134o extends AbstractC2146s {

    /* JADX INFO: renamed from: a */
    public float f6875a;

    /* JADX INFO: renamed from: b */
    public final int f6876b = 1;

    public C2134o(float f10) {
        this.f6875a = f10;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: a */
    public final float mo3514a(int i10) {
        if (i10 == 0) {
            return this.f6875a;
        }
        return 0.0f;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: b */
    public final int mo3515b() {
        return this.f6876b;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: c */
    public final AbstractC2146s mo3516c() {
        return new C2134o(0.0f);
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: d */
    public final void mo3517d() {
        this.f6875a = 0.0f;
    }

    @Override // p170I.AbstractC2146s
    /* JADX INFO: renamed from: e */
    public final void mo3518e(float f10, int i10) {
        if (i10 == 0) {
            this.f6875a = f10;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2134o) && ((C2134o) obj).f6875a == this.f6875a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6875a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f6875a;
    }
}
