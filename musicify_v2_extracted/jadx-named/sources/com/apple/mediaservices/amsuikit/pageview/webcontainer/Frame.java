package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.ViewPoint;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amskit.webcontainers.ViewSize;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p195J3.C2519q;
import p295O1.C4292f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B/\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b(\u0010\u000f¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "rect", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V", "LO1/f;", "width", "height", "x", "y", "(FFFFLkotlin/jvm/internal/g;)V", "toViewRect", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "component1-D9Ej5fM", "()F", "component1", "component2-D9Ej5fM", "component2", "component3-D9Ej5fM", "component3", "component4-D9Ej5fM", "component4", "copy-a9UjIt4", "(FFFF)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "getHeight-D9Ej5fM", "getX-D9Ej5fM", "getY-D9Ej5fM", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final /* data */ class Frame {
    private final float height;
    private final float width;
    private final float x;
    private final float y;

    public /* synthetic */ Frame(float f10, float f11, float f12, float f13, C19976g c19976g) {
        this(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ Frame m32699copya9UjIt4$default(Frame frame, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = frame.width;
        }
        if ((i10 & 2) != 0) {
            f11 = frame.height;
        }
        if ((i10 & 4) != 0) {
            f12 = frame.x;
        }
        if ((i10 & 8) != 0) {
            f13 = frame.y;
        }
        return frame.m32704copya9UjIt4(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name and from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final Frame m32704copya9UjIt4(float width, float height, float x10, float y10) {
        return new Frame(width, height, x10, y10, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Frame)) {
            return false;
        }
        Frame frame = (Frame) other;
        return C4292f.m6472e(this.width, frame.width) && C4292f.m6472e(this.height, frame.height) && C4292f.m6472e(this.x, frame.x) && C4292f.m6472e(this.y, frame.y);
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m32705getHeightD9Ej5fM() {
        return this.height;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m32706getWidthD9Ej5fM() {
        return this.width;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m32707getXD9Ej5fM() {
        return this.x;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m32708getYD9Ej5fM() {
        return this.y;
    }

    public int hashCode() {
        return Float.hashCode(this.y) + C1361g.m2290b(this.x, C1361g.m2290b(this.height, Float.hashCode(this.width) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Frame(width=");
        C2519q.m4022e(this.width, ", height=", sb2);
        C2519q.m4022e(this.height, ", x=", sb2);
        C2519q.m4022e(this.x, ", y=", sb2);
        sb2.append((Object) C4292f.m6473g(this.y));
        sb2.append(')');
        return sb2.toString();
    }

    public final ViewRect toViewRect() {
        return new ViewRect(new ViewPoint(this.x, this.y), new ViewSize(this.width, this.height));
    }

    private Frame(float f10, float f11, float f12, float f13) {
        this.width = f10;
        this.height = f11;
        this.x = f12;
        this.y = f13;
    }

    public Frame(float f10, float f11, float f12, float f13, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Frame(ViewRect rect) {
        this((float) rect.getSize().getWidth(), (float) rect.getSize().getHeight(), (float) rect.getOrigin().getX(), (float) rect.getOrigin().getY(), null);
        C19981l.m26525g(rect, "rect");
    }
}
