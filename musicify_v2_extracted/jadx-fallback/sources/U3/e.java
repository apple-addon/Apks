package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Tf.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U3.n f21915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3.n.d f21916b;

    public /* synthetic */ e(U3.n r1, U3.n.d r2) {
            r0 = this;
            r0.<init>()
            r0.f21915a = r1
            r0.f21916b = r2
            return
    }

    @Override // Tf.j
    public final boolean apply(java.lang.Object r11) {
            r10 = this;
            java.lang.String r0 = "audio/ac4"
            r1 = 1
            r2 = 0
            java.lang.String r3 = "audio/eac3-joc"
            r4 = 2
            r5 = -1
            z3.r r11 = (p509z3.r) r11
            U3.n r6 = r10.f21915a
            U3.n$d r10 = r10.f21916b
            boolean r10 = r10.f21984A0
            if (r10 == 0) goto L131
            java.lang.Boolean r10 = r6.f21939j
            if (r10 == 0) goto L1c
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L131
        L1c:
            int r10 = r11.f86885G
            if (r10 == r5) goto L131
            if (r10 <= r4) goto L131
            r10 = 32
            java.lang.String r7 = r11.f86915o
            if (r7 != 0) goto L29
            goto L69
        L29:
            int r8 = r7.hashCode()
            switch(r8) {
                case -2123537834: goto L51;
                case 187078296: goto L46;
                case 187078297: goto L3d;
                case 1504578661: goto L32;
                default: goto L30;
            }
        L30:
            r8 = r5
            goto L59
        L32:
            java.lang.String r8 = "audio/eac3"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L3b
            goto L30
        L3b:
            r8 = 3
            goto L59
        L3d:
            boolean r8 = r7.equals(r0)
            if (r8 != 0) goto L44
            goto L30
        L44:
            r8 = r4
            goto L59
        L46:
            java.lang.String r8 = "audio/ac3"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L4f
            goto L30
        L4f:
            r8 = r1
            goto L59
        L51:
            boolean r8 = r7.equals(r3)
            if (r8 != 0) goto L58
            goto L30
        L58:
            r8 = r2
        L59:
            switch(r8) {
                case 0: goto L5d;
                case 1: goto L5d;
                case 2: goto L5d;
                case 3: goto L5d;
                default: goto L5c;
            }
        L5c:
            goto L69
        L5d:
            int r8 = android.os.Build.VERSION.SDK_INT
            if (r8 < r10) goto L131
            W3.j r8 = r6.f21937h
            if (r8 == 0) goto L131
            boolean r8 = r8.f24738b
            if (r8 == 0) goto L131
        L69:
            int r8 = android.os.Build.VERSION.SDK_INT
            if (r8 < r10) goto L130
            W3.j r10 = r6.f21937h
            if (r10 == 0) goto L130
            boolean r8 = r10.f24738b
            if (r8 == 0) goto L130
            android.media.Spatializer r10 = r10.f24737a
            if (r10 == 0) goto L130
            boolean r10 = W3.e.a(r10)
            if (r10 == 0) goto L130
            W3.j r10 = r6.f21937h
            android.media.Spatializer r10 = r10.f24737a
            if (r10 == 0) goto L130
            boolean r10 = W3.f.a(r10)
            if (r10 == 0) goto L130
            W3.j r10 = r6.f21937h
            z3.f r6 = r6.f21938i
            android.media.Spatializer r8 = r10.f24737a
            if (r8 == 0) goto Le9
            boolean r9 = r10.f24738b
            if (r9 == 0) goto Le9
            boolean r8 = W3.e.a(r8)
            if (r8 == 0) goto Le9
            android.media.Spatializer r8 = r10.f24737a
            if (r8 == 0) goto Le9
            boolean r8 = W3.f.a(r8)
            if (r8 == 0) goto Le9
            boolean r3 = java.util.Objects.equals(r7, r3)
            int r8 = r11.f86885G
            if (r3 == 0) goto Lb6
            r0 = 16
            if (r8 != r0) goto Ld2
            r8 = 12
            goto Ld2
        Lb6:
            java.lang.String r3 = "audio/iamf"
            boolean r3 = java.util.Objects.equals(r7, r3)
            if (r3 == 0) goto Lc2
            if (r8 != r5) goto Ld2
            r8 = 6
            goto Ld2
        Lc2:
            boolean r0 = java.util.Objects.equals(r7, r0)
            if (r0 == 0) goto Ld2
            r0 = 18
            if (r8 == r0) goto Ld0
            r0 = 21
            if (r8 != r0) goto Ld2
        Ld0:
            r8 = 24
        Ld2:
            int r0 = C3.d0.r(r8)
            if (r0 != 0) goto Leb
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "canBeSpatialized() channelMask: CHANNEL_INVALID format: "
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            C3.C1005x.b(r10)
        Le9:
            r10 = r2
            goto L12d
        Leb:
            android.media.AudioFormat$Builder r3 = new android.media.AudioFormat$Builder
            r3.<init>()
            android.media.AudioFormat$Builder r3 = r3.setEncoding(r4)
            android.media.AudioFormat$Builder r0 = r3.setChannelMask(r0)
            int r3 = r11.f86886H
            if (r3 == r5) goto Lff
            r0.setSampleRate(r3)
        Lff:
            android.media.Spatializer r10 = r10.f24737a
            r10.getClass()
            android.media.Spatializer r10 = W3.h.a(r10)
            android.media.AudioAttributes r3 = r6.c()
            android.media.AudioFormat r0 = r0.build()
            boolean r10 = W3.i.a(r10, r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "canBeSpatialized() "
            r0.<init>(r3)
            r0.append(r10)
            java.lang.String r3 = " format: "
            r0.append(r3)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            C3.C1005x.b(r11)
        L12d:
            if (r10 == 0) goto L130
            goto L131
        L130:
            return r2
        L131:
            return r1
    }
}
