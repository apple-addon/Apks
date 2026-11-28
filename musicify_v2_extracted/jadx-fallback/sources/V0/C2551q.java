package V0;

/* JADX INFO: renamed from: V0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2551q {
    public static final long a(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = V0.l0.f23289c
            return r4
    }

    public static java.lang.String b(int r1) {
            if (r1 != 0) goto L5
            java.lang.String r1 = "Clear"
            return r1
        L5:
            r0 = 1
            if (r1 != r0) goto Lb
            java.lang.String r1 = "Src"
            return r1
        Lb:
            r0 = 2
            if (r1 != r0) goto L11
            java.lang.String r1 = "Dst"
            return r1
        L11:
            r0 = 3
            if (r1 != r0) goto L17
            java.lang.String r1 = "SrcOver"
            return r1
        L17:
            r0 = 4
            if (r1 != r0) goto L1d
            java.lang.String r1 = "DstOver"
            return r1
        L1d:
            r0 = 5
            if (r1 != r0) goto L23
            java.lang.String r1 = "SrcIn"
            return r1
        L23:
            r0 = 6
            if (r1 != r0) goto L29
            java.lang.String r1 = "DstIn"
            return r1
        L29:
            r0 = 7
            if (r1 != r0) goto L2f
            java.lang.String r1 = "SrcOut"
            return r1
        L2f:
            r0 = 8
            if (r1 != r0) goto L36
            java.lang.String r1 = "DstOut"
            return r1
        L36:
            r0 = 9
            if (r1 != r0) goto L3d
            java.lang.String r1 = "SrcAtop"
            return r1
        L3d:
            r0 = 10
            if (r1 != r0) goto L44
            java.lang.String r1 = "DstAtop"
            return r1
        L44:
            r0 = 11
            if (r1 != r0) goto L4b
            java.lang.String r1 = "Xor"
            return r1
        L4b:
            r0 = 12
            if (r1 != r0) goto L52
            java.lang.String r1 = "Plus"
            return r1
        L52:
            r0 = 13
            if (r1 != r0) goto L59
            java.lang.String r1 = "Modulate"
            return r1
        L59:
            r0 = 14
            if (r1 != r0) goto L60
            java.lang.String r1 = "Screen"
            return r1
        L60:
            r0 = 15
            if (r1 != r0) goto L67
            java.lang.String r1 = "Overlay"
            return r1
        L67:
            r0 = 16
            if (r1 != r0) goto L6e
            java.lang.String r1 = "Darken"
            return r1
        L6e:
            r0 = 17
            if (r1 != r0) goto L75
            java.lang.String r1 = "Lighten"
            return r1
        L75:
            r0 = 18
            if (r1 != r0) goto L7c
            java.lang.String r1 = "ColorDodge"
            return r1
        L7c:
            r0 = 19
            if (r1 != r0) goto L83
            java.lang.String r1 = "ColorBurn"
            return r1
        L83:
            r0 = 20
            if (r1 != r0) goto L8a
            java.lang.String r1 = "HardLight"
            return r1
        L8a:
            r0 = 21
            if (r1 != r0) goto L91
            java.lang.String r1 = "Softlight"
            return r1
        L91:
            r0 = 22
            if (r1 != r0) goto L98
            java.lang.String r1 = "Difference"
            return r1
        L98:
            r0 = 23
            if (r1 != r0) goto L9f
            java.lang.String r1 = "Exclusion"
            return r1
        L9f:
            r0 = 24
            if (r1 != r0) goto La6
            java.lang.String r1 = "Multiply"
            return r1
        La6:
            r0 = 25
            if (r1 != r0) goto Lad
            java.lang.String r1 = "Hue"
            return r1
        Lad:
            r0 = 26
            if (r1 != r0) goto Lb4
            java.lang.String r1 = "Saturation"
            return r1
        Lb4:
            r0 = 27
            if (r1 != r0) goto Lbb
            java.lang.String r1 = "Color"
            return r1
        Lbb:
            r0 = 28
            if (r1 != r0) goto Lc2
            java.lang.String r1 = "Luminosity"
            return r1
        Lc2:
            java.lang.String r1 = "Unknown"
            return r1
    }
}
