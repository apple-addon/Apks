package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import V0.C2558y;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"/\u0010\u0011\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e*\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"", "TAG", "Ljava/lang/String;", "Lw1/K;", "LV0/y;", "AMSViewBackgroundColorKey", "Lw1/K;", "getAMSViewBackgroundColorKey", "()Lw1/K;", "Lw1/L;", "<set-?>", "getAmsViewBackgroundColor", "(Lw1/L;)J", "setAmsViewBackgroundColor-4WTKRHQ", "(Lw1/L;J)V", "getAmsViewBackgroundColor$delegate", "(Lw1/L;)Ljava/lang/Object;", "amsViewBackgroundColor", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewKt {
    static final /* synthetic */ p445vi.l<Object>[] $$delegatedProperties = {kotlin.jvm.internal.G.f62970a.e(new kotlin.jvm.internal.r(UIKitViewKt.class, "amsViewBackgroundColor", "getAmsViewBackgroundColor(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1))};
    private static final p447w1.K<C2558y> AMSViewBackgroundColorKey = new p447w1.K<>("AMSBackgroundColor");
    private static final String TAG = "UIKitView";

    public static final p447w1.K<C2558y> getAMSViewBackgroundColorKey() {
        return AMSViewBackgroundColorKey;
    }

    public static final long getAmsViewBackgroundColor(p447w1.L l) {
        kotlin.jvm.internal.l.g(l, "<this>");
        p447w1.K<C2558y> k10 = AMSViewBackgroundColorKey;
        p445vi.l<Object> lVar = $$delegatedProperties[0];
        k10.getClass();
        p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    /* JADX INFO: renamed from: setAmsViewBackgroundColor-4WTKRHQ, reason: not valid java name */
    public static final void m418setAmsViewBackgroundColor4WTKRHQ(p447w1.L amsViewBackgroundColor, long j10) {
        kotlin.jvm.internal.l.g(amsViewBackgroundColor, "$this$amsViewBackgroundColor");
        p447w1.K<C2558y> k10 = AMSViewBackgroundColorKey;
        p445vi.l<Object> lVar = $$delegatedProperties[0];
        C2558y c2558y = new C2558y(j10);
        k10.getClass();
        amsViewBackgroundColor.d(k10, c2558y);
    }
}
