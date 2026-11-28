package J3;

/* JADX INFO: renamed from: J3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1340h implements C3.C1004w.a, Z3.r, com.airbnb.epoxy.g0, Tf.e {
    public static java.lang.String b(java.lang.StringBuilder r0, boolean r1, java.lang.String r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r3) {
            r2 = this;
            z3.Q$a r3 = (z3.Q.a) r3
            r3.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            z3.N r0 = r3.f86682b
            android.os.Bundle r0 = r0.d()
            java.lang.String r1 = z3.Q.a.f86677f
            r2.putBundle(r1, r0)
            java.lang.String r0 = z3.Q.a.f86678g
            int[] r1 = r3.f86684d
            r2.putIntArray(r0, r1)
            java.lang.String r0 = z3.Q.a.f86679h
            boolean[] r1 = r3.f86685e
            r2.putBooleanArray(r0, r1)
            java.lang.String r0 = z3.Q.a.f86680i
            boolean r3 = r3.f86683c
            r2.putBoolean(r0, r3)
            return r2
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            a4.a r2 = new a4.a
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            com.apple.android.music.profiles.BaseProfileEpoxyController.s(r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
