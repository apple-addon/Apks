package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"/\u0010\u0011\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e*\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"", "TAG", "Ljava/lang/String;", "Lw1/K;", "LV0/y;", "AMSViewBackgroundColorKey", "Lw1/K;", "getAMSViewBackgroundColorKey", "()Lw1/K;", "Lw1/L;", "<set-?>", "getAmsViewBackgroundColor", "(Lw1/L;)J", "setAmsViewBackgroundColor-4WTKRHQ", "(Lw1/L;J)V", "getAmsViewBackgroundColor$delegate", "(Lw1/L;)Ljava/lang/Object;", "amsViewBackgroundColor", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewKt {
    static final /* synthetic */ p445vi.l<java.lang.Object>[] $$delegatedProperties = null;
    private static final p447w1.K<V0.C2558y> AMSViewBackgroundColorKey = null;
    private static final java.lang.String TAG = "UIKitView";

    static {
            kotlin.jvm.internal.r r0 = new kotlin.jvm.internal.r
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt> r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.class
            java.lang.String r2 = "amsViewBackgroundColor"
            java.lang.String r3 = "getAmsViewBackgroundColor(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"
            r4 = 1
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.j r0 = r1.e(r0)
            vi.l[] r1 = new p445vi.l[r4]
            r2 = 0
            r1[r2] = r0
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.$$delegatedProperties = r1
            w1.K r0 = new w1.K
            java.lang.String r1 = "AMSBackgroundColor"
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.AMSViewBackgroundColorKey = r0
            return
    }

    public static final p447w1.K<V0.C2558y> getAMSViewBackgroundColorKey() {
            w1.K<V0.y> r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.AMSViewBackgroundColorKey
            return r0
    }

    public static final long getAmsViewBackgroundColor(p447w1.L r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            w1.K<V0.y> r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.AMSViewBackgroundColorKey
            vi.l<java.lang.Object>[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.$$delegatedProperties
            r1 = 0
            r0 = r0[r1]
            r2.getClass()
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead"
            r2.<init>(r0)
            throw r2
    }

    private static java.lang.Object getAmsViewBackgroundColor$delegate(p447w1.L r0) {
            w1.K<V0.y> r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.AMSViewBackgroundColorKey
            return r0
    }

    /* JADX INFO: renamed from: setAmsViewBackgroundColor-4WTKRHQ, reason: not valid java name */
    public static final void m418setAmsViewBackgroundColor4WTKRHQ(p447w1.L r3, long r4) {
            java.lang.String r0 = "$this$amsViewBackgroundColor"
            kotlin.jvm.internal.l.g(r3, r0)
            w1.K<V0.y> r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.AMSViewBackgroundColorKey
            vi.l<java.lang.Object>[] r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewKt.$$delegatedProperties
            r2 = 0
            r1 = r1[r2]
            V0.y r1 = new V0.y
            r1.<init>(r4)
            r0.getClass()
            r3.d(r0, r1)
            return
    }
}
