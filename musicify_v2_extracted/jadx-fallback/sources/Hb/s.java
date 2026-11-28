package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    public static final java.lang.Object a(p457wb.f r8, byte[] r9, byte[] r10, p150gi.c r11) throws p400tb.g {
            boolean r0 = r11 instanceof Hb.r
            if (r0 == 0) goto L13
            r0 = r11
            Hb.r r0 = (Hb.r) r0
            int r1 = r0.f6211c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6211c = r1
            goto L18
        L13:
            Hb.r r0 = new Hb.r
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f6210b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f6211c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            Hb.t$a r8 = r0.f6209a
            p020ai.r.b(r11)
            goto Lcd
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p020ai.r.b(r11)
            wb.f r11 = p457wb.f.f82253V1
            if (r8 != r11) goto L3c
            java.lang.String r2 = "md-sync-machine"
            goto L3e
        L3c:
            java.lang.String r2 = "amd-sync-machine"
        L3e:
            Hb.t$a r4 = Hb.t.f6212a
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r6)
            r5.f76189a = r2
            r2 = 0
            r5.f76192d = r2
            Hb.q r2 = new Hb.q
            r2.<init>()
            r5.f76196h = r2
            java.lang.String r2 = "Content-Type"
            java.lang.String r6 = "application/x-apple-plist"
            r5.c(r2, r6)
            java.lang.String r2 = "anisetteVersion"
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "mid"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "srm"
            kotlin.jvm.internal.l.g(r10, r2)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            long r6 = r2.dsid()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r8 != r11) goto L88
            java.lang.Long r8 = java.lang.Long.valueOf(r6)
            java.lang.String r11 = "dsId"
            r2.put(r11, r8)
        L88:
            int r8 = r9.length
            if (r8 != 0) goto L8c
            goto L99
        L8c:
            byte[] r8 = com.apple.android.music.storeapi.bplist.e.b(r9)
            java.lang.String r8 = Gj.w.w(r8)
            java.lang.String r9 = "machineId"
            r2.put(r9, r8)
        L99:
            int r8 = r10.length
            if (r8 != 0) goto L9d
            goto Laa
        L9d:
            byte[] r8 = com.apple.android.music.storeapi.bplist.e.b(r10)
            java.lang.String r8 = Gj.w.w(r8)
            java.lang.String r9 = "clientData"
            r2.put(r9, r8)
        Laa:
            com.apple.android.music.storeapi.bplist.a r8 = new com.apple.android.music.storeapi.bplist.a
            r8.<init>()
            r8.a(r2)
            java.lang.String r8 = com.apple.android.music.storeapi.bplist.i.a(r8)
            kotlin.jvm.internal.l.d(r8)
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            java.lang.String r10 = "getBytes(...)"
            tb.b r8 = G4.C1135c.d(r8, r9, r10, r5)
            r0.f6209a = r4
            r0.f6211c = r3
            java.lang.Object r11 = p400tb.c.a(r8, r0)
            if (r11 != r1) goto Lcc
            return r1
        Lcc:
            r8 = r4
        Lcd:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            r8.getClass()
            B extends com.apple.android.music.storeapi.modelprivate.Response r8 = r11.f76211b
            java.util.Map r8 = Pb.e.d(r8)
            com.google.gson.Gson r9 = new com.google.gson.Gson
            r9.<init>()
            com.google.gson.JsonElement r8 = r9.toJsonTree(r8)
            com.google.gson.Gson r9 = new com.google.gson.Gson
            r9.<init>()
            java.lang.Class<Hb.t> r10 = Hb.t.class
            java.lang.Object r8 = r9.fromJson(r8, r10)
            java.lang.String r9 = "fromJson(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            Hb.t r8 = (Hb.t) r8
            return r8
    }
}
