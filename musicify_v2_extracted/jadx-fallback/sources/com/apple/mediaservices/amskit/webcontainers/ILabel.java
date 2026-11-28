package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u000eR\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "Lcom/apple/mediaservices/amskit/webcontainers/IControl;", "text", "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textAlignment", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "getTextAlignment", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "setTextAlignment", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V", "TextAlignment", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ILabel extends com.apple.mediaservices.amskit.webcontainers.IControl {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue$AMSKit_fullRelease", "()I", "Natural", "Left", "Center", "Right", "Justified", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum TextAlignment extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment Center = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment Justified = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment Left = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment Natural = null;
        public static final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment Right = null;
        private final int value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment$Companion;", "", "<init>", "()V", "fromInt", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "value", "", "fromInt$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment fromInt$AMSKit_fullRelease(int r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = (com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment) r0
                    int r1 = r0.getValue$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment[] $values() {
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Natural
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Left
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r2 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Center
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r3 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Right
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r4 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Justified
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment[] r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment
                java.lang.String r1 = "Natural"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Natural = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment
                java.lang.String r1 = "Left"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Left = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment
                java.lang.String r1 = "Center"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Center = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment
                java.lang.String r1 = "Right"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Right = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment
                java.lang.String r1 = "Justified"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Justified = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment[] r0 = $values()
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.$ENTRIES = r0
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Companion = r0
                return
        }

        private TextAlignment(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment> r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = (com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment[] values() {
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment[] r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment[] r0 = (com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment[]) r0
                return r0
        }

        public final int getValue$AMSKit_fullRelease() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    java.lang.String getText();

    com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment getTextAlignment();

    void setText(java.lang.String r1);

    void setTextAlignment(com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment r1);
}
