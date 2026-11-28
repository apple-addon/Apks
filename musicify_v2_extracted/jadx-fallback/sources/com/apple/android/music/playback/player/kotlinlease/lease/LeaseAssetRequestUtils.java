package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;", "", "<init>", "()V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "response", "", "isRenewAction", "", "importSubKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V", "importKeyBagIfPresent", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V", "", "itemID", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "action", "Ltb/c;", "createRequestOperation", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeaseAssetRequestUtils {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils INSTANCE = null;
    private static final java.lang.String TAG = "LeaseAssetRequestUtils";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Begin     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Renew     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction.Download     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.INSTANCE = r0
            return
    }

    private LeaseAssetRequestUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void importSubKeyBagIfPresent(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r1, boolean r2) throws R8.b {
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 == 0) goto L8
            goto L2c
        L8:
            java.lang.String r1 = r1.getSubKeyBag()
            if (r1 == 0) goto L2c
            int r2 = r1.length()
            if (r2 != 0) goto L15
            goto L2c
        L15:
            r2 = 0
            byte[] r1 = android.util.Base64.decode(r1, r2)
            int r2 = r1.length
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            com.apple.android.music.foothill.impl.e r2 = r2.f64311b
            java.util.List r1 = r2.e(r1)
            r1.size()
        L2c:
            return
    }

    public final p400tb.c createRequestOperation(java.lang.Long r12, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r13) throws java.io.IOException {
            r11 = this;
            java.lang.String r11 = "action"
            kotlin.jvm.internal.l.g(r13, r11)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            if (r0 == 0) goto L16b
            long r0 = r0.getDsid()
            int[] r2 = com.apple.android.music.playback.player.kotlinlease.lease.LeaseAssetRequestUtils.WhenMappings.$EnumSwitchMapping$0
            int r13 = r13.ordinal()
            r13 = r2[r13]
            r2 = 3
            r3 = 2
            r4 = 1
            if (r13 == r4) goto L34
            if (r13 == r3) goto L31
            if (r13 != r2) goto L2b
            zb.f r13 = p516zb.f.Download
            goto L36
        L2b:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L31:
            zb.f r13 = p516zb.f.Renew
            goto L36
        L34:
            zb.f r13 = p516zb.f.Begin
        L36:
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r6)
            java.lang.String r6 = "subDownload"
            r5.f76189a = r6
            java.lang.String r6 = "Content-Type"
            java.lang.String r7 = "application/json"
            r5.c(r6, r7)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r6 = r5.f76198j
            r7 = 4000(0xfa0, float:5.605E-42)
            r6.setConnectTimeout(r7)
            r6.setReadTimeout(r7)
            r5.f76194f = r4
            r5.f76193e = r4
            if (r13 != 0) goto L5d
            zb.f r13 = p516zb.f.Begin
        L5d:
            r6 = 0
            lb.b r7 = D1.v.e()     // Catch: java.lang.Exception -> L74
            lb.b$b r7 = r7.h()     // Catch: java.lang.Exception -> L74
            com.apple.android.music.foothill.impl.a r7 = r7.f64312c     // Catch: java.lang.Exception -> L74
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a     // Catch: java.lang.Exception -> L74
            r8.getClass()     // Catch: java.lang.Exception -> L74
            long r8 = com.apple.android.music.foothill.javanative.ADIInterface.f43118f     // Catch: java.lang.Exception -> L74
            S8.a r7 = r7.a(r8)     // Catch: java.lang.Exception -> L74
            goto L75
        L74:
            r7 = r6
        L75:
            java.util.Objects.toString(r7)
            if (r7 == 0) goto Lc0
            byte[] r7 = r7.f19182a
            lb.b r8 = D1.v.e()
            lb.b$b r8 = r8.h()
            com.apple.android.music.foothill.impl.e r8 = r8.f64311b
            r13.getClass()
            int[] r9 = zb.f.a.f87322a
            int r10 = r13.ordinal()
            r9 = r9[r10]
            if (r9 == r4) goto La6
            if (r9 == r3) goto La6
            if (r9 != r2) goto La0
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r9.getClass()
            long r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43115c
        L9e:
            int r9 = (int) r9
            goto Lae
        La0:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        La6:
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r9.getClass()
            long r9 = com.apple.android.music.foothill.javanative.ADIInterface.f43116d
            goto L9e
        Lae:
            byte[] r0 = r8.j(r0, r7, r9)
            byte[] r0 = com.apple.android.music.storeapi.bplist.e.b(r0)
            java.lang.String r0 = Gj.w.w(r0)
            int r1 = r0.length()
            if (r1 != 0) goto Lc1
        Lc0:
            r0 = r6
        Lc1:
            P8.a r1 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r1 = r1.a()
            java.lang.String r1 = r1.a()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "guid"
            r7.<init>(r8, r1)
            java.lang.String r1 = ""
            if (r0 != 0) goto Ld9
            r0 = r1
        Ld9:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "sbsync"
            r8.<init>(r9, r0)
            r13.getClass()
            int[] r0 = zb.f.a.f87322a
            int r13 = r13.ordinal()
            r13 = r0[r13]
            if (r13 == r4) goto Lfd
            if (r13 == r3) goto Lfa
            if (r13 != r2) goto Lf4
            java.lang.String r13 = "lease-renew"
            goto Lff
        Lf4:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        Lfa:
            java.lang.String r13 = "lease-download"
            goto Lff
        Lfd:
            java.lang.String r13 = "lease-start"
        Lff:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r11, r13)
            if (r12 == 0) goto L10e
            java.lang.String r11 = r12.toString()
            if (r11 != 0) goto L10d
            goto L10e
        L10d:
            r1 = r11
        L10e:
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "salableAdamId"
            r11.<init>(r12, r1)
            kotlin.Pair[] r11 = new kotlin.Pair[]{r7, r8, r0, r11}
            java.util.LinkedHashMap r11 = p042bi.H.t(r11)
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L12a:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto L156
            java.lang.Object r13 = r11.next()
            java.util.Map$Entry r13 = (java.util.Map.Entry) r13
            java.lang.Object r0 = r13.getValue()
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L141
            java.lang.String r0 = (java.lang.String) r0
            goto L142
        L141:
            r0 = r6
        L142:
            if (r0 == 0) goto L12a
            int r0 = r0.length()
            if (r0 <= 0) goto L12a
            java.lang.Object r0 = r13.getKey()
            java.lang.Object r13 = r13.getValue()
            r12.put(r0, r13)
            goto L12a
        L156:
            com.google.gson.Gson r11 = new com.google.gson.Gson
            r11.<init>()
            java.lang.String r11 = r11.toJson(r12)
            kotlin.jvm.internal.l.d(r11)
            java.nio.charset.Charset r12 = Gj.C1150b.f5517b
            java.lang.String r13 = "getBytes(...)"
            tb.b r11 = G4.C1135c.d(r11, r12, r13, r5)
            return r11
        L16b:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "Cannot retrieve active account"
            r11.<init>(r12)
            throw r11
    }

    public final void importKeyBagIfPresent(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r1) {
            r0 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = r1.getKeyBag()
            if (r0 == 0) goto L25
            int r1 = r0.length()
            if (r1 != 0) goto L12
            goto L25
        L12:
            r1 = 0
            byte[] r0 = android.util.Base64.decode(r0, r1)
            int r1 = r0.length
            lb.b r1 = D1.v.e()
            lb.b$b r1 = r1.h()
            com.apple.android.music.foothill.impl.e r1 = r1.f64311b
            r1.d(r0)
        L25:
            return
    }
}
