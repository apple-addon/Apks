package p252m1;

/* JADX INFO: renamed from: m1.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5434a0 {
    default int g(p252m1.InterfaceC5474v r10, java.util.List<? extends p252m1.InterfaceC5472u> r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r1) goto L2a
            java.lang.Object r4 = r11.get(r3)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            m1.l r5 = new m1.l
            m1.w r6 = p252m1.EnumC5476w.Min
            m1.x r7 = p252m1.EnumC5478x.Width
            r8 = 0
            r5.<init>(r4, r6, r7, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto L12
        L2a:
            r11 = 7
            long r11 = O1.b.b(r2, r12, r11)
            m1.z r1 = new m1.z
            O1.n r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            m1.b0 r9 = r9.h(r1, r0, r11)
            int r9 = r9.g()
            return r9
    }

    p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r1, java.util.List<? extends p252m1.Z> r2, long r3);

    default int j(p252m1.InterfaceC5474v r10, java.util.List<? extends p252m1.InterfaceC5472u> r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r1) goto L2a
            java.lang.Object r4 = r11.get(r3)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            m1.l r5 = new m1.l
            m1.w r6 = p252m1.EnumC5476w.Min
            m1.x r7 = p252m1.EnumC5478x.Height
            r8 = 0
            r5.<init>(r4, r6, r7, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto L12
        L2a:
            r11 = 13
            long r11 = O1.b.b(r12, r2, r11)
            m1.z r1 = new m1.z
            O1.n r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            m1.b0 r9 = r9.h(r1, r0, r11)
            int r9 = r9.e()
            return r9
    }

    default int k(p252m1.InterfaceC5474v r10, java.util.List<? extends p252m1.InterfaceC5472u> r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r1) goto L2a
            java.lang.Object r4 = r11.get(r3)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            m1.l r5 = new m1.l
            m1.w r6 = p252m1.EnumC5476w.Max
            m1.x r7 = p252m1.EnumC5478x.Height
            r8 = 0
            r5.<init>(r4, r6, r7, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto L12
        L2a:
            r11 = 13
            long r11 = O1.b.b(r12, r2, r11)
            m1.z r1 = new m1.z
            O1.n r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            m1.b0 r9 = r9.h(r1, r0, r11)
            int r9 = r9.e()
            return r9
    }

    default int l(p252m1.InterfaceC5474v r10, java.util.List<? extends p252m1.InterfaceC5472u> r11, int r12) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L12:
            if (r3 >= r1) goto L2a
            java.lang.Object r4 = r11.get(r3)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            m1.l r5 = new m1.l
            m1.w r6 = p252m1.EnumC5476w.Max
            m1.x r7 = p252m1.EnumC5478x.Width
            r8 = 0
            r5.<init>(r4, r6, r7, r8)
            r0.add(r5)
            int r3 = r3 + 1
            goto L12
        L2a:
            r11 = 7
            long r11 = O1.b.b(r2, r12, r11)
            m1.z r1 = new m1.z
            O1.n r2 = r10.getLayoutDirection()
            r1.<init>(r10, r2)
            m1.b0 r9 = r9.h(r1, r0, r11)
            int r9 = r9.g()
            return r9
    }
}
