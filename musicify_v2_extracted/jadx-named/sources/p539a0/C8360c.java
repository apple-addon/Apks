package p539a0;

import p295O1.C4292f;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: a0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8360c implements InterfaceC8359b {

    /* JADX INFO: renamed from: a */
    public final float f29040a;

    public C8360c(float f10) {
        this.f29040a = f10;
    }

    @Override // p539a0.InterfaceC8359b
    /* JADX INFO: renamed from: a */
    public final float mo10883a(long j10, InterfaceC4289c interfaceC4289c) {
        return interfaceC4289c.mo6312A1(this.f29040a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8360c) && C4292f.m6472e(this.f29040a, ((C8360c) obj).f29040a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f29040a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f29040a + ".dp)";
    }
}
