package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements p268mh.InterfaceC5504a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5514k f65542a;

    public V(p268mh.C5514k r2) {
            r1 = this;
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f65542a = r2
            return
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(X0.c r11) {
            r10 = this;
            r0 = 1
            java.lang.Object r1 = p268mh.C5516m.f65592a
            mh.k r4 = r10.f65542a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r4, r1)
            mh.z r1 = r4.f65580g0
            boolean r2 = r1.a()
            r3 = 0
            if (r2 == 0) goto L14
            goto L15
        L14:
            r1 = r3
        L15:
            if (r1 != 0) goto L29
            mh.x r1 = r4.f65569V
            mh.z r1 = r1.f65617e
            boolean r2 = r1.a()
            if (r2 == 0) goto L22
            goto L23
        L22:
            r1 = r3
        L23:
            if (r1 != 0) goto L29
            mh.x r1 = r4.f65568U
            mh.z r1 = r1.f65617e
        L29:
            boolean r2 = r1.a()
            if (r2 == 0) goto L30
            goto L31
        L30:
            r1 = r3
        L31:
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L7f
            java.util.List r1 = p268mh.C5516m.h(r4)
            java.lang.Object r1 = p042bi.v.d0(r1)
            mh.z r1 = (p268mh.z) r1
            if (r1 == 0) goto L7b
            float r5 = p268mh.C5516m.f(r4)
            boolean r6 = java.lang.Float.isNaN(r5)
            if (r6 != 0) goto L4c
            goto L4e
        L4c:
            r5 = 0
            float r5 = (float) r5
        L4e:
            V0.v r6 = r1.f65623c
            if (r6 == 0) goto L53
            goto L7c
        L53:
            boolean r7 = java.lang.Float.isNaN(r5)
            if (r7 != 0) goto L5a
            goto L5c
        L5a:
            float r5 = p268mh.C5512i.f65561a
        L5c:
            float r7 = (float) r0
            r8 = 72
            float r8 = (float) r8
            float r5 = r5 / r8
            float r5 = r5 + r7
            long r7 = r1.f65621a
            float r9 = V0.C2558y.d(r7)
            float r9 = r9 * r5
            int r5 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r5 <= 0) goto L6e
            r9 = r2
        L6e:
            long r7 = V0.C2558y.b(r7, r9)
            mh.z r5 = new mh.z
            int r1 = r1.f65622b
            r5.<init>(r7, r1, r6)
            r1 = r5
            goto L7c
        L7b:
            r1 = r3
        L7c:
            if (r1 != 0) goto L7f
            return
        L7f:
            float r5 = r4.f65581h0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lb0
            z0.E1 r2 = p312p1.C5675o0.f67965g
            java.lang.Object r2 = p291o1.C5567i.a(r4, r2)
            V0.I r2 = (V0.I) r2
            Y0.e r3 = r2.c()
            java.lang.String r4 = "layer"
            kotlin.jvm.internal.l.g(r3, r4)     // Catch: java.lang.Throwable -> Laa
            r3.h(r5)     // Catch: java.lang.Throwable -> Laa
            com.apple.android.music.common.views.E r4 = new com.apple.android.music.common.views.E     // Catch: java.lang.Throwable -> Laa
            r4.<init>(r1, r0, r10)     // Catch: java.lang.Throwable -> Laa
            X0.e.t0(r11, r3, r4)     // Catch: java.lang.Throwable -> Laa
            Y0.g.a(r11, r3)     // Catch: java.lang.Throwable -> Laa
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Laa
            r2.a(r3)
            return
        Laa:
            r0 = move-exception
            r10 = r0
            r2.a(r3)
            throw r10
        Lb0:
            mh.q$a r10 = r4.f65582i0
            if (r10 == 0) goto Lb8
            V0.v r3 = p268mh.C5509f.a(r10)
        Lb8:
            r9 = r3
            long r7 = r11.c()
            r5 = 0
            r2 = r11
            r3 = r1
            p268mh.C5507d.c(r2, r3, r4, r5, r7, r9)
            return
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
            r0 = this;
            return
    }
}
