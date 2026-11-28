package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;", "", "<init>", "()V", "xmark", "", "getXmark", "()I", "chevronBackward", "getChevronBackward", "fromString", "name", "", "fromString$AMSUIKit_release", "(Ljava/lang/String;)Ljava/lang/Integer;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSymbolDrawables {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables INSTANCE = null;
    private static final int chevronBackward = 0;
    private static final int xmark = 0;

    static {
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables r0 = new com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables
            r0.<init>()
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.INSTANCE = r0
            int r0 = com.apple.applemediaservices.amsuikit.R.drawable.sf_xmark_monochrome_medium_medium
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.xmark = r0
            int r0 = com.apple.applemediaservices.amsuikit.R.drawable.sf_chevron_backward_monochrome_medium_medium
            com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.chevronBackward = r0
            return
    }

    private SFSymbolDrawables() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Integer fromString$AMSUIKit_release(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "chevron.backward"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L14
            int r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.chevronBackward
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L14:
            java.lang.String r0 = "xmark"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L23
            int r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.xmark
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L23:
            r0 = 0
            return r0
    }

    public final int getChevronBackward() {
            r0 = this;
            int r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.chevronBackward
            return r0
    }

    public final int getXmark() {
            r0 = this;
            int r0 = com.apple.mediaservices.amsuikit.utils.SFSymbolDrawables.xmark
            return r0
    }
}
