package com.apple.mediaservices.amsuikit.p588ui.theme;

import com.apple.applemediaservices.amsuikit.C15686R;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p195J3.C2533x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "", "lightModeXMLTheme", "", "darkModeXMLTheme", "<init>", "(II)V", "getLightModeXMLTheme", "()I", "getDarkModeXMLTheme", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AMSUIKitWebContainerTheme {
    public static final int $stable = 0;
    private final int darkModeXMLTheme;
    private final int lightModeXMLTheme;

    /* JADX WARN: Illegal instructions before constructor call */
    public AMSUIKitWebContainerTheme() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    public static /* synthetic */ AMSUIKitWebContainerTheme copy$default(AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = aMSUIKitWebContainerTheme.lightModeXMLTheme;
        }
        if ((i12 & 2) != 0) {
            i11 = aMSUIKitWebContainerTheme.darkModeXMLTheme;
        }
        return aMSUIKitWebContainerTheme.copy(i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLightModeXMLTheme() {
        return this.lightModeXMLTheme;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDarkModeXMLTheme() {
        return this.darkModeXMLTheme;
    }

    public final AMSUIKitWebContainerTheme copy(int lightModeXMLTheme, int darkModeXMLTheme) {
        return new AMSUIKitWebContainerTheme(lightModeXMLTheme, darkModeXMLTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMSUIKitWebContainerTheme)) {
            return false;
        }
        AMSUIKitWebContainerTheme aMSUIKitWebContainerTheme = (AMSUIKitWebContainerTheme) other;
        return this.lightModeXMLTheme == aMSUIKitWebContainerTheme.lightModeXMLTheme && this.darkModeXMLTheme == aMSUIKitWebContainerTheme.darkModeXMLTheme;
    }

    public final int getDarkModeXMLTheme() {
        return this.darkModeXMLTheme;
    }

    public final int getLightModeXMLTheme() {
        return this.lightModeXMLTheme;
    }

    public int hashCode() {
        return Integer.hashCode(this.darkModeXMLTheme) + (Integer.hashCode(this.lightModeXMLTheme) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AMSUIKitWebContainerTheme(lightModeXMLTheme=");
        sb2.append(this.lightModeXMLTheme);
        sb2.append(", darkModeXMLTheme=");
        return C2533x.m4043d(sb2, this.darkModeXMLTheme, ')');
    }

    public AMSUIKitWebContainerTheme(int i10, int i11) {
        this.lightModeXMLTheme = i10;
        this.darkModeXMLTheme = i11;
    }

    public /* synthetic */ AMSUIKitWebContainerTheme(int i10, int i11, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? C15686R.style.Theme_AMSWebViewTheme_Light : i10, (i12 & 2) != 0 ? C15686R.style.Theme_AMSWebViewTheme_Dark : i11);
    }
}
