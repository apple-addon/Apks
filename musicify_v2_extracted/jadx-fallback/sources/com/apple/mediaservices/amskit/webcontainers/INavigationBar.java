package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001(J!\u0010\u0006\u001a\u00020\u00032\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\u001c\u0010'\u001a\u00020\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006)À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "Lkotlin/Function0;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "action", "setBackAction", "(Loi/a;)V", "", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "items", "updateLeftBarButtonItems", "(Ljava/util/List;)V", "updateRightBarButtonItems", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "animation", "swapTo", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V", "", "isHidden", "()Z", "setHidden", "(Z)V", "getPrefersLargeTitles", "setPrefersLargeTitles", "prefersLargeTitles", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "setStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V", "style", "isVisualEffectViewHidden", "setVisualEffectViewHidden", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "Style", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface INavigationBar extends com.apple.mediaservices.amskit.webcontainers.IView {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "", "internal", "", "<init>", "(Ljava/lang/String;IB)V", "getInternal$AMSKit_fullRelease", "()B", "RoundedButtons", "Alert", "AlertLarge", "AlertOnboardingKit", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Style extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style Alert = null;
        public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style AlertLarge = null;
        public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style AlertOnboardingKit = null;
        public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style RoundedButtons = null;
        private final byte internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;", "byte", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style fromByte$AMSKit_fullRelease(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style) r0
                    byte r1 = r0.getInternal$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style[] $values() {
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.RoundedButtons
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r1 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.Alert
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r2 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.AlertLarge
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r3 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.AlertOnboardingKit
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style[] r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style
                java.lang.String r1 = "RoundedButtons"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.RoundedButtons = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style
                java.lang.String r1 = "Alert"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.Alert = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style
                java.lang.String r1 = "AlertLarge"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.AlertLarge = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style
                java.lang.String r1 = "AlertOnboardingKit"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.AlertOnboardingKit = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style[] r0 = $values()
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.$ENTRIES = r0
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.Companion = r0
                return
        }

        private Style(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.internal = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style> r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style r1 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style[] values() {
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style[] r0 = com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.webcontainers.INavigationBar$Style[] r0 = (com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style[]) r0
                return r0
        }

        public final byte getInternal$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.internal
                return r0
        }
    }

    boolean getPrefersLargeTitles();

    com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style getStyle();

    java.lang.String getTitle();

    boolean isHidden();

    boolean isVisualEffectViewHidden();

    void setBackAction(p308oi.a<kotlin.Unit> r1);

    void setHidden(boolean r1);

    void setPrefersLargeTitles(boolean r1);

    void setStyle(com.apple.mediaservices.amskit.webcontainers.INavigationBar.Style r1);

    void setTitle(java.lang.String r1);

    void setVisualEffectViewHidden(boolean r1);

    void swapTo(com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1);

    void updateLeftBarButtonItems(java.util.List<? extends com.apple.mediaservices.amskit.webcontainers.IBarButtonItem> r1);

    void updateRightBarButtonItems(java.util.List<? extends com.apple.mediaservices.amskit.webcontainers.IBarButtonItem> r1);
}
