package p334q4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f69366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f69367b;

    public a(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = Fi.i.o(r1)
            r0.f69366a = r1
            r0.f69367b = r2
            return
    }

    @Override // z3.z.a
    public final void a(z3.y.a r4) {
            r3 = this;
            java.lang.String r0 = r3.f69366a
            r0.getClass()
            java.lang.String r3 = r3.f69367b
            r1 = -1
            int r2 = r0.hashCode()
            switch(r2) {
                case -1935137620: goto L7a;
                case -215998278: goto L6f;
                case -113312716: goto L64;
                case 62359119: goto L59;
                case 67703139: goto L4e;
                case 79833656: goto L43;
                case 428414940: goto L38;
                case 993300766: goto L2d;
                case 1746739798: goto L1f;
                case 1939198791: goto L11;
                default: goto Lf;
            }
        Lf:
            goto L84
        L11:
            java.lang.String r2 = "ARTIST"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L1b
            goto L84
        L1b:
            r1 = 9
            goto L84
        L1f:
            java.lang.String r2 = "ALBUMARTIST"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L29
            goto L84
        L29:
            r1 = 8
            goto L84
        L2d:
            java.lang.String r2 = "DISCNUMBER"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L36
            goto L84
        L36:
            r1 = 7
            goto L84
        L38:
            java.lang.String r2 = "DESCRIPTION"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L41
            goto L84
        L41:
            r1 = 6
            goto L84
        L43:
            java.lang.String r2 = "TITLE"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L4c
            goto L84
        L4c:
            r1 = 5
            goto L84
        L4e:
            java.lang.String r2 = "GENRE"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L57
            goto L84
        L57:
            r1 = 4
            goto L84
        L59:
            java.lang.String r2 = "ALBUM"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L62
            goto L84
        L62:
            r1 = 3
            goto L84
        L64:
            java.lang.String r2 = "TRACKNUMBER"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L6d
            goto L84
        L6d:
            r1 = 2
            goto L84
        L6f:
            java.lang.String r2 = "TOTALDISCS"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L78
            goto L84
        L78:
            r1 = 1
            goto L84
        L7a:
            java.lang.String r2 = "TOTALTRACKS"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L83
            goto L84
        L83:
            r1 = 0
        L84:
            switch(r1) {
                case 0: goto Lb5;
                case 1: goto Lac;
                case 2: goto La3;
                case 3: goto La0;
                case 4: goto L9d;
                case 5: goto L9a;
                case 6: goto L97;
                case 7: goto L8e;
                case 8: goto L8b;
                case 9: goto L88;
                default: goto L87;
            }
        L87:
            goto Lbd
        L88:
            r4.f87204b = r3
            return
        L8b:
            r4.f87206d = r3
            return
        L8e:
            java.lang.Integer r3 = Yf.b.o1(r3)
            if (r3 == 0) goto Lbd
            r4.f87195C = r3
            return
        L97:
            r4.f87209g = r3
            return
        L9a:
            r4.f87203a = r3
            return
        L9d:
            r4.f87197E = r3
            return
        La0:
            r4.f87205c = r3
            return
        La3:
            java.lang.Integer r3 = Yf.b.o1(r3)
            if (r3 == 0) goto Lbd
            r4.f87216o = r3
            return
        Lac:
            java.lang.Integer r3 = Yf.b.o1(r3)
            if (r3 == 0) goto Lbd
            r4.f87196D = r3
            return
        Lb5:
            java.lang.Integer r3 = Yf.b.o1(r3)
            if (r3 == 0) goto Lbd
            r4.f87217p = r3
        Lbd:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<q4.a> r3 = p334q4.a.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            q4.a r5 = (p334q4.a) r5
            java.lang.String r2 = r4.f69366a
            java.lang.String r3 = r5.f69366a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            java.lang.String r4 = r4.f69367b
            java.lang.String r5 = r5.f69367b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f69366a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            java.lang.String r3 = r3.f69367b
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VC: "
            r0.<init>(r1)
            java.lang.String r1 = r2.f69366a
            r0.append(r1)
            java.lang.String r1 = "="
            r0.append(r1)
            java.lang.String r2 = r2.f69367b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
