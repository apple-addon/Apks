package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements w4.n.a {
    @Override // w4.n.a
    public final boolean a(p509z3.r r1) {
            r0 = this;
            java.lang.String r0 = r1.f86915o
            java.lang.String r1 = "text/x-ssa"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "text/vtt"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/x-mp4-vtt"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/x-subrip"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/x-quicktime-tx3g"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/pgs"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/vobsub"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/dvbsubs"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 != 0) goto L4d
            java.lang.String r1 = "application/ttml+xml"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L4b
            goto L4d
        L4b:
            r0 = 0
            return r0
        L4d:
            r0 = 1
            return r0
    }

    @Override // w4.n.a
    public final int b(p509z3.r r4) {
            r3 = this;
            r3 = 2
            r0 = 1
            java.lang.String r4 = r4.f86915o
            if (r4 == 0) goto L7f
            r1 = -1
            int r2 = r4.hashCode()
            switch(r2) {
                case -1351681404: goto L6b;
                case -1248334819: goto L60;
                case -1026075066: goto L55;
                case -1004728940: goto L4a;
                case 691401887: goto L3f;
                case 822864842: goto L34;
                case 1157994102: goto L29;
                case 1668750253: goto L1e;
                case 1693976202: goto L10;
                default: goto Le;
            }
        Le:
            goto L75
        L10:
            java.lang.String r2 = "application/ttml+xml"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L1a
            goto L75
        L1a:
            r1 = 8
            goto L75
        L1e:
            java.lang.String r2 = "application/x-subrip"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L27
            goto L75
        L27:
            r1 = 7
            goto L75
        L29:
            java.lang.String r2 = "application/vobsub"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L32
            goto L75
        L32:
            r1 = 6
            goto L75
        L34:
            java.lang.String r2 = "text/x-ssa"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L3d
            goto L75
        L3d:
            r1 = 5
            goto L75
        L3f:
            java.lang.String r2 = "application/x-quicktime-tx3g"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L48
            goto L75
        L48:
            r1 = 4
            goto L75
        L4a:
            java.lang.String r2 = "text/vtt"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L53
            goto L75
        L53:
            r1 = 3
            goto L75
        L55:
            java.lang.String r2 = "application/x-mp4-vtt"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L5e
            goto L75
        L5e:
            r1 = r3
            goto L75
        L60:
            java.lang.String r2 = "application/pgs"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L69
            goto L75
        L69:
            r1 = r0
            goto L75
        L6b:
            java.lang.String r2 = "application/dvbsubs"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L74
            goto L75
        L74:
            r1 = 0
        L75:
            switch(r1) {
                case 0: goto L7e;
                case 1: goto L7e;
                case 2: goto L7e;
                case 3: goto L7d;
                case 4: goto L7c;
                case 5: goto L7b;
                case 6: goto L7a;
                case 7: goto L79;
                case 8: goto L79;
                default: goto L78;
            }
        L78:
            goto L7f
        L79:
            return r0
        L7a:
            return r3
        L7b:
            return r0
        L7c:
            return r3
        L7d:
            return r0
        L7e:
            return r3
        L7f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported MIME type: "
            java.lang.String r4 = A.b.e(r0, r4)
            r3.<init>(r4)
            throw r3
    }

    @Override // w4.n.a
    public final p450w4.n c(p509z3.r r3) {
            r2 = this;
            java.lang.String r2 = r3.f86915o
            if (r2 == 0) goto Laf
            java.util.List<byte[]> r3 = r3.f86918r
            r0 = -1
            int r1 = r2.hashCode()
            switch(r1) {
                case -1351681404: goto L6b;
                case -1248334819: goto L60;
                case -1026075066: goto L55;
                case -1004728940: goto L4a;
                case 691401887: goto L3f;
                case 822864842: goto L34;
                case 1157994102: goto L29;
                case 1668750253: goto L1e;
                case 1693976202: goto L10;
                default: goto Le;
            }
        Le:
            goto L75
        L10:
            java.lang.String r1 = "application/ttml+xml"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L1a
            goto L75
        L1a:
            r0 = 8
            goto L75
        L1e:
            java.lang.String r1 = "application/x-subrip"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L27
            goto L75
        L27:
            r0 = 7
            goto L75
        L29:
            java.lang.String r1 = "application/vobsub"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L32
            goto L75
        L32:
            r0 = 6
            goto L75
        L34:
            java.lang.String r1 = "text/x-ssa"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L3d
            goto L75
        L3d:
            r0 = 5
            goto L75
        L3f:
            java.lang.String r1 = "application/x-quicktime-tx3g"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L48
            goto L75
        L48:
            r0 = 4
            goto L75
        L4a:
            java.lang.String r1 = "text/vtt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L53
            goto L75
        L53:
            r0 = 3
            goto L75
        L55:
            java.lang.String r1 = "application/x-mp4-vtt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L5e
            goto L75
        L5e:
            r0 = 2
            goto L75
        L60:
            java.lang.String r1 = "application/pgs"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L69
            goto L75
        L69:
            r0 = 1
            goto L75
        L6b:
            java.lang.String r1 = "application/dvbsubs"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L74
            goto L75
        L74:
            r0 = 0
        L75:
            switch(r0) {
                case 0: goto La9;
                case 1: goto La3;
                case 2: goto L9d;
                case 3: goto L97;
                case 4: goto L91;
                case 5: goto L8b;
                case 6: goto L85;
                case 7: goto L7f;
                case 8: goto L79;
                default: goto L78;
            }
        L78:
            goto Laf
        L79:
            C4.d r2 = new C4.d
            r2.<init>()
            return r2
        L7f:
            B4.a r2 = new B4.a
            r2.<init>()
            return r2
        L85:
            E4.a r2 = new E4.a
            r2.<init>(r3)
            return r2
        L8b:
            A4.b r2 = new A4.b
            r2.<init>(r3)
            return r2
        L91:
            D4.a r2 = new D4.a
            r2.<init>(r3)
            return r2
        L97:
            F4.g r2 = new F4.g
            r2.<init>()
            return r2
        L9d:
            F4.a r2 = new F4.a
            r2.<init>()
            return r2
        La3:
            z4.a r2 = new z4.a
            r2.<init>()
            return r2
        La9:
            y4.a r2 = new y4.a
            r2.<init>(r3)
            return r2
        Laf:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported MIME type: "
            java.lang.String r2 = A.b.e(r0, r2)
            r3.<init>(r2)
            throw r3
    }
}
