package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static com.apple.android.music.ui.modal.d1 a(android.content.Context r20, java.io.File r21, p308oi.l r22) {
            r0 = r20
            java.lang.String r1 = "assetFile"
            r5 = r21
            kotlin.jvm.internal.l.g(r5, r1)
            com.apple.android.music.common.E0 r1 = com.apple.android.music.common.E0.f40437a
            com.apple.android.music.common.actionsheet.V r2 = new com.apple.android.music.common.actionsheet.V
            java.util.HashSet<java.lang.String> r3 = p456wa.M.f81950c
            r4 = 0
            r2.<init>(r0, r4, r3)
            r1.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r3 = r2.f40897a
            int r3 = r3.size()
            r4 = 0
        L22:
            if (r4 >= r3) goto L5d
            com.apple.android.music.model.CollectionItemView r6 = r2.getItemAtIndex(r4)
            com.apple.android.music.ui.modal.e1 r7 = new com.apple.android.music.ui.modal.e1
            java.lang.String r8 = r6.getId()
            java.lang.String r9 = "getId(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            java.lang.String r9 = r6.getTitle()
            java.lang.String r10 = "getTitle(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            java.lang.String r10 = r6.getDescription()
            java.lang.String r11 = "getDescription(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.lang.String r11 = r6.getUrl()
            java.lang.String r12 = "getUrl(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            android.graphics.drawable.Drawable r12 = r6.getIconDrawable()
            r13 = r22
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r1.add(r7)
            int r4 = r4 + 1
            goto L22
        L5d:
            com.apple.android.music.ui.modal.c0 r6 = new com.apple.android.music.ui.modal.c0
            r2 = 2132019360(0x7f1408a0, float:1.9677053E38)
            java.lang.String r8 = r0.getString(r2)
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r2 = r0.getColor(r2)
            long r9 = F3.m.c(r2)
            r11 = 0
            r12 = 0
            r7 = 0
            r13 = 121(0x79, float:1.7E-43)
            r6.<init>(r7, r8, r9, r11, r12, r13)
            r18 = r6
            com.apple.android.music.ui.modal.X r2 = new com.apple.android.music.ui.modal.X
            m1.k$a$a r15 = p252m1.InterfaceC5453k.a.f64979a
            r14 = 0
            r16 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r17 = 786427(0xbfffb, float:1.102019E-39)
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r19 = r2
            com.apple.android.music.ui.modal.X r2 = new com.apple.android.music.ui.modal.X
            r15 = 0
            r17 = 1048571(0xffffb, float:1.469361E-39)
            r5 = r21
            r2.<init>(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.apple.android.music.ui.modal.c0 r3 = new com.apple.android.music.ui.modal.c0
            long r4 = r21.length()
            java.lang.String r5 = android.text.format.Formatter.formatShortFileSize(r0, r4)
            r4 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r0 = r0.getColor(r4)
            long r6 = F3.m.c(r0)
            r8 = 0
            r9 = 0
            r4 = 0
            r10 = 121(0x79, float:1.7E-43)
            r3.<init>(r4, r5, r6, r8, r9, r10)
            com.apple.android.music.ui.modal.b1 r5 = new com.apple.android.music.ui.modal.b1
            r11 = 16
            r10 = 0
            r8 = r2
            r9 = r3
            r7 = r18
            r6 = r19
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.apple.android.music.ui.modal.d1 r0 = new com.apple.android.music.ui.modal.d1
            r0.<init>(r5, r1)
            return r0
    }

    public static java.lang.String b(com.apple.android.music.replayinapp.data.ReplayRoomData r2, java.lang.String r3, p506z0.InterfaceC6988n r4) {
            r0 = -267651191(0xfffffffff00bf789, float:-1.7327067E29)
            r4.P(r0)
            r0 = 0
            if (r2 == 0) goto Le
            java.lang.Integer r1 = r2.getSelectedMonth()
            goto Lf
        Le:
            r1 = r0
        Lf:
            if (r1 != 0) goto L51
            if (r2 == 0) goto L18
            java.lang.String r2 = r2.getViewId()
            goto L19
        L18:
            r2 = r0
        L19:
            if (r2 == 0) goto L50
            int r1 = r2.hashCode()
            switch(r1) {
                case -448024928: goto L47;
                case -174341928: goto L3e;
                case 1173460170: goto L35;
                case 1443874443: goto L2c;
                case 1659122397: goto L23;
                default: goto L22;
            }
        L22:
            goto L50
        L23:
            java.lang.String r1 = "achieved-milestones"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L51
            goto L50
        L2c:
            java.lang.String r1 = "achieved-and-in-progress-milestones"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L51
            goto L50
        L35:
            java.lang.String r1 = "top-song-by-month"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L51
            goto L50
        L3e:
            java.lang.String r1 = "top-artist-by-month"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L51
            goto L50
        L47:
            java.lang.String r1 = "top-album-by-month"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L50
            goto L51
        L50:
            r3 = r0
        L51:
            r4.J()
            return r3
    }

    public static java.lang.String c(java.lang.String r2, p506z0.InterfaceC6988n r3) {
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 729076182(0x2b74d1d6, float:8.697742E-13)
            r3.P(r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r3.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
            int r0 = F3.m.L(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            java.lang.String r1 = "toHexString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2
            java.lang.String r0 = r0.substring(r1)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2132018544(0x7f140570, float:1.9675398E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = O1.q.r(r1, r0, r3)
            r1 = 2132018870(0x7f1406b6, float:1.9676059E38)
            java.lang.String r1 = O1.q.s(r3, r1)
            java.lang.String r2 = Gj.w.B(r2, r1, r0)
            r0 = 2132018869(0x7f1406b5, float:1.9676057E38)
            java.lang.String r0 = O1.q.s(r3, r0)
            r1 = 2132018543(0x7f14056f, float:1.9675396E38)
            java.lang.String r1 = O1.q.s(r3, r1)
            java.lang.String r2 = Gj.w.B(r2, r0, r1)
            r0 = 2132018725(0x7f140625, float:1.9675765E38)
            java.lang.String r0 = O1.q.s(r3, r0)
            java.lang.String r1 = "\\n"
            java.lang.String r2 = Gj.w.B(r2, r1, r0)
            r3.J()
            return r2
    }

    public static void d(O4.C1812w r11, com.apple.android.music.mediaapi.models.MusicSummariesMilestones r12, java.lang.String r13, java.lang.Integer r14, java.lang.Integer r15) {
            java.lang.String r0 = "navCtrl"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "milestone"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a r1 = new com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r12.getAttributes()
            r2 = 0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getKind()
            goto L19
        L18:
            r0 = r2
        L19:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r12.getAttributes()
            if (r3 == 0) goto L24
            java.lang.String r3 = r3.getDateReached()
            goto L25
        L24:
            r3 = r2
        L25:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r12.getAttributes()
            if (r4 == 0) goto L3c
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = r4.getArtwork()
            if (r4 == 0) goto L3c
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = r4.getDarkFlavor()
            if (r4 == 0) goto L3c
            java.lang.String r4 = r4.getUrl()
            goto L3d
        L3c:
            r4 = r2
        L3d:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r12.getAttributes()
            if (r5 == 0) goto L54
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = r5.getArtwork()
            if (r5 == 0) goto L54
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = r5.getLightFlavor()
            if (r5 == 0) goto L54
            java.lang.String r5 = r5.getUrl()
            goto L55
        L54:
            r5 = r2
        L55:
            java.lang.String r7 = r12.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r12.getAttributes()
            if (r12 == 0) goto L63
            java.lang.String r2 = r12.getValue()
        L63:
            r6 = r13
            r8 = r14
            r9 = r15
            r10 = r2
            r2 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r12 = "intent_key_milestones_data"
            r4.putSerializable(r12, r1)
            r5 = 0
            r6 = 0
            r3 = 2131364161(0x7f0a0941, float:1.8348151E38)
            r7 = 12
            r2 = r11
            M9.p.p(r2, r3, r4, r5, r6, r7)
            return
    }

    public static java.util.ArrayList e(java.lang.String r6, java.util.List r7) {
            java.lang.String r0 = "viewId"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.hashCode()
            r1 = -448024928(0xffffffffe54baea0, float:-6.0116354E22)
            r2 = 0
            if (r0 == r1) goto L2f
            r1 = -174341928(0xfffffffff59bc0d8, float:-3.948815E32)
            if (r0 == r1) goto L25
            r1 = 1173460170(0x45f194ca, float:7730.5986)
            if (r0 == r1) goto L1b
            goto Ld7
        L1b:
            java.lang.String r0 = "top-song-by-month"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L37
            goto Ld7
        L25:
            java.lang.String r0 = "top-artist-by-month"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L37
            goto Ld7
        L2f:
            java.lang.String r0 = "top-album-by-month"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto Ld7
        L37:
            if (r7 == 0) goto L3f
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r2 = p042bi.v.M0(r7)
        L3f:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            if (r2 == 0) goto L7c
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r7 = r2.iterator()
        L4c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r7.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r0.getMeta()
            if (r1 == 0) goto L4c
            java.lang.Integer[] r1 = r1.getMonths()
            if (r1 == 0) goto L4c
            int r2 = r1.length
            r3 = 0
        L66:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            int r4 = r4.intValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.shallowCopy()
            r6.put(r4, r5)
            int r3 = r3 + 1
            goto L66
        L7c:
            java.util.Set r7 = r6.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L84:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1.setAssociatedMonth(r0)
            goto L84
        La0:
            java.util.TreeMap r7 = new java.util.TreeMap
            r7.<init>(r6)
            java.util.Collection r6 = r7.values()
            java.lang.String r7 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r6 = p042bi.v.M0(r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        Lbf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r6.next()
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto Lbf
            r7.add(r0)
            goto Lbf
        Ld6:
            return r7
        Ld7:
            if (r7 == 0) goto L106
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r7.iterator()
        Le4:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L105
            java.lang.Object r0 = r7.next()
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r2 == 0) goto L101
            com.apple.android.music.mediaapi.models.MusicSummaries r1 = (com.apple.android.music.mediaapi.models.MusicSummaries) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.unwrapEntity()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto Le4
        L101:
            r6.add(r0)
            goto Le4
        L105:
            return r6
        L106:
            return r2
    }
}
