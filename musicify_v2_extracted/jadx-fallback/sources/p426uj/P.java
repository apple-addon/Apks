package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends p426uj.a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f77014c;

    public P(java.util.ArrayList r1) {
            r0 = this;
            r0.f77014c = r1
            r0.<init>()
            return
    }

    @Override // p426uj.a0
    public final p426uj.d0 g(p426uj.Y r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f77014c
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1d
            Ei.h r1 = r2.d()
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor"
            kotlin.jvm.internal.l.e(r1, r2)
            Ei.g0 r1 = (Ei.g0) r1
            uj.O r1 = p426uj.m0.j(r1)
            return r1
        L1d:
            r1 = 0
            return r1
    }
}
