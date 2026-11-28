package p539a0;

import p295O1.InterfaceC4289c;
import p356R.C4907d;
import p419U0.C6546f;

/* JADX INFO: renamed from: a0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8362e implements InterfaceC8359b {

    /* JADX INFO: renamed from: a */
    public final float f29042a;

    public C8362e(float f10) {
        this.f29042a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            C4907d.m7139a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p539a0.InterfaceC8359b
    /* JADX INFO: renamed from: a */
    public final float mo10883a(long j10, InterfaceC4289c interfaceC4289c) {
        return (this.f29042a / 100.0f) * C6546f.m8834c(j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8362e) && Float.compare(this.f29042a, ((C8362e) obj).f29042a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f29042a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f29042a + "%)";
    }
}
