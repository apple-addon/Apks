package p514z8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends A8.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p514z8.a f87267y;

    public d(H8.b r10, p514z8.a r11, p514z8.e r12) {
            r9 = this;
            java.lang.String r0 = "assetData"
            kotlin.jvm.internal.l.g(r11, r0)
            z8.f$e r2 = z8.f.e.ASSET
            java.lang.String r0 = r11.f87247a
            java.lang.String r4 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r11.f87253g
            java.lang.String r1 = ""
            if (r0 != 0) goto L15
            r5 = r1
            goto L16
        L15:
            r5 = r0
        L16:
            java.lang.String r0 = r11.f87255i
            if (r0 != 0) goto L1c
            r6 = r1
            goto L1d
        L1c:
            r6 = r0
        L1d:
            java.lang.String r0 = r11.f87256j
            if (r0 != 0) goto L26
            r7 = r1
            r3 = r10
            r8 = r12
            r1 = r9
            goto L2a
        L26:
            r7 = r0
            r1 = r9
            r3 = r10
            r8 = r12
        L2a:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1.f87267y = r11
            return
    }

    public static void o(java.io.File r12, p514z8.a r13) {
            java.lang.String r0 = r13.f87257k
            java.lang.String r1 = "HLS"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1fa
            int r0 = r13.f87249c
            java.util.LinkedHashMap r1 = r13.f87251e
            java.util.LinkedHashMap r2 = r13.f87250d
            r3 = 3
            if (r0 != r3) goto L1a3
            java.util.Set r0 = r2.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.a0(r0)
            java.lang.Object r0 = r2.get(r0)
            byte[] r0 = (byte[]) r0
            java.util.Set r0 = r1.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.a0(r0)
            java.lang.Object r0 = r1.get(r0)
            byte[] r0 = (byte[]) r0
            com.apple.android.music.playback.util.SubscriptionAssetFileProcessor r0 = new com.apple.android.music.playback.util.SubscriptionAssetFileProcessor
            r0.<init>(r12)
            r0.processAsset(r2, r1)
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            r0.<init>()
            com.apple.android.music.playback.player.mediasource.SinfExtractor r4 = new com.apple.android.music.playback.player.mediasource.SinfExtractor
            r4.<init>(r12)
            r4.extractSinfs(r0)
            java.util.Set r12 = r2.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L50:
            boolean r4 = r12.hasNext()
            java.lang.String r5 = " trackId: "
            java.lang.String r6 = " url: "
            java.lang.String r7 = "adamId: "
            r8 = 0
            if (r4 == 0) goto Lb6
            java.lang.Object r4 = r12.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object r9 = r2.get(r9)
            byte[] r9 = (byte[]) r9
            byte[] r10 = r0.getSinf1(r4)
            boolean r11 = java.util.Arrays.equals(r9, r10)
            if (r11 != 0) goto L50
            java.lang.String r12 = r13.f87248b
            java.lang.String r13 = r13.f87253g
            if (r9 == 0) goto L8d
            int r0 = r9.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L8e
        L8d:
            r0 = r8
        L8e:
            if (r10 == 0) goto L95
            int r1 = r10.length
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
        L95:
            java.lang.StringBuilder r12 = J3.G.c(r7, r4, r12, r5, r6)
            r12.append(r13)
            java.lang.String r13 = " inSinf1Size: "
            r12.append(r13)
            r12.append(r0)
            java.lang.String r13 = " outSinf1Size: "
            r12.append(r13)
            r12.append(r8)
            java.lang.String r12 = r12.toString()
            B8.d r13 = new B8.d
            r13.<init>(r12)
            throw r13
        Lb6:
            java.util.Set r12 = r1.entrySet()
            java.util.Iterator r12 = r12.iterator()
        Lbe:
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto L117
            java.lang.Object r4 = r12.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            java.lang.Object r9 = r1.get(r9)
            byte[] r9 = (byte[]) r9
            byte[] r4 = r0.getSinf2(r4)
            boolean r10 = java.util.Arrays.equals(r9, r4)
            if (r10 != 0) goto Lbe
            java.lang.String r12 = r13.f87248b
            java.lang.String r13 = r13.f87253g
            if (r9 == 0) goto Lf4
            int r0 = r9.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Lf5
        Lf4:
            r0 = r8
        Lf5:
            if (r4 == 0) goto Lfc
            int r1 = r4.length
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
        Lfc:
            java.lang.String r1 = " inSinf2Size: "
            java.lang.StringBuilder r12 = A6.m.b(r7, r12, r6, r13, r1)
            r12.append(r0)
            java.lang.String r13 = " outSinf2Size: "
            r12.append(r13)
            r12.append(r8)
            java.lang.String r12 = r12.toString()
            B8.d r13 = new B8.d
            r13.<init>(r12)
            throw r13
        L117:
            java.util.Set r12 = r2.keySet()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L121:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L1fa
            java.lang.Object r1 = r12.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            ta.b r2 = new ta.b     // Catch: java.lang.Exception -> L151
            r4 = 0
            r2.<init>(r4)     // Catch: java.lang.Exception -> L151
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r4 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo     // Catch: java.lang.Exception -> L151
            r4.<init>()     // Catch: java.lang.Exception -> L151
            byte[] r9 = r0.getSinf1(r1)     // Catch: java.lang.Exception -> L151
            r4.data1 = r9     // Catch: java.lang.Exception -> L151
            byte[] r9 = r0.getSinf2(r1)     // Catch: java.lang.Exception -> L151
            r4.data2 = r9     // Catch: java.lang.Exception -> L151
            r4.protectionType = r3     // Catch: java.lang.Exception -> L151
            r2.createDecryptoProxy(r4)     // Catch: java.lang.Exception -> L151
            r2.destroyDecryptoProxy()     // Catch: java.lang.Exception -> L151
            goto L121
        L151:
            r12 = move-exception
            r12.getMessage()
            java.lang.String r2 = r13.f87248b
            java.lang.String r13 = r13.f87253g
            byte[] r3 = r0.getSinf1(r1)
            if (r3 == 0) goto L165
            int r3 = r3.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L166
        L165:
            r3 = r8
        L166:
            byte[] r0 = r0.getSinf2(r1)
            if (r0 == 0) goto L171
            int r0 = r0.length
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L171:
            java.lang.String r12 = r12.getMessage()
            java.lang.StringBuilder r0 = J3.G.c(r7, r1, r2, r5, r6)
            r0.append(r13)
            java.lang.String r13 = " sinf1: "
            r0.append(r13)
            r0.append(r3)
            java.lang.String r13 = " sinf2: "
            r0.append(r13)
            r0.append(r8)
            java.lang.String r13 = " msg: "
            r0.append(r13)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            B8.c r13 = new B8.c
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r12, r0)
            r13.<init>(r12)
            throw r13
        L1a3:
            java.util.LinkedHashMap r13 = r13.f87252f
            if (r13 == 0) goto L1d6
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L1d6
            java.util.Set r0 = r13.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.a0(r0)
            java.lang.Object r0 = r13.get(r0)
            byte[] r0 = (byte[]) r0
            java.util.Set r0 = r2.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.a0(r0)
            java.lang.Object r0 = r2.get(r0)
            byte[] r0 = (byte[]) r0
            com.apple.android.music.playback.util.PurchaseAssetFileProcessor r0 = new com.apple.android.music.playback.util.PurchaseAssetFileProcessor
            r0.<init>(r12)
            r0.processAsset(r13, r2)
            return
        L1d6:
            boolean r13 = r2.isEmpty()
            if (r13 != 0) goto L1fa
            boolean r13 = r1.isEmpty()
            if (r13 == 0) goto L1fa
            java.util.Set r13 = r2.keySet()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.lang.Object r13 = p042bi.v.a0(r13)
            java.lang.Object r13 = r2.get(r13)
            byte[] r13 = (byte[]) r13
            com.apple.android.music.playback.util.SubscriptionAssetFileProcessor r13 = new com.apple.android.music.playback.util.SubscriptionAssetFileProcessor
            r13.<init>(r12)
            r13.processAsset(r2, r1)
        L1fa:
            return
    }

    @Override // A8.a, p514z8.f
    public final long d() {
            r3 = this;
            H8.b r0 = r3.f356b
            java.lang.String r0 = r0.f6183e
            z8.a r0 = r3.f87267y
            long r1 = r0.f87254h
            java.lang.String r0 = r0.f87257k
            java.lang.String r0 = java.io.File.separator
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.f360f
            r1.append(r2)
            r1.append(r0)
            java.lang.String r3 = r3.f359e
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            boolean r3 = r0.exists()
            if (r3 == 0) goto L32
            long r0 = r0.length()
            return r0
        L32:
            r0 = 0
            return r0
    }

    @Override // p514z8.f
    public final long e() {
            r2 = this;
            z8.a r2 = r2.f87267y
            long r0 = r2.f87254h
            return r0
    }

    @Override // p514z8.f
    public final java.lang.String h() {
            r0 = this;
            z8.a r0 = r0.f87267y
            java.lang.String r0 = r0.f87257k
            return r0
    }

    @Override // A8.a
    public final void j(java.io.File r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.l.g(r3, r0)
            z8.a r1 = r1.f87267y
            java.lang.String r3 = r1.f87257k
            java.lang.String r0 = "HLS"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L1c
            java.io.File r2 = new java.io.File
            java.lang.String r1 = r1.f87256j
            r2.<init>(r1)
            H1.a.h(r2)
            return
        L1c:
            H1.a.h(r2)
            return
    }
}
