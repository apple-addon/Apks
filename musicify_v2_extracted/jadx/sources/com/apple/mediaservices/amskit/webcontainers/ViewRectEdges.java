package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Top", "Left", "Bottom", "Right", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ViewRectEdges {
    Top(AppleMediaServicesCore.ViewRectEdges.top.value),
    Left(AppleMediaServicesCore.ViewRectEdges.left.value),
    Bottom(AppleMediaServicesCore.ViewRectEdges.bottom.value),
    Right(AppleMediaServicesCore.ViewRectEdges.right.value);

    private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());
    private final byte value;

    ViewRectEdges(byte b10) {
        this.value = b10;
    }

    public static p169hi.a<ViewRectEdges> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
    public final byte getValue() {
        return this.value;
    }
}
