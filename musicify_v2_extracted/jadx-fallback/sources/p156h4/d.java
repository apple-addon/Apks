package p156h4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f59052a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f59053b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f59054c = null;

    static {
            java.lang.String r0 = "Camera:MicroVideo"
            java.lang.String r1 = "GCamera:MicroVideo"
            java.lang.String r2 = "Camera:MotionPhoto"
            java.lang.String r3 = "GCamera:MotionPhoto"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            p156h4.d.f59052a = r0
            java.lang.String r0 = "Camera:MicroVideoPresentationTimestampUs"
            java.lang.String r1 = "GCamera:MicroVideoPresentationTimestampUs"
            java.lang.String r2 = "Camera:MotionPhotoPresentationTimestampUs"
            java.lang.String r3 = "GCamera:MotionPhotoPresentationTimestampUs"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            p156h4.d.f59053b = r0
            java.lang.String r0 = "Camera:MicroVideoOffset"
            java.lang.String r1 = "GCamera:MicroVideoOffset"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            p156h4.d.f59054c = r0
            return
    }

    public static p156h4.c a(java.lang.String r21) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            r0 = 1
            org.xmlpull.v1.XmlPullParserFactory r1 = org.xmlpull.v1.XmlPullParserFactory.newInstance()
            org.xmlpull.v1.XmlPullParser r1 = r1.newPullParser()
            java.io.StringReader r2 = new java.io.StringReader
            r3 = r21
            r2.<init>(r3)
            r1.setInput(r2)
            r1.next()
            java.lang.String r2 = "x:xmpmeta"
            boolean r3 = C3.o0.c(r1, r2)
            r4 = 0
            if (r3 == 0) goto Lcd
            Uf.E$b r3 = Uf.E.f22670b
            Uf.l0 r3 = Uf.l0.f22820e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r5
        L29:
            r1.next()
            java.lang.String r9 = "rdf:Description"
            boolean r9 = C3.o0.c(r1, r9)
            if (r9 == 0) goto L99
            java.lang.String[] r3 = p156h4.d.f59052a
            r7 = 0
            r8 = r7
        L38:
            r9 = 4
            if (r8 >= r9) goto Lc6
            r10 = r3[r8]
            java.lang.String r10 = C3.o0.a(r1, r10)
            if (r10 == 0) goto L97
            int r3 = java.lang.Integer.parseInt(r10)
            if (r3 != r0) goto Lc6
            java.lang.String[] r3 = p156h4.d.f59053b
            r8 = r7
        L4c:
            if (r8 >= r9) goto L60
            r10 = r3[r8]
            java.lang.String r10 = C3.o0.a(r1, r10)
            if (r10 == 0) goto L62
            long r8 = java.lang.Long.parseLong(r10)
            r10 = -1
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 != 0) goto L64
        L60:
            r8 = r5
            goto L64
        L62:
            int r8 = r8 + r0
            goto L4c
        L64:
            java.lang.String[] r3 = p156h4.d.f59054c
        L66:
            r10 = 2
            if (r7 >= r10) goto L91
            r10 = r3[r7]
            java.lang.String r10 = C3.o0.a(r1, r10)
            if (r10 == 0) goto L8f
            long r13 = java.lang.Long.parseLong(r10)
            h4.c$a r15 = new h4.c$a
            r17 = 0
            r19 = 0
            java.lang.String r16 = "image/jpeg"
            r15.<init>(r16, r17, r19)
            r3 = r15
            h4.c$a r11 = new h4.c$a
            r15 = 0
            java.lang.String r12 = "video/mp4"
            r11.<init>(r12, r13, r15)
            Uf.l0 r3 = Uf.E.F(r3, r11)
            goto L95
        L8f:
            int r7 = r7 + r0
            goto L66
        L91:
            Uf.E$b r3 = Uf.E.f22670b
            Uf.l0 r3 = Uf.l0.f22820e
        L95:
            r7 = r8
            goto Lba
        L97:
            int r8 = r8 + r0
            goto L38
        L99:
            java.lang.String r9 = "Container:Directory"
            boolean r9 = C3.o0.c(r1, r9)
            if (r9 == 0) goto Laa
            java.lang.String r3 = "Container"
            java.lang.String r9 = "Item"
            Uf.l0 r3 = b(r1, r3, r9)
            goto Lba
        Laa:
            java.lang.String r9 = "GContainer:Directory"
            boolean r9 = C3.o0.c(r1, r9)
            if (r9 == 0) goto Lba
            java.lang.String r3 = "GContainer"
            java.lang.String r9 = "GContainerItem"
            Uf.l0 r3 = b(r1, r3, r9)
        Lba:
            boolean r9 = C3.o0.b(r1, r2)
            if (r9 == 0) goto L29
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Lc7
        Lc6:
            return r4
        Lc7:
            h4.c r0 = new h4.c
            r0.<init>(r7, r3)
            return r0
        Lcd:
            java.lang.String r0 = "Couldn't find xmp metadata"
            z3.B r0 = p509z3.B.a(r4, r0)
            throw r0
    }

    public static Uf.l0 b(org.xmlpull.v1.XmlPullParser r12, java.lang.String r13, java.lang.String r14) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            java.lang.String r1 = ":Item"
            java.lang.String r1 = r13.concat(r1)
            java.lang.String r2 = ":Directory"
            java.lang.String r13 = r13.concat(r2)
        L13:
            r12.next()
            boolean r2 = C3.o0.c(r12, r1)
            if (r2 == 0) goto L67
            java.lang.String r2 = ":Mime"
            java.lang.String r2 = r14.concat(r2)
            java.lang.String r3 = ":Semantic"
            java.lang.String r3 = r14.concat(r3)
            java.lang.String r4 = ":Length"
            java.lang.String r4 = r14.concat(r4)
            java.lang.String r5 = ":Padding"
            java.lang.String r5 = r14.concat(r5)
            java.lang.String r7 = C3.o0.a(r12, r2)
            java.lang.String r2 = C3.o0.a(r12, r3)
            java.lang.String r3 = C3.o0.a(r12, r4)
            java.lang.String r4 = C3.o0.a(r12, r5)
            if (r7 == 0) goto L64
            if (r2 != 0) goto L49
            goto L64
        L49:
            h4.c$a r6 = new h4.c$a
            r8 = 0
            if (r3 == 0) goto L54
            long r2 = java.lang.Long.parseLong(r3)
            goto L55
        L54:
            r2 = r8
        L55:
            if (r4 == 0) goto L5b
            long r8 = java.lang.Long.parseLong(r4)
        L5b:
            r10 = r8
            r8 = r2
            r6.<init>(r7, r8, r10)
            r0.c(r6)
            goto L67
        L64:
            Uf.l0 r12 = Uf.l0.f22820e
            return r12
        L67:
            boolean r2 = C3.o0.b(r12, r13)
            if (r2 == 0) goto L13
            Uf.l0 r12 = r0.g()
            return r12
    }
}
