package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19987r;
import p438V0.C7017y;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"/\u0010\u0011\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e*\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m26487d2 = {"", "TAG", "Ljava/lang/String;", "Lw1/K;", "LV0/y;", "AMSViewBackgroundColorKey", "Lw1/K;", "getAMSViewBackgroundColorKey", "()Lw1/K;", "Lw1/L;", "<set-?>", "getAmsViewBackgroundColor", "(Lw1/L;)J", "setAmsViewBackgroundColor-4WTKRHQ", "(Lw1/L;J)V", "getAmsViewBackgroundColor$delegate", "(Lw1/L;)Ljava/lang/Object;", "amsViewBackgroundColor", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitViewKt {
    static final /* synthetic */ InterfaceC23823l<Object>[] $$delegatedProperties = {C19965G.f64588a.mo26497e(new C19987r(UIKitViewKt.class, "amsViewBackgroundColor", "getAmsViewBackgroundColor(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1))};
    private static final C24252K<C7017y> AMSViewBackgroundColorKey = new C24252K<>("AMSBackgroundColor");
    private static final String TAG = "UIKitView";

    public static final C24252K<C7017y> getAMSViewBackgroundColorKey() {
        return AMSViewBackgroundColorKey;
    }

    public static final long getAmsViewBackgroundColor(InterfaceC24253L interfaceC24253L) {
        C19981l.m26525g(interfaceC24253L, "<this>");
        C24252K<C7017y> c24252k = AMSViewBackgroundColorKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[0];
        c24252k.getClass();
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    /* JADX INFO: renamed from: setAmsViewBackgroundColor-4WTKRHQ, reason: not valid java name */
    public static final void m32723setAmsViewBackgroundColor4WTKRHQ(InterfaceC24253L amsViewBackgroundColor, long j10) {
        C19981l.m26525g(amsViewBackgroundColor, "$this$amsViewBackgroundColor");
        C24252K<C7017y> c24252k = AMSViewBackgroundColorKey;
        InterfaceC23823l<Object> interfaceC23823l = $$delegatedProperties[0];
        C7017y c7017y = new C7017y(j10);
        c24252k.getClass();
        amsViewBackgroundColor.mo11527d(c24252k, c7017y);
    }
}
