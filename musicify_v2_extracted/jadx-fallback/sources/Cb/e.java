package Cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final java.lang.Object a(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
            boolean r0 = r11 instanceof Cb.a
            if (r0 == 0) goto L13
            r0 = r11
            Cb.a r0 = (Cb.a) r0
            int r1 = r0.f2111c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2111c = r1
            goto L18
        L13:
            Cb.a r0 = new Cb.a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f2110b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2111c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse$Companion r7 = r0.f2109a
            p020ai.r.b(r11)
            goto L89
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r11)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse$Companion r11 = com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "fuseCarrierCheck"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/x-www-form-urlencoded"
            r2.c(r4, r5)
            java.lang.String r4 = ""
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r5)
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r2.b(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r2.f76198j
            r5 = 0
            r4.enableCache(r5)
            r2.f76194f = r3
            java.lang.String r4 = "MCC"
            p400tb.e.a(r2, r4, r7)
            java.lang.String r7 = "MNC"
            p400tb.e.a(r2, r7, r8)
            java.lang.String r7 = "smsOperator"
            p400tb.e.a(r2, r7, r10)
            java.lang.String r7 = "guid"
            r2.g(r7, r9)
            tb.b r7 = r2.a()
            r0.f2109a = r11
            r0.f2111c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L86
            return r1
        L86:
            r6 = r11
            r11 = r7
            r7 = r6
        L89:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse r7 = r7.toCarrierCheckResponse(r11)
            return r7
    }

    public static final java.lang.Object b(java.lang.String r5, java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Cb.b
            if (r0 == 0) goto L13
            r0 = r7
            Cb.b r0 = (Cb.b) r0
            int r1 = r0.f2114c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2114c = r1
            goto L18
        L13:
            Cb.b r0 = new Cb.b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2113b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2114c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse$Companion r5 = r0.f2112a
            p020ai.r.b(r7)
            goto L71
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r2.f(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r5)
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b
            byte[] r5 = r6.getBytes(r5)
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r2.b(r5)
            java.lang.String r5 = "SOAPAction"
            java.lang.String r6 = "ValidateMobile"
            r2.c(r5, r6)
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = "text/xml; charset=utf-8"
            r2.c(r5, r6)
            tb.b r5 = r2.a()
            r0.f2112a = r7
            r0.f2114c = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L6e
            return r1
        L6e:
            r4 = r7
            r7 = r5
            r5 = r4
        L71:
            tb.f r7 = (p400tb.f) r7
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r5 = r5.toCarrierSoapResponse(r7)
            return r5
    }

    public static final java.lang.Object c(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Cb.c
            if (r0 == 0) goto L13
            r0 = r7
            Cb.c r0 = (Cb.c) r0
            int r1 = r0.f2117c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2117c = r1
            goto L18
        L13:
            Cb.c r0 = new Cb.c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2116b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2117c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion r6 = r0.f2115a
            p020ai.r.b(r7)
            goto L73
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "fuseHeaderEnrichment"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            r2.b(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r6, r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r2.f76198j
            r4 = 0
            r6.enableCache(r4)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f2115a = r7
            r0.f2117c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L70
            return r1
        L70:
            r5 = r7
            r7 = r6
            r6 = r5
        L73:
            tb.f r7 = (p400tb.f) r7
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r6 = r6.toHeaderEnrichmentResponse(r7)
            return r6
    }

    public static final java.lang.Object d(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Cb.d
            if (r0 == 0) goto L13
            r0 = r7
            Cb.d r0 = (Cb.d) r0
            int r1 = r0.f2120c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2120c = r1
            goto L18
        L13:
            Cb.d r0 = new Cb.d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2119b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2120c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion r6 = r0.f2118a
            p020ai.r.b(r7)
            goto L73
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "fuseHeaderEnrichmentResponse"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            r2.b(r6)
            java.lang.String r6 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r6, r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r2.f76198j
            r4 = 0
            r6.enableCache(r4)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f2118a = r7
            r0.f2120c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L70
            return r1
        L70:
            r5 = r7
            r7 = r6
            r6 = r5
        L73:
            tb.f r7 = (p400tb.f) r7
            com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse r6 = r6.toHeaderEnrichmentResponse(r7)
            return r6
    }
}
