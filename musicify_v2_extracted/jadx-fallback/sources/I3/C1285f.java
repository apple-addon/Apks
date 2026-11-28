package I3;

/* JADX INFO: renamed from: I3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1285f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p509z3.r f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p509z3.r f7058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7060e;

    public C1285f(java.lang.String r3, p509z3.r r4, p509z3.r r5, int r6, int r7) {
            r2 = this;
            r2.<init>()
            r0 = 1
            if (r6 == 0) goto Lb
            if (r7 != 0) goto L9
            goto Lb
        L9:
            r1 = 0
            goto Lc
        Lb:
            r1 = r0
        Lc:
            F3.m.n(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            r0 = r0 ^ r1
            F3.m.n(r0)
            r2.f7056a = r3
            r4.getClass()
            r2.f7057b = r4
            r5.getClass()
            r2.f7058c = r5
            r2.f7059d = r6
            r2.f7060e = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3d
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<I3.f> r3 = I3.C1285f.class
            if (r3 == r2) goto L10
            goto L3d
        L10:
            I3.f r5 = (I3.C1285f) r5
            int r2 = r4.f7059d
            int r3 = r5.f7059d
            if (r2 != r3) goto L3d
            int r2 = r4.f7060e
            int r3 = r5.f7060e
            if (r2 != r3) goto L3d
            java.lang.String r2 = r4.f7056a
            java.lang.String r3 = r5.f7056a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3d
            z3.r r2 = r4.f7057b
            z3.r r3 = r5.f7057b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3d
            z3.r r4 = r4.f7058c
            z3.r r5 = r5.f7058c
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L3d
            return r0
        L3d:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.f7059d
            int r0 = r0 + r1
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f7060e
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.f7056a
            int r0 = J3.C.a(r0, r1, r2)
            z3.r r2 = r3.f7057b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            z3.r r3 = r3.f7058c
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r10.f7060e
            r2 = r1 & 1
            if (r2 == 0) goto L10
            java.lang.String r2 = "Reuse not implemented"
            r0.add(r2)
        L10:
            r2 = r1 & 2
            if (r2 == 0) goto L19
            java.lang.String r2 = "Workaround"
            r0.add(r2)
        L19:
            r2 = r1 & 4
            if (r2 == 0) goto L22
            java.lang.String r2 = "App override"
            r0.add(r2)
        L22:
            r2 = r1 & 8
            java.lang.String r3 = " -> "
            z3.r r4 = r10.f7058c
            z3.r r5 = r10.f7057b
            if (r2 == 0) goto L47
            java.lang.String r2 = r5.f86915o
            java.lang.String r6 = r4.f86915o
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "MimeType "
            r7.<init>(r8)
            r7.append(r2)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r0.add(r2)
        L47:
            r2 = r1 & 16
            if (r2 == 0) goto L6e
            float r2 = r5.f86925z
            java.lang.String r2 = java.lang.String.valueOf(r2)
            float r6 = r4.f86925z
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Operating rate "
            r7.<init>(r8)
            r7.append(r2)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r0.add(r2)
        L6e:
            r2 = r1 & 32
            if (r2 == 0) goto L77
            java.lang.String r2 = "Initialization data"
            r0.add(r2)
        L77:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L80
            java.lang.String r2 = "DRM session"
            r0.add(r2)
        L80:
            r2 = r1 & 64
            if (r2 == 0) goto La7
            int r2 = r5.f86916p
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r6 = r4.f86916p
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Max input size exceeded "
            r7.<init>(r8)
            r7.append(r2)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r0.add(r2)
        La7:
            r2 = r1 & 256(0x100, float:3.59E-43)
            java.lang.String r6 = "x"
            if (r2 == 0) goto Lf0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r7 = r5.f86922v
            r2.append(r7)
            r2.append(r6)
            int r7 = r5.w
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r4.f86922v
            r7.append(r8)
            r7.append(r6)
            int r8 = r4.w
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Max resolution exceeded "
            r8.<init>(r9)
            r8.append(r2)
            r8.append(r3)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            r0.add(r2)
        Lf0:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L137
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r7 = r5.f86922v
            r2.append(r7)
            r2.append(r6)
            int r7 = r5.w
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r4.f86922v
            r7.append(r8)
            r7.append(r6)
            int r6 = r4.w
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Resolution "
            r7.<init>(r8)
            r7.append(r2)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r0.add(r2)
        L137:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L15e
            int r2 = r5.f86879A
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r6 = r4.f86879A
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Rotation "
            r7.<init>(r8)
            r7.append(r2)
            r7.append(r3)
            r7.append(r6)
            java.lang.String r2 = r7.toString()
            r0.add(r2)
        L15e:
            r2 = r1 & 2048(0x800, float:2.87E-42)
            java.lang.String r6 = ""
            if (r2 == 0) goto L18f
            z3.l r2 = r5.f86883E
            if (r2 == 0) goto L16d
            java.lang.String r2 = r2.toString()
            goto L16e
        L16d:
            r2 = r6
        L16e:
            z3.l r7 = r4.f86883E
            if (r7 == 0) goto L177
            java.lang.String r7 = r7.toString()
            goto L178
        L177:
            r7 = r6
        L178:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Color info "
            r8.<init>(r9)
            r8.append(r2)
            r8.append(r3)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            r0.add(r2)
        L18f:
            r2 = r1 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L1b6
            int r2 = r5.f86885G
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r7 = r4.f86885G
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Channel count"
            r8.<init>(r9)
            r8.append(r2)
            r8.append(r3)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            r0.add(r2)
        L1b6:
            r2 = r1 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L1dd
            int r2 = r5.f86886H
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r4 = r4.f86886H
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Sample rate"
            r5.<init>(r7)
            r5.append(r2)
            r5.append(r3)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            r0.add(r2)
        L1dd:
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L1e6
            java.lang.String r2 = "Audio encoding"
            r0.add(r2)
        L1e6:
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L1f1
            java.lang.String r1 = "Audio bypass possible"
            r0.add(r1)
        L1f1:
            int r1 = r10.f7059d
            if (r1 == 0) goto L208
            r2 = 1
            if (r1 == r2) goto L205
            r2 = 2
            if (r1 == r2) goto L202
            r2 = 3
            if (r1 == r2) goto L1ff
            goto L20a
        L1ff:
            java.lang.String r6 = "Yes without reconfiguration"
            goto L20a
        L202:
            java.lang.String r6 = "Yes with reconfiguration"
            goto L20a
        L205:
            java.lang.String r6 = "Yes with flush"
            goto L20a
        L208:
            java.lang.String r6 = "No"
        L20a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DecoderReuseEvaluation(decoderName='"
            r1.<init>(r2)
            java.lang.String r10 = r10.f7056a
            java.lang.String r2 = "' result="
            java.lang.String r3 = ", reasons=["
            G4.A.c(r1, r10, r2, r6, r3)
            java.util.stream.Stream r10 = r0.stream()
            java.util.stream.Collector r0 = java.util.stream.Collectors.joining()
            java.lang.Object r10 = r10.collect(r0)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r0 = "])"
            java.lang.String r10 = J3.B.a(r1, r10, r0)
            return r10
    }
}
