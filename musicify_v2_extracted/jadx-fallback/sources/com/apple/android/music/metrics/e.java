package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.metrics.f f45421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f45422b;

    public /* synthetic */ e(com.apple.android.music.metrics.f r1, java.util.HashMap r2) {
            r0 = this;
            r0.<init>()
            r0.f45421a = r1
            r0.f45422b = r2
            return
    }

    public final java.util.Map a(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            com.apple.android.music.metrics.f$d r1 = (com.apple.android.music.metrics.f.d) r1
            r2 = r18
            java.util.List r2 = (java.util.List) r2
            r3 = r19
            android.telephony.SignalStrength r3 = (android.telephony.SignalStrength) r3
            com.apple.android.music.metrics.f r4 = r0.f45421a
            r4.getClass()
            java.util.HashMap r0 = r0.f45422b
            if (r2 == 0) goto Lc1
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto Lc1
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        L26:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto Lbe
            java.lang.Object r6 = r2.next()
            android.telephony.CellInfo r6 = (android.telephony.CellInfo) r6
            com.apple.android.music.metrics.f$d r7 = com.apple.android.music.metrics.f.d.RAT_3G
            java.lang.String r8 = "tac"
            java.lang.String r9 = "arfcn"
            if (r1 != r7) goto L5e
            boolean r7 = r6 instanceof android.telephony.CellInfoWcdma
            if (r7 == 0) goto L5e
            r6.toString()
            android.telephony.CellInfoWcdma r6 = (android.telephony.CellInfoWcdma) r6
            android.telephony.CellIdentityWcdma r6 = r6.getCellIdentity()
            int r7 = r6.getUarfcn()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.put(r9, r7)
            int r6 = r6.getLac()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r8, r6)
            goto L26
        L5e:
            com.apple.android.music.metrics.f$d r7 = com.apple.android.music.metrics.f.d.LTE
            if (r1 != r7) goto L93
            boolean r7 = r6 instanceof android.telephony.CellInfoLte
            if (r7 == 0) goto L93
            r6.toString()
            android.telephony.CellInfoLte r6 = (android.telephony.CellInfoLte) r6
            android.telephony.CellIdentityLte r6 = r6.getCellIdentity()
            int r7 = r6.getEarfcn()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.put(r9, r7)
            int r7 = r6.getBandwidth()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r9 = "bandwidth"
            r5.put(r9, r7)
            int r6 = r6.getTac()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r8, r6)
            goto L26
        L93:
            com.apple.android.music.metrics.f$d r7 = com.apple.android.music.metrics.f.d.NR
            if (r1 != r7) goto L26
            boolean r7 = r6 instanceof android.telephony.CellInfoNr
            if (r7 == 0) goto L26
            r6.toString()
            android.telephony.CellInfoNr r6 = (android.telephony.CellInfoNr) r6
            android.telephony.CellIdentity r6 = r6.getCellIdentity()
            android.telephony.CellIdentityNr r6 = (android.telephony.CellIdentityNr) r6
            int r7 = r6.getNrarfcn()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.put(r9, r7)
            int r6 = r6.getTac()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.put(r8, r6)
            goto L26
        Lbe:
            r0.putAll(r5)
        Lc1:
            if (r3 == 0) goto L23a
            if (r1 == 0) goto L23a
            java.lang.String r2 = r3.toString()
            java.lang.String r5 = r4.f45425r
            if (r5 != 0) goto Ld0
            r4.f45425r = r2
            goto Ld9
        Ld0:
            boolean r5 = r5.equalsIgnoreCase(r2)
            if (r5 == 0) goto Ld7
            goto Ld9
        Ld7:
            r4.f45425r = r2
        Ld9:
            java.lang.String r2 = "signalBarInfo"
            java.lang.String r4 = "mNr"
            java.lang.String r5 = "mLte"
            java.lang.String r6 = "mWcdma"
            java.lang.String r7 = "signalStrength"
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r3.toString()     // Catch: java.lang.Exception -> L237
            java.util.HashMap r3 = com.apple.android.music.metrics.f.g(r3)     // Catch: java.lang.Exception -> L237
            boolean r9 = r3.containsKey(r7)     // Catch: java.lang.Exception -> L237
            if (r9 == 0) goto L214
            java.lang.Object r9 = r3.get(r7)     // Catch: java.lang.Exception -> L237
            java.util.ArrayList r9 = (java.util.ArrayList) r9     // Catch: java.lang.Exception -> L237
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Exception -> L237
            r10.<init>()     // Catch: java.lang.Exception -> L237
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Exception -> L237
        L104:
            boolean r11 = r9.hasNext()     // Catch: java.lang.Exception -> L237
            if (r11 == 0) goto L211
            java.lang.Object r11 = r9.next()     // Catch: java.lang.Exception -> L237
            java.util.Map r11 = (java.util.Map) r11     // Catch: java.lang.Exception -> L237
            java.util.HashMap r12 = new java.util.HashMap     // Catch: java.lang.Exception -> L237
            r12.<init>()     // Catch: java.lang.Exception -> L237
            boolean r13 = r11.containsKey(r6)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = "signal_strength"
            java.lang.String r15 = "level"
            r16 = r9
            java.lang.String r9 = "signal_level"
            if (r13 == 0) goto L14e
            java.lang.Object r13 = r11.get(r6)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            r12.put(r6, r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "rscp"
            java.lang.Object r13 = r11.get(r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            r12.put(r14, r13)     // Catch: java.lang.Exception -> L237
            java.lang.Object r13 = r11.get(r15)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            com.apple.android.music.metrics.f$e r13 = com.apple.android.music.metrics.f.e.a(r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = r13.name()     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = r13.toLowerCase()     // Catch: java.lang.Exception -> L237
            r12.put(r9, r13)     // Catch: java.lang.Exception -> L237
            goto L1f5
        L14e:
            boolean r13 = r11.containsKey(r5)     // Catch: java.lang.Exception -> L237
            if (r13 == 0) goto L198
            java.lang.Object r13 = r11.get(r5)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            r12.put(r5, r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "rsrp"
            java.lang.Object r13 = r11.get(r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            r12.put(r14, r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "signal_quality"
            java.lang.String r14 = "rsrq"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "snr"
            java.lang.String r14 = "rssnr"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.Object r13 = r11.get(r15)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            com.apple.android.music.metrics.f$e r13 = com.apple.android.music.metrics.f.e.a(r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = r13.name()     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = r13.toLowerCase()     // Catch: java.lang.Exception -> L237
            r12.put(r9, r13)     // Catch: java.lang.Exception -> L237
            goto L1f5
        L198:
            boolean r13 = r11.containsKey(r4)     // Catch: java.lang.Exception -> L237
            if (r13 == 0) goto L20d
            java.lang.Object r13 = r11.get(r4)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> L237
            r12.put(r4, r13)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "signal_strength_csi"
            java.lang.String r14 = "csiRsrp"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "signal_strength_ss"
            java.lang.String r14 = "ssRsrp"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "signal_quality_csi"
            java.lang.String r14 = "csiRsrq"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "signal_quality_ss"
            java.lang.String r14 = "ssRsrq"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "snr_csi"
            java.lang.String r14 = "csiSinr"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r13 = "snr_ss"
            java.lang.String r14 = "ssSinr"
            java.lang.Object r14 = r11.get(r14)     // Catch: java.lang.Exception -> L237
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L237
            r12.put(r13, r14)     // Catch: java.lang.Exception -> L237
        L1f5:
            java.lang.Object r11 = r11.get(r15)     // Catch: java.lang.Exception -> L237
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> L237
            com.apple.android.music.metrics.f$e r11 = com.apple.android.music.metrics.f.e.a(r11)     // Catch: java.lang.Exception -> L237
            java.lang.String r11 = r11.name()     // Catch: java.lang.Exception -> L237
            java.lang.String r11 = r11.toLowerCase()     // Catch: java.lang.Exception -> L237
            r12.put(r9, r11)     // Catch: java.lang.Exception -> L237
            r10.add(r12)     // Catch: java.lang.Exception -> L237
        L20d:
            r9 = r16
            goto L104
        L211:
            r8.put(r7, r10)     // Catch: java.lang.Exception -> L237
        L214:
            boolean r4 = r3.containsKey(r2)     // Catch: java.lang.Exception -> L237
            if (r4 == 0) goto L237
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L237
            r4.<init>()     // Catch: java.lang.Exception -> L237
            java.lang.String r5 = "{"
            r4.append(r5)     // Catch: java.lang.Exception -> L237
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Exception -> L237
            r4.append(r3)     // Catch: java.lang.Exception -> L237
            java.lang.String r3 = "}"
            r4.append(r3)     // Catch: java.lang.Exception -> L237
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L237
            r8.put(r2, r3)     // Catch: java.lang.Exception -> L237
        L237:
            r0.putAll(r8)
        L23a:
            if (r1 == 0) goto L243
            java.lang.String r1 = r1.value
            java.lang.String r2 = "rat"
            r0.put(r2, r1)
        L243:
            return r0
    }
}
