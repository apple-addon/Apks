package com.apple.mediaservices.amsuikit.p588ui.theme;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import p195J3.C2519q;
import p295O1.C4292f;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\bJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\b¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "", "LO1/f;", "contentHorizontalMargins", "scrollContentInlineBottomPadding", "<init>", "(FFLkotlin/jvm/internal/g;)V", "component1-D9Ej5fM", "()F", "component1", "component2-D9Ej5fM", "component2", "copy-YgX7TsA", "(FF)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getContentHorizontalMargins-D9Ej5fM", "getScrollContentInlineBottomPadding-D9Ej5fM", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AMSUIKitConstants {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float contentHorizontalMargins;
    private final float scrollContentInlineBottomPadding;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "default", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final AMSUIKitConstants m32743default(InterfaceC25604n interfaceC25604n, int i10) {
            Pair pair;
            interfaceC25604n.mo31810P(-1195083902);
            int i11 = ((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).smallestScreenWidthDp;
            if (i11 >= 728) {
                pair = new Pair(new C4292f(88), new C4292f(56));
            } else if (i11 >= 414) {
                pair = new Pair(new C4292f(44), new C4292f(16));
            } else if (i11 >= 375) {
                pair = new Pair(new C4292f(24), new C4292f(16));
            } else {
                float f10 = 16;
                pair = new Pair(new C4292f(f10), new C4292f(f10));
            }
            AMSUIKitConstants aMSUIKitConstants = new AMSUIKitConstants(((C4292f) pair.component1()).f14580a, ((C4292f) pair.component2()).f14580a, null);
            interfaceC25604n.mo31804J();
            return aMSUIKitConstants;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AMSUIKitConstants(float f10, float f11, C19976g c19976g) {
        this(f10, f11);
    }

    /* JADX INFO: renamed from: copy-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ AMSUIKitConstants m32737copyYgX7TsA$default(AMSUIKitConstants aMSUIKitConstants, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = aMSUIKitConstants.contentHorizontalMargins;
        }
        if ((i10 & 2) != 0) {
            f11 = aMSUIKitConstants.scrollContentInlineBottomPadding;
        }
        return aMSUIKitConstants.m32740copyYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getContentHorizontalMargins() {
        return this.contentHorizontalMargins;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    public final float getScrollContentInlineBottomPadding() {
        return this.scrollContentInlineBottomPadding;
    }

    /* JADX INFO: renamed from: copy-YgX7TsA, reason: not valid java name */
    public final AMSUIKitConstants m32740copyYgX7TsA(float contentHorizontalMargins, float scrollContentInlineBottomPadding) {
        return new AMSUIKitConstants(contentHorizontalMargins, scrollContentInlineBottomPadding, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMSUIKitConstants)) {
            return false;
        }
        AMSUIKitConstants aMSUIKitConstants = (AMSUIKitConstants) other;
        return C4292f.m6472e(this.contentHorizontalMargins, aMSUIKitConstants.contentHorizontalMargins) && C4292f.m6472e(this.scrollContentInlineBottomPadding, aMSUIKitConstants.scrollContentInlineBottomPadding);
    }

    /* JADX INFO: renamed from: getContentHorizontalMargins-D9Ej5fM, reason: not valid java name */
    public final float m32741getContentHorizontalMarginsD9Ej5fM() {
        return this.contentHorizontalMargins;
    }

    /* JADX INFO: renamed from: getScrollContentInlineBottomPadding-D9Ej5fM, reason: not valid java name */
    public final float m32742getScrollContentInlineBottomPaddingD9Ej5fM() {
        return this.scrollContentInlineBottomPadding;
    }

    public int hashCode() {
        return Float.hashCode(this.scrollContentInlineBottomPadding) + (Float.hashCode(this.contentHorizontalMargins) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AMSUIKitConstants(contentHorizontalMargins=");
        C2519q.m4022e(this.contentHorizontalMargins, ", scrollContentInlineBottomPadding=", sb2);
        sb2.append((Object) C4292f.m6473g(this.scrollContentInlineBottomPadding));
        sb2.append(')');
        return sb2.toString();
    }

    private AMSUIKitConstants(float f10, float f11) {
        this.contentHorizontalMargins = f10;
        this.scrollContentInlineBottomPadding = f11;
    }
}
