package W;

/* JADX INFO: renamed from: W.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2658q {
    public static final java.util.List<java.lang.Integer> a(W.L r10, W.C2638e0 r11, W.C2649k r12) {
            B0.c<W.k$a> r0 = r12.f24520a
            int r0 = r0.f757c
            if (r0 == 0) goto L7
            goto L12
        L7:
            M0.q r0 = r11.f24491a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            bi.x r10 = p042bi.x.f36258a
            return r10
        L12:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            B0.c<W.k$a> r12 = r12.f24520a
            int r1 = r12.f757c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L21
            r1 = r3
            goto L22
        L21:
            r1 = r2
        L22:
            if (r1 == 0) goto L7f
            ui.f r1 = new ui.f
            int r4 = r12.f757c
            java.lang.String r5 = "MutableVector is empty."
            if (r4 == 0) goto L79
            T[] r6 = r12.f755a
            r7 = r6[r2]
            W.k$a r7 = (W.C2649k.a) r7
            int r7 = r7.f24521a
            r8 = r2
        L35:
            if (r8 >= r4) goto L43
            r9 = r6[r8]
            W.k$a r9 = (W.C2649k.a) r9
            int r9 = r9.f24521a
            if (r9 >= r7) goto L40
            r7 = r9
        L40:
            int r8 = r8 + 1
            goto L35
        L43:
            if (r7 < 0) goto L46
            goto L4b
        L46:
            java.lang.String r4 = "negative minIndex"
            R.d.a(r4)
        L4b:
            int r4 = r12.f757c
            if (r4 == 0) goto L73
            T[] r12 = r12.f755a
            r5 = r12[r2]
            W.k$a r5 = (W.C2649k.a) r5
            int r5 = r5.f24522b
            r6 = r2
        L58:
            if (r6 >= r4) goto L66
            r8 = r12[r6]
            W.k$a r8 = (W.C2649k.a) r8
            int r8 = r8.f24522b
            if (r8 <= r5) goto L63
            r5 = r8
        L63:
            int r6 = r6 + 1
            goto L58
        L66:
            int r12 = r10.getItemCount()
            int r12 = r12 - r3
            int r12 = java.lang.Math.min(r5, r12)
            r1.<init>(r7, r12, r3)
            goto L81
        L73:
            java.util.NoSuchElementException r10 = new java.util.NoSuchElementException
            r10.<init>(r5)
            throw r10
        L79:
            java.util.NoSuchElementException r10 = new java.util.NoSuchElementException
            r10.<init>(r5)
            throw r10
        L7f:
            ui.f r1 = p425ui.f.f76983d
        L81:
            M0.q r12 = r11.f24491a
            int r12 = r12.size()
        L87:
            if (r2 >= r12) goto Lb6
            java.lang.Object r3 = r11.get(r2)
            W.e0$a r3 = (W.C2638e0.a) r3
            java.lang.Object r4 = r3.getKey()
            int r3 = r3.getIndex()
            int r3 = G.b.j(r3, r10, r4)
            int r4 = r1.f76976a
            int r5 = r1.f76977b
            if (r3 > r5) goto La4
            if (r4 > r3) goto La4
            goto Lb3
        La4:
            if (r3 < 0) goto Lb3
            int r4 = r10.getItemCount()
            if (r3 >= r4) goto Lb3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
        Lb3:
            int r2 = r2 + 1
            goto L87
        Lb6:
            int r10 = r1.f76976a
            int r11 = r1.f76977b
            if (r10 > r11) goto Lc8
        Lbc:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            r0.add(r12)
            if (r10 == r11) goto Lc8
            int r10 = r10 + 1
            goto Lbc
        Lc8:
            return r0
    }
}
