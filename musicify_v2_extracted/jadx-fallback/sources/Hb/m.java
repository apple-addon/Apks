package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final java.lang.Object a(byte[] r6, p150gi.c r7) throws p400tb.g {
            boolean r0 = r7 instanceof Hb.l
            if (r0 == 0) goto L13
            r0 = r7
            Hb.l r0 = (Hb.l) r0
            int r1 = r0.f6205c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6205c = r1
            goto L18
        L13:
            Hb.l r0 = new Hb.l
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f6204b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6205c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f6203a
            com.apple.android.music.storeapi.model.responses.private.FpdiSetupStatus$Companion r6 = (com.apple.android.music.storeapi.model.responses.private.FpdiSetupStatus.Companion) r6
            p020ai.r.b(r7)
            goto Lbd
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.f6203a
            byte[] r6 = (byte[]) r6
            p020ai.r.b(r7)
            goto L53
        L3f:
            p020ai.r.b(r7)
            lb.b r7 = D1.v.e()
            r0.f6203a = r6
            r0.f6205c = r4
            r2 = 0
            r4 = 3
            java.lang.Object r7 = p243lb.b.b(r7, r2, r0, r4)
            if (r7 != r1) goto L53
            goto Lbb
        L53:
            com.apple.android.music.storeapi.model.Bag r7 = (com.apple.android.music.storeapi.model.Bag) r7
            java.lang.String r2 = "fpdi-setup"
            java.lang.String r7 = r7.urlFromKey(r2)
            if (r7 != 0) goto L5f
            java.lang.String r7 = "https://fpinit.itunes.apple.com/v1/fpdi/setup"
        L5f:
            com.apple.android.music.storeapi.model.responses.private.FpdiSetupStatus$Companion r2 = com.apple.android.music.storeapi.model.responses.p000private.FpdiSetupStatus.Companion
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r4.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            com.apple.android.music.storeapi.modelprivate.Request$Builder r4 = r4.setMethod(r5)
            android.net.Uri r7 = android.net.Uri.parse(r7)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r4.setUri(r7)
            java.lang.String r4 = "Content-Type"
            java.lang.String r5 = "application/json"
            com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r7.addHeader(r4, r5)
            byte[] r6 = com.apple.android.music.storeapi.bplist.e.b(r6)
            java.lang.String r6 = Gj.w.w(r6)
            java.lang.String r4 = "data"
            java.util.Map r6 = F9.d.a(r4, r6)
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r6 = r4.toJson(r6)
            java.lang.String r4 = "toJson(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r4)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r7.setBody(r6)
            com.apple.android.music.storeapi.modelprivate.Request r6 = r6.build()
            r0.f6203a = r2
            r0.f6205c = r3
            sb.d$b r7 = p382sb.d.f75574a
            sb.c r7 = sb.d.a.a()
            java.lang.Object r7 = r7.a(r6, r0)
            if (r7 != r1) goto Lbc
        Lbb:
            return r1
        Lbc:
            r6 = r2
        Lbd:
            com.apple.android.music.storeapi.modelprivate.Response r7 = (com.apple.android.music.storeapi.modelprivate.Response) r7
            H1.n.h(r7)
            com.apple.android.music.storeapi.model.responses.private.FpdiSetupStatus r6 = r6.toFpdiSetupStatus(r7)
            return r6
    }
}
