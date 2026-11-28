package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3705p0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f44752b;

    public /* synthetic */ C3705p0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44751a = r2
            r0.f44752b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            int r0 = r11.f44751a
            switch(r0) {
                case 0: goto L99;
                case 1: goto L8a;
                default: goto L5;
            }
        L5:
            java.lang.Object r11 = r11.f44752b
            yi.p r11 = (p503yi.AbstractC6943p) r11
            Ei.b r0 = r11.r()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r11.u()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L4c
            Ei.X r2 = p503yi.p0.g(r0)
            if (r2 == 0) goto L31
            yi.V r5 = new yi.V
            vi.k$a r6 = vi.k.a.INSTANCE
            yi.n r7 = new yi.n
            r7.<init>(r2)
            r5.<init>(r11, r4, r6, r7)
            r1.add(r5)
            r2 = r3
            goto L32
        L31:
            r2 = r4
        L32:
            Ei.X r5 = r0.O()
            if (r5 == 0) goto L4d
            yi.V r6 = new yi.V
            int r7 = r2 + 1
            vi.k$a r8 = vi.k.a.EXTENSION_RECEIVER
            Bi.n r9 = new Bi.n
            r10 = 2
            r9.<init>(r5, r10)
            r6.<init>(r11, r2, r8, r9)
            r1.add(r6)
            r2 = r7
            goto L4d
        L4c:
            r2 = r4
        L4d:
            java.util.List r5 = r0.g()
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
        L57:
            if (r4 >= r5) goto L6e
            yi.V r6 = new yi.V
            int r7 = r2 + 1
            vi.k$a r8 = vi.k.a.VALUE
            yi.o r9 = new yi.o
            r9.<init>(r0, r4)
            r6.<init>(r11, r2, r8, r9)
            r1.add(r6)
            int r4 = r4 + 1
            r2 = r7
            goto L57
        L6e:
            boolean r11 = r11.t()
            if (r11 == 0) goto L86
            boolean r11 = r0 instanceof Pi.a
            if (r11 == 0) goto L86
            int r11 = r1.size()
            if (r11 <= r3) goto L86
            yi.p$a r11 = new yi.p$a
            r11.<init>()
            p042bi.s.P(r1, r11)
        L86:
            r1.trimToSize()
            return r1
        L8a:
            java.lang.Object r11 = r11.f44752b
            oi.a r11 = (p308oi.a) r11
            java.lang.Object r11 = r11.invoke()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Set r11 = p042bi.v.R0(r11)
            return r11
        L99:
            java.lang.Object r11 = r11.f44752b
            com.apple.android.music.collection.mediaapi.fragment.U0 r11 = (com.apple.android.music.collection.mediaapi.fragment.U0) r11
            r11.invoke()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
