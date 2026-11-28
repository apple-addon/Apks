package Fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements C3.C1004w.a, J4.G2.e, J4.i4.f, U3.n.g.a, com.airbnb.epoxy.b0, Dh.e, Ve.g, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4380b;

    public /* synthetic */ b(J4.r4 r2) {
            r1 = this;
            r0 = 2
            r1.f4379a = r0
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r1.<init>()
            r1.f4380b = r2
            return
    }

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4379a = r2
            r0.f4380b = r1
            r0.<init>()
            return
    }

    @Override // U3.n.g.a
    public Uf.l0 a(int r9, p509z3.N r10, int[] r11) {
            r8 = this;
            Uf.E$b r0 = Uf.E.f22670b
            Uf.E$a r0 = new Uf.E$a
            r0.<init>()
            r1 = 0
            r5 = r1
        L9:
            int r1 = r10.f86550a
            if (r5 >= r1) goto L23
            U3.n$b r2 = new U3.n$b
            r7 = r11[r5]
            java.lang.Object r1 = r8.f4380b
            r6 = r1
            U3.n$d r6 = (U3.n.d) r6
            r3 = r9
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r0.c(r2)
            int r5 = r5 + 1
            r9 = r3
            r10 = r4
            goto L9
        L23:
            Uf.l0 r8 = r0.g()
            return r8
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            java.lang.Object r2 = r2.f4380b
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ka.c r0 = r2.f49185g
            r1 = 30
            r0.t(r3, r1)
            r2.u1()
            return
    }

    public Fd.c.b b(Fd.c.a r22) {
            r21 = this;
            r0 = r22
            r1 = r21
            java.lang.Object r1 = r1.f4380b
            Fd.c r1 = (Fd.c) r1
            r1.getClass()
            java.lang.String r2 = "TRuntime."
            java.lang.String r3 = "CctTransportBackend"
            java.lang.String r4 = r2.concat(r3)
            r5 = 4
            boolean r4 = android.util.Log.isLoggable(r4, r5)
            java.net.URL r6 = r0.f4388a
            if (r4 == 0) goto L25
            java.lang.Object[] r4 = new java.lang.Object[]{r6}
            java.lang.String r7 = "Making request to: %s"
            java.lang.String.format(r7, r4)
        L25:
            java.net.URLConnection r4 = r6.openConnection()
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4
            r6 = 30000(0x7530, float:4.2039E-41)
            r4.setConnectTimeout(r6)
            int r6 = r1.f4387g
            r4.setReadTimeout(r6)
            r6 = 1
            r4.setDoOutput(r6)
            r6 = 0
            r4.setInstanceFollowRedirects(r6)
            java.lang.String r6 = "POST"
            r4.setRequestMethod(r6)
            java.lang.String r6 = "User-Agent"
            java.lang.String r7 = "datatransport/3.3.0 android/"
            r4.setRequestProperty(r6, r7)
            java.lang.String r6 = "Content-Encoding"
            java.lang.String r7 = "gzip"
            r4.setRequestProperty(r6, r7)
            java.lang.String r8 = "Content-Type"
            java.lang.String r9 = "application/json"
            r4.setRequestProperty(r8, r9)
            java.lang.String r9 = "Accept-Encoding"
            r4.setRequestProperty(r9, r7)
            java.lang.String r9 = r0.f4390c
            if (r9 == 0) goto L65
            java.lang.String r10 = "X-Goog-Api-Key"
            r4.setRequestProperty(r10, r9)
        L65:
            r12 = 0
            java.io.OutputStream r13 = r4.getOutputStream()     // Catch: java.lang.Throwable -> Lac java.lang.Throwable -> L176
            java.util.zip.GZIPOutputStream r14 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L15b
            r14.<init>(r13)     // Catch: java.lang.Throwable -> L15b
            Ck.q0 r1 = r1.f4381a     // Catch: java.lang.Throwable -> L160
            Gd.d r0 = r0.f4389b     // Catch: java.lang.Throwable -> L160
            java.io.BufferedWriter r15 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L160
            java.io.OutputStreamWriter r9 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L160
            r9.<init>(r14)     // Catch: java.lang.Throwable -> L160
            r15.<init>(r9)     // Catch: java.lang.Throwable -> L160
            r16 = r15
            Kg.e r15 = new Kg.e     // Catch: java.lang.Throwable -> L160
            java.lang.Object r1 = r1.f2390a     // Catch: java.lang.Throwable -> L160
            Kg.d r1 = (Kg.d) r1     // Catch: java.lang.Throwable -> L160
            java.util.HashMap r9 = r1.f11014a     // Catch: java.lang.Throwable -> L160
            java.util.HashMap r10 = r1.f11015b     // Catch: java.lang.Throwable -> L160
            Kg.a r11 = r1.f11016c     // Catch: java.lang.Throwable -> L160
            boolean r1 = r1.f11017d     // Catch: java.lang.Throwable -> L160
            r20 = r1
            r17 = r9
            r18 = r10
            r19 = r11
            r15.<init>(r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> L160
            r15.h(r0)     // Catch: java.lang.Throwable -> L160
            r15.j()     // Catch: java.lang.Throwable -> L160
            android.util.JsonWriter r0 = r15.f11020b     // Catch: java.lang.Throwable -> L160
            r0.flush()     // Catch: java.lang.Throwable -> L160
            r14.close()     // Catch: java.lang.Throwable -> L15b
            if (r13 == 0) goto Lb1
            r13.close()     // Catch: java.lang.Throwable -> Lac java.lang.Throwable -> Lac java.lang.Throwable -> L176 java.lang.Throwable -> L176
            goto Lb1
        Lac:
            r1 = 6
            r4 = 0
            goto L188
        Lb1:
            int r0 = r4.getResponseCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = r2.concat(r3)
            boolean r2 = android.util.Log.isLoggable(r2, r5)
            if (r2 == 0) goto Lcc
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "Status Code: %d"
            java.lang.String.format(r2, r1)
        Lcc:
            java.lang.String r1 = "Content-Type: %s"
            java.lang.String r2 = r4.getHeaderField(r8)
            Ld.a.a(r3, r1, r2)
            java.lang.String r1 = "Content-Encoding: %s"
            java.lang.String r2 = r4.getHeaderField(r6)
            Ld.a.a(r3, r1, r2)
            r1 = 302(0x12e, float:4.23E-43)
            if (r0 == r1) goto L148
            r1 = 301(0x12d, float:4.22E-43)
            if (r0 == r1) goto L148
            r1 = 307(0x133, float:4.3E-43)
            if (r0 != r1) goto Leb
            goto L148
        Leb:
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto Lf7
            Fd.c$b r1 = new Fd.c$b
            r2 = 0
            r1.<init>(r0, r12, r2)
            return r1
        Lf7:
            java.io.InputStream r1 = r4.getInputStream()
            java.lang.String r2 = r4.getHeaderField(r6)     // Catch: java.lang.Throwable -> L127
            boolean r2 = r7.equals(r2)     // Catch: java.lang.Throwable -> L127
            if (r2 == 0) goto L10b
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L127
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L127
            goto L10c
        L10b:
            r2 = r1
        L10c:
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L130
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L130
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L130
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L130
            Gd.l r3 = Gd.v.a(r3)     // Catch: java.lang.Throwable -> L130
            long r3 = r3.f5393a     // Catch: java.lang.Throwable -> L130
            Fd.c$b r5 = new Fd.c$b     // Catch: java.lang.Throwable -> L130
            r5.<init>(r0, r12, r3)     // Catch: java.lang.Throwable -> L130
            if (r2 == 0) goto L12a
            r2.close()     // Catch: java.lang.Throwable -> L127
            goto L12a
        L127:
            r0 = move-exception
            r2 = r0
            goto L13d
        L12a:
            if (r1 == 0) goto L12f
            r1.close()
        L12f:
            return r5
        L130:
            r0 = move-exception
            r3 = r0
            if (r2 == 0) goto L13c
            r2.close()     // Catch: java.lang.Throwable -> L138
            goto L13c
        L138:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch: java.lang.Throwable -> L127
        L13c:
            throw r3     // Catch: java.lang.Throwable -> L127
        L13d:
            if (r1 == 0) goto L147
            r1.close()     // Catch: java.lang.Throwable -> L143
            goto L147
        L143:
            r0 = move-exception
            r2.addSuppressed(r0)
        L147:
            throw r2
        L148:
            java.lang.String r1 = "Location"
            java.lang.String r1 = r4.getHeaderField(r1)
            Fd.c$b r2 = new Fd.c$b
            java.net.URL r3 = new java.net.URL
            r3.<init>(r1)
            r4 = 0
            r2.<init>(r0, r3, r4)
            return r2
        L15b:
            r0 = move-exception
            r1 = r0
            goto L16b
        L15e:
            r1 = r0
            goto L162
        L160:
            r0 = move-exception
            goto L15e
        L162:
            r14.close()     // Catch: java.lang.Throwable -> L166
            goto L16a
        L166:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L15b
        L16a:
            throw r1     // Catch: java.lang.Throwable -> L15b
        L16b:
            if (r13 == 0) goto L175
            r13.close()     // Catch: java.lang.Throwable -> L171
            goto L175
        L171:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> Lac java.lang.Throwable -> Lac java.lang.Throwable -> L176 java.lang.Throwable -> L176
        L175:
            throw r1     // Catch: java.lang.Throwable -> Lac java.lang.Throwable -> Lac java.lang.Throwable -> L176 java.lang.Throwable -> L176
        L176:
            java.lang.String r0 = r2.concat(r3)
            r1 = 6
            android.util.Log.isLoggable(r0, r1)
            Fd.c$b r0 = new Fd.c$b
            r1 = 400(0x190, float:5.6E-43)
            r4 = 0
            r0.<init>(r1, r12, r4)
            goto L196
        L188:
            java.lang.String r0 = r2.concat(r3)
            android.util.Log.isLoggable(r0, r1)
            Fd.c$b r0 = new Fd.c$b
            r1 = 500(0x1f4, float:7.0E-43)
            r0.<init>(r1, r12, r4)
        L196:
            return r0
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r2, int r3) {
            r1 = this;
            java.lang.Object r1 = r1.f4380b
            J4.r4 r1 = (J4.r4) r1
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r2.e(r3, r1, r0)
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r2, J4.C1452q2.e r3, int r4) {
            r1 = this;
            int r0 = r1.f4379a
            switch(r0) {
                case 3: goto L13;
                default: goto L5;
            }
        L5:
            J4.e4 r0 = new J4.e4
            r0.<init>(r2, r3, r4)
            java.lang.Object r1 = r1.f4380b
            J4.i4$f r1 = (J4.i4.f) r1
            Zf.q r1 = J4.i4.j1(r2, r3, r4, r1, r0)
            return r1
        L13:
            java.lang.Object r1 = r1.f4380b
            Uf.l0 r1 = (Uf.l0) r1
            Zf.q r1 = r2.r(r3, r1)
            return r1
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.D0 r1 = (com.apple.android.music.D0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f4380b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.b(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f4380b
            J4.m4 r0 = (J4.m4) r0
            int r0 = r0.f8804h
            r1.onRepeatModeChanged(r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.p0 r1 = (com.apple.android.music.C3844p0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f4380b
            com.apple.android.music.library2.LibraryUpsellEpoxyController r0 = (com.apple.android.music.library2.LibraryUpsellEpoxyController) r0
            com.apple.android.music.library2.LibraryUpsellEpoxyController.c(r0, r1, r2, r3)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f4380b
            Ba.a0 r0 = (Ba.a0) r0
            com.apple.android.music.concerts.ConcertHubViewModel.b(r0, r1)
            return
    }
}
