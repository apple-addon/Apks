package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8537n;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.ViewAnimation;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0083\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJT\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0015J\u001a\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001cR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u0010\u001e¨\u00063"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;", "", "", "pushCount", "pageCount", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "navigationView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;", "factory", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "parent", "Lz0/t0;", "", "animated", "<init>", "(IILcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amskit/webcontainers/IView;Lz0/t0;)V", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "pop", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "push", "component1", "()I", "component2", "component3", "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "component4", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;", "component5", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "component6", "()Lz0/t0;", "copy", "(IILcom/apple/mediaservices/amskit/webcontainers/INavigationView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;Lcom/apple/mediaservices/amskit/webcontainers/IView;Lz0/t0;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getPushCount", "getPageCount", "Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "getNavigationView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactory;", "getFactory", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "getParent", "Lz0/t0;", "getAnimated", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final /* data */ class PageInfo {
    private final InterfaceC25623t0<Boolean> animated;
    private final UIKitViewFactory factory;
    private final INavigationView navigationView;
    private final int pageCount;
    private final IView parent;
    private final int pushCount;

    public PageInfo(int i10, int i11, INavigationView navigationView, UIKitViewFactory factory, IView iView, InterfaceC25623t0<Boolean> animated) {
        C19981l.m26525g(navigationView, "navigationView");
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(animated, "animated");
        this.pushCount = i10;
        this.pageCount = i11;
        this.navigationView = navigationView;
        this.factory = factory;
        this.parent = iView;
        this.animated = animated;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, int i10, int i11, INavigationView iNavigationView, UIKitViewFactory uIKitViewFactory, IView iView, InterfaceC25623t0 interfaceC25623t0, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = pageInfo.pushCount;
        }
        if ((i12 & 2) != 0) {
            i11 = pageInfo.pageCount;
        }
        if ((i12 & 4) != 0) {
            iNavigationView = pageInfo.navigationView;
        }
        if ((i12 & 8) != 0) {
            uIKitViewFactory = pageInfo.factory;
        }
        if ((i12 & 16) != 0) {
            iView = pageInfo.parent;
        }
        if ((i12 & 32) != 0) {
            interfaceC25623t0 = pageInfo.animated;
        }
        IView iView2 = iView;
        InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
        return pageInfo.copy(i10, i11, iNavigationView, uIKitViewFactory, iView2, interfaceC25623t1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPushCount() {
        return this.pushCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final INavigationView getNavigationView() {
        return this.navigationView;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UIKitViewFactory getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final IView getParent() {
        return this.parent;
    }

    public final InterfaceC25623t0<Boolean> component6() {
        return this.animated;
    }

    public final PageInfo copy(int pushCount, int pageCount, INavigationView navigationView, UIKitViewFactory factory, IView parent, InterfaceC25623t0<Boolean> animated) {
        C19981l.m26525g(navigationView, "navigationView");
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(animated, "animated");
        return new PageInfo(pushCount, pageCount, navigationView, factory, parent, animated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageInfo)) {
            return false;
        }
        PageInfo pageInfo = (PageInfo) other;
        return this.pushCount == pageInfo.pushCount && this.pageCount == pageInfo.pageCount && C19981l.m26521c(this.navigationView, pageInfo.navigationView) && C19981l.m26521c(this.factory, pageInfo.factory) && C19981l.m26521c(this.parent, pageInfo.parent) && C19981l.m26521c(this.animated, pageInfo.animated);
    }

    public final InterfaceC25623t0<Boolean> getAnimated() {
        return this.animated;
    }

    public final UIKitViewFactory getFactory() {
        return this.factory;
    }

    public final INavigationView getNavigationView() {
        return this.navigationView;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final IView getParent() {
        return this.parent;
    }

    public final int getPushCount() {
        return this.pushCount;
    }

    public int hashCode() {
        int iHashCode = (this.factory.hashCode() + ((this.navigationView.hashCode() + C2084W.m3470a(this.pageCount, Integer.hashCode(this.pushCount) * 31, 31)) * 31)) * 31;
        IView iView = this.parent;
        return this.animated.hashCode() + ((iHashCode + (iView == null ? 0 : iView.hashCode())) * 31);
    }

    public final ViewAnimation pop() {
        boolean zBooleanValue = this.animated.getValue().booleanValue();
        if (!zBooleanValue) {
            return ViewAnimation.None;
        }
        if (zBooleanValue) {
            return ViewAnimation.Pop;
        }
        throw new C8537n();
    }

    public final ViewAnimation push() {
        boolean zBooleanValue = this.animated.getValue().booleanValue();
        if (!zBooleanValue) {
            return ViewAnimation.None;
        }
        if (zBooleanValue) {
            return ViewAnimation.Push;
        }
        throw new C8537n();
    }

    public String toString() {
        return "PageInfo(pushCount=" + this.pushCount + ", pageCount=" + this.pageCount + ", navigationView=" + this.navigationView + ", factory=" + this.factory + ", parent=" + this.parent + ", animated=" + this.animated + ')';
    }
}
