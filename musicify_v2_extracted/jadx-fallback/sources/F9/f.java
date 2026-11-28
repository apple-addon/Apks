package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Dh.g, com.google.android.material.textfield.TextInputLayout.e, C3.C1004w.a, p326pg.d, com.google.android.exoplayer2.extractor.ExtractorsFactory, p521zg.a.InterfaceC0924a {
    public static android.os.Bundle b(int r1, java.lang.String r2) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r0.putInt(r2, r1)
            return r0
    }

    public static void d(int r0, p506z0.InterfaceC6988n r1, int r2, p291o1.InterfaceC5563g.a.b r3) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.t(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.a(r0, r3)
            return
    }

    @Override // p521zg.a.InterfaceC0924a
    public java.lang.Object a(android.util.JsonReader r6) {
            r5 = this;
            r6.beginObject()
            r5 = 0
            r0 = r5
            r1 = r0
        L6:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L70
            java.lang.String r2 = r6.nextName()
            r2.getClass()
            r3 = -1
            int r4 = r2.hashCode()
            switch(r4) {
                case -609862170: goto L32;
                case 3002454: goto L27;
                case 230943785: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L3c
        L1c:
            java.lang.String r4 = "buildId"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L25
            goto L3c
        L25:
            r3 = 2
            goto L3c
        L27:
            java.lang.String r4 = "arch"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L30
            goto L3c
        L30:
            r3 = 1
            goto L3c
        L32:
            java.lang.String r4 = "libraryName"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L3b
            goto L3c
        L3b:
            r3 = 0
        L3c:
            switch(r3) {
                case 0: goto L61;
                case 1: goto L52;
                case 2: goto L43;
                default: goto L3f;
            }
        L3f:
            r6.skipValue()
            goto L6
        L43:
            java.lang.String r1 = r6.nextString()
            if (r1 == 0) goto L4a
            goto L6
        L4a:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null buildId"
            r5.<init>(r6)
            throw r5
        L52:
            java.lang.String r5 = r6.nextString()
            if (r5 == 0) goto L59
            goto L6
        L59:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null arch"
            r5.<init>(r6)
            throw r5
        L61:
            java.lang.String r0 = r6.nextString()
            if (r0 == 0) goto L68
            goto L6
        L68:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "Null libraryName"
            r5.<init>(r6)
            throw r5
        L70:
            r6.endObject()
            if (r5 == 0) goto L80
            if (r0 == 0) goto L80
            if (r1 != 0) goto L7a
            goto L80
        L7a:
            yg.d r6 = new yg.d
            r6.<init>(r5, r0, r1)
            return r6
        L80:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            if (r5 != 0) goto L8c
            java.lang.String r5 = " arch"
            r6.append(r5)
        L8c:
            if (r0 != 0) goto L93
            java.lang.String r5 = " libraryName"
            r6.append(r5)
        L93:
            if (r1 != 0) goto L9a
            java.lang.String r5 = " buildId"
            r6.append(r5)
        L9a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r6 = A3.f.d(r0, r6)
            r5.<init>(r6)
            throw r5
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.mediaservices.utils.b r0 = new com.apple.android.mediaservices.utils.b
            r0.<init>(r1)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Zg.t r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.a(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.wav.WavExtractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
