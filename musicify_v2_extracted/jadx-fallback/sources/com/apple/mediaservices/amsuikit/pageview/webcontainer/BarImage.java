package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \n2\u00020\u0001:\u0003\u000b\f\nJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "LV0/y;", "color", "", "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "Companion", "SFDrawable", "IconUrl", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BarImage {
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$Companion;", "", "<init>", "()V", "from", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "sfDrawable", "", "iconUrl", "", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.Companion $$INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$Companion
                r0.<init>()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage from(java.lang.Integer r1, java.lang.String r2) {
                r0 = this;
                java.lang.String r0 = "iconUrl"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r1 == 0) goto L11
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable
                int r1 = r1.intValue()
                r0.<init>(r1)
                return r0
            L11:
                int r0 = r2.length()
                if (r0 <= 0) goto L1d
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl
                r0.<init>(r2)
                return r0
            L1d:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "iconUrl", "<init>", "(Ljava/lang/String;)V", "LV0/y;", "color", "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIconUrl", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IconUrl implements com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage {
        public static final int $stable = 0;
        private final java.lang.String iconUrl;

        public IconUrl(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "iconUrl"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.iconUrl = r2
                return
        }

        private static final kotlin.Unit Render_Iv8Zu3U$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl r1, p447w1.L r2) {
                java.lang.String r0 = "$this$semantics"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r1 = r1.iconUrl
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.setIconImageResource(r2, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final kotlin.Unit Render_Iv8Zu3U$lambda$2(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl r6, long r7, java.lang.String r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
                r10 = r10 | 1
                int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
                r0 = r6
                r1 = r7
                r3 = r9
                r4 = r11
                r0.mo385RenderIv8Zu3U(r1, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl r0, p447w1.L r1) {
                kotlin.Unit r0 = Render_Iv8Zu3U$lambda$1$lambda$0(r0, r1)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl r0, long r1, java.lang.String r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
                kotlin.Unit r0 = Render_Iv8Zu3U$lambda$2(r0, r1, r3, r4, r5, r6)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.iconUrl
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl r0 = r0.copy(r1)
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage
        /* JADX INFO: renamed from: Render-Iv8Zu3U */
        public void mo385RenderIv8Zu3U(long r10, java.lang.String r12, p506z0.InterfaceC6988n r13, int r14) {
                r9 = this;
                r0 = 1610498265(0x5ffe40d9, float:3.6641764E19)
                z0.q r6 = r13.i(r0)
                r13 = r14 & 6
                if (r13 != 0) goto L16
                boolean r13 = r6.f(r10)
                if (r13 == 0) goto L13
                r13 = 4
                goto L14
            L13:
                r13 = 2
            L14:
                r13 = r13 | r14
                goto L17
            L16:
                r13 = r14
            L17:
                r0 = r14 & 48
                if (r0 != 0) goto L27
                boolean r0 = r6.O(r12)
                if (r0 == 0) goto L24
                r0 = 32
                goto L26
            L24:
                r0 = 16
            L26:
                r13 = r13 | r0
            L27:
                r0 = r14 & 384(0x180, float:5.38E-43)
                r1 = 256(0x100, float:3.59E-43)
                if (r0 != 0) goto L38
                boolean r0 = r6.O(r9)
                if (r0 == 0) goto L35
                r0 = r1
                goto L37
            L35:
                r0 = 128(0x80, float:1.8E-43)
            L37:
                r13 = r13 | r0
            L38:
                r0 = r13 & 147(0x93, float:2.06E-43)
                r2 = 146(0x92, float:2.05E-43)
                if (r0 != r2) goto L44
                boolean r0 = r6.j()
                if (r0 != 0) goto L46
            L44:
                r0 = r1
                goto L4a
            L46:
                r6.I()
                goto L9f
            L4a:
                java.lang.String r1 = r9.iconUrl
                if (r12 != 0) goto L51
                java.lang.String r2 = ""
                goto L52
            L51:
                r2 = r12
            L52:
                O0.i$a r3 = O0.i.a.f14365a
                r4 = 1065353216(0x3f800000, float:1.0)
                r5 = 0
                O0.i r3 = S.J0.a(r3, r4, r5)
                float r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.access$getIconSize$p()
                O0.i r3 = S.C2062f1.n(r3, r4)
                java.lang.String r4 = "UIKitBarButtonItem.Icon"
                O0.i r3 = p312p1.C5651c1.a(r3, r4)
                r4 = 5004770(0x4c5de2, float:7.013177E-39)
                r6.P(r4)
                r13 = r13 & 896(0x380, float:1.256E-42)
                if (r13 != r0) goto L75
                r13 = 1
                goto L76
            L75:
                r13 = r5
            L76:
                java.lang.Object r0 = r6.A()
                if (r13 != 0) goto L80
                z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r13) goto L89
            L80:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.U r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.U
                r13 = 1
                r0.<init>(r9, r13)
                r6.t(r0)
            L89:
                oi.l r0 = (p308oi.l) r0
                r6.Y(r5)
                O0.i r3 = p447w1.v.b(r3, r5, r0)
                V0.r r5 = new V0.r
                r13 = 5
                r5.<init>(r10, r13)
                r4 = 0
                r7 = 0
                r8 = 3832(0xef8, float:5.37E-42)
                Y5.r.b(r1, r2, r3, r4, r5, r6, r7, r8)
            L9f:
                z0.S0 r13 = r6.a0()
                if (r13 == 0) goto Lb0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.a r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.a
                r1 = r9
                r2 = r10
                r4 = r12
                r5 = r14
                r0.<init>(r1, r2, r4, r5)
                r13.f85921d = r0
            Lb0:
                return
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.iconUrl
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "iconUrl"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$IconUrl r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.IconUrl) r4
                java.lang.String r3 = r3.iconUrl
                java.lang.String r4 = r4.iconUrl
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getIconUrl() {
                r0 = this;
                java.lang.String r0 = r0.iconUrl
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.iconUrl
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IconUrl(iconUrl="
                r0.<init>(r1)
                java.lang.String r2 = r2.iconUrl
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "sfDrawable", "<init>", "(I)V", "LV0/y;", "color", "", "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "component1", "()I", "copy", "(I)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSfDrawable", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SFDrawable implements com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage {
        public static final int $stable = 0;
        private final int sfDrawable;

        public SFDrawable(int r1) {
                r0 = this;
                r0.<init>()
                r0.sfDrawable = r1
                return
        }

        private static final kotlin.Unit Render_Iv8Zu3U$lambda$1$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable r1, p447w1.L r2) {
                java.lang.String r0 = "$this$semantics"
                kotlin.jvm.internal.l.g(r2, r0)
                int r1 = r1.sfDrawable
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.setIconResource(r2, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        private static final kotlin.Unit Render_Iv8Zu3U$lambda$2(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable r6, long r7, java.lang.String r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
                r10 = r10 | 1
                int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
                r0 = r6
                r1 = r7
                r3 = r9
                r4 = r11
                r0.mo385RenderIv8Zu3U(r1, r3, r4, r5)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable r0, long r1, java.lang.String r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
                kotlin.Unit r0 = Render_Iv8Zu3U$lambda$2(r0, r1, r3, r4, r5, r6)
                return r0
        }

        public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable r0, p447w1.L r1) {
                kotlin.Unit r0 = Render_Iv8Zu3U$lambda$1$lambda$0(r0, r1)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable copy$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable r0, int r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                int r1 = r0.sfDrawable
            L6:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r0 = r0.copy(r1)
                return r0
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage
        /* JADX INFO: renamed from: Render-Iv8Zu3U */
        public void mo385RenderIv8Zu3U(long r10, java.lang.String r12, p506z0.InterfaceC6988n r13, int r14) {
                r9 = this;
                r0 = -1294478348(0xffffffffb2d7d3f4, float:-2.512568E-8)
                z0.q r6 = r13.i(r0)
                r13 = r14 & 6
                if (r13 != 0) goto L16
                boolean r13 = r6.f(r10)
                if (r13 == 0) goto L13
                r13 = 4
                goto L14
            L13:
                r13 = 2
            L14:
                r13 = r13 | r14
                goto L17
            L16:
                r13 = r14
            L17:
                r0 = r14 & 48
                if (r0 != 0) goto L27
                boolean r0 = r6.O(r12)
                if (r0 == 0) goto L24
                r0 = 32
                goto L26
            L24:
                r0 = 16
            L26:
                r13 = r13 | r0
            L27:
                r0 = r14 & 384(0x180, float:5.38E-43)
                r1 = 256(0x100, float:3.59E-43)
                if (r0 != 0) goto L38
                boolean r0 = r6.O(r9)
                if (r0 == 0) goto L35
                r0 = r1
                goto L37
            L35:
                r0 = 128(0x80, float:1.8E-43)
            L37:
                r13 = r13 | r0
            L38:
                r0 = r13 & 147(0x93, float:2.06E-43)
                r2 = 146(0x92, float:2.05E-43)
                if (r0 != r2) goto L4a
                boolean r0 = r6.j()
                if (r0 != 0) goto L45
                goto L4a
            L45:
                r6.I()
                r4 = r10
                goto La2
            L4a:
                int r0 = r9.sfDrawable
                r2 = 6
                b1.d r0 = p411u1.f.b(r0, r6, r2)
                if (r12 != 0) goto L56
                java.lang.String r2 = ""
                goto L57
            L56:
                r2 = r12
            L57:
                O0.i$a r3 = O0.i.a.f14365a
                r4 = 1065353216(0x3f800000, float:1.0)
                r5 = 0
                O0.i r3 = S.J0.a(r3, r4, r5)
                float r4 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItemKt.access$getIconSize$p()
                O0.i r3 = S.C2062f1.n(r3, r4)
                java.lang.String r4 = "UIKitBarButtonItem.Icon"
                O0.i r3 = p312p1.C5651c1.a(r3, r4)
                r4 = 5004770(0x4c5de2, float:7.013177E-39)
                r6.P(r4)
                r4 = r13 & 896(0x380, float:1.256E-42)
                if (r4 != r1) goto L7a
                r1 = 1
                goto L7b
            L7a:
                r1 = r5
            L7b:
                java.lang.Object r4 = r6.A()
                if (r1 != 0) goto L85
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r4 != r1) goto L8f
            L85:
                Ba.X r4 = new Ba.X
                r1 = 9
                r4.<init>(r9, r1)
                r6.t(r4)
            L8f:
                oi.l r4 = (p308oi.l) r4
                r6.Y(r5)
                O0.i r3 = p447w1.v.b(r3, r5, r4)
                int r13 = r13 << 9
                r7 = r13 & 7168(0x1c00, float:1.0045E-41)
                r8 = 0
                r4 = r10
                r1 = r0
                p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
            La2:
                z0.S0 r0 = r6.a0()
                if (r0 == 0) goto Lb2
                r10 = r9
                com.apple.mediaservices.amsuikit.pageview.webcontainer.b r9 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.b
                r13 = r12
                r11 = r4
                r9.<init>(r10, r11, r13, r14)
                r0.f85921d = r9
            Lb2:
                return
        }

        public final int component1() {
                r0 = this;
                int r0 = r0.sfDrawable
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable copy(int r1) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$SFDrawable r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.SFDrawable) r4
                int r3 = r3.sfDrawable
                int r4 = r4.sfDrawable
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final int getSfDrawable() {
                r0 = this;
                int r0 = r0.sfDrawable
                return r0
        }

        public int hashCode() {
                r0 = this;
                int r0 = r0.sfDrawable
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SFDrawable(sfDrawable="
                r0.<init>(r1)
                int r2 = r2.sfDrawable
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage$Companion r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.Companion.$$INSTANCE
            com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage.Companion = r0
            return
    }

    /* JADX INFO: renamed from: Render-Iv8Zu3U, reason: not valid java name */
    void mo385RenderIv8Zu3U(long r1, java.lang.String r3, p506z0.InterfaceC6988n r4, int r5);
}
