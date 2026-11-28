package com.apple.mediaservices.amsuikit.ui.theme;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "", "lightModeXMLTheme", "", "darkModeXMLTheme", "<init>", "(II)V", "getLightModeXMLTheme", "()I", "getDarkModeXMLTheme", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSUIKitWebContainerTheme {
    public static final int $stable = 0;
    private final int darkModeXMLTheme;
    private final int lightModeXMLTheme;

    public AMSUIKitWebContainerTheme() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public AMSUIKitWebContainerTheme(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.lightModeXMLTheme = r1
            r0.darkModeXMLTheme = r2
            return
    }

    public /* synthetic */ AMSUIKitWebContainerTheme(int r1, int r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = com.apple.applemediaservices.amsuikit.R.style.Theme_AMSWebViewTheme_Light
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            int r2 = com.apple.applemediaservices.amsuikit.R.style.Theme_AMSWebViewTheme_Dark
        Lc:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme copy$default(com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r0, int r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = r0.lightModeXMLTheme
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            int r2 = r0.darkModeXMLTheme
        Lc:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r0 = r0.copy(r1, r2)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.lightModeXMLTheme
            return r0
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.darkModeXMLTheme
            return r0
    }

    public final com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme copy(int r1, int r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r0 = new com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r5 = (com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme) r5
            int r1 = r4.lightModeXMLTheme
            int r3 = r5.lightModeXMLTheme
            if (r1 == r3) goto L13
            return r2
        L13:
            int r4 = r4.darkModeXMLTheme
            int r5 = r5.darkModeXMLTheme
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int getDarkModeXMLTheme() {
            r0 = this;
            int r0 = r0.darkModeXMLTheme
            return r0
    }

    public final int getLightModeXMLTheme() {
            r0 = this;
            int r0 = r0.lightModeXMLTheme
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.lightModeXMLTheme
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r1.darkModeXMLTheme
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AMSUIKitWebContainerTheme(lightModeXMLTheme="
            r0.<init>(r1)
            int r1 = r2.lightModeXMLTheme
            r0.append(r1)
            java.lang.String r1 = ", darkModeXMLTheme="
            r0.append(r1)
            int r2 = r2.darkModeXMLTheme
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
