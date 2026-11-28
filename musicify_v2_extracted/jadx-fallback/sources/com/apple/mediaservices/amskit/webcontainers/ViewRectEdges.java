package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Top", "Left", "Bottom", "Right", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ViewRectEdges extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewRectEdges Bottom = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewRectEdges Left = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewRectEdges Right = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewRectEdges Top = null;
    private final byte value;

    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] $values() {
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Top
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r1 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Left
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r2 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Bottom
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r3 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Right
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.top
            byte r1 = r1.value
            java.lang.String r2 = "Top"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Top = r0
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.left
            byte r1 = r1.value
            java.lang.String r2 = "Left"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Left = r0
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.bottom
            byte r1 = r1.value
            java.lang.String r2 = "Bottom"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Bottom = r0
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRectEdges
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewRectEdges r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewRectEdges.right
            byte r1 = r1.value
            java.lang.String r2 = "Right"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.Right = r0
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] r0 = $values()
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.$ENTRIES = r0
            return
    }

    private ViewRectEdges(java.lang.String r1, int r2, byte r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.webcontainers.ViewRectEdges valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.ViewRectEdges> r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges r1 = (com.apple.mediaservices.amskit.webcontainers.ViewRectEdges) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] values() {
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] r0 = com.apple.mediaservices.amskit.webcontainers.ViewRectEdges.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[] r0 = (com.apple.mediaservices.amskit.webcontainers.ViewRectEdges[]) r0
            return r0
    }

    public final byte getValue$AMSKit_fullRelease() {
            r0 = this;
            byte r0 = r0.value
            return r0
    }
}
