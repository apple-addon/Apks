package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.IBarButtonItem;
import com.apple.mediaservices.amskit.webcontainers.WebButtonModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R+\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R?\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0018j\u0002`\u00192\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0018j\u0002`\u00198V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010#\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u0016R+\u0010&\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010+\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020$8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R+\u00103\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0013\u001a\u0004\b5\u0010\t\"\u0004\b6\u0010\u0016R\u0014\u00109\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010'¨\u0006:"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;", "", "systemImage", "<init>", "(Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "debugDescription", "", "Render", "(Lz0/n;I)V", "Ljava/lang/Integer;", "getSystemImage", "()Ljava/lang/Integer;", "<set-?>", "accessibilityLabel$delegate", "Lz0/t0;", "getAccessibilityLabel", "setAccessibilityLabel", "(Ljava/lang/String;)V", "accessibilityLabel", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "action$delegate", "getAction", "()Loi/a;", "setAction", "(Loi/a;)V", "action", "iconUrl$delegate", "getIconUrl", "setIconUrl", "iconUrl", "", "isBold$delegate", "isBold", "()Z", "setBold", "(Z)V", "isEnabled$delegate", "isEnabled", "setEnabled", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "style$delegate", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "setStyle", "(Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;)V", TtmlNode.TAG_STYLE, "title$delegate", "getTitle", "setTitle", "title", "getHasActivityIndicator", "hasActivityIndicator", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitBarButtonItem extends UIKitView implements IBarButtonItem {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: accessibilityLabel$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 accessibilityLabel;

    /* JADX INFO: renamed from: action$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 action;

    /* JADX INFO: renamed from: iconUrl$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 iconUrl;

    /* JADX INFO: renamed from: isBold$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isBold;

    /* JADX INFO: renamed from: isEnabled$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 isEnabled;

    /* JADX INFO: renamed from: style$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 style;
    private final Integer systemImage;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 title;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(UIKitBarButtonItem uIKitBarButtonItem) {
            uIKitBarButtonItem.getAction().invoke();
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            if (UIKitBarButtonItem.this.getHasActivityIndicator()) {
                interfaceC6988n.P(-10937342);
                UIKitBarButtonItem.this.RenderSubViews(interfaceC6988n, 0);
                interfaceC6988n.J();
                return;
            }
            interfaceC6988n.P(-10650034);
            BarImage barImageFrom = BarImage.INSTANCE.from(UIKitBarButtonItem.this.getSystemImage(), UIKitBarButtonItem.this.getIconUrl());
            String accessibilityLabel = UIKitBarButtonItem.this.getAccessibilityLabel();
            boolean zIsBold = UIKitBarButtonItem.this.isBold();
            boolean zIsEnabled = UIKitBarButtonItem.this.isEnabled();
            WebButtonModel.Style style = UIKitBarButtonItem.this.getStyle();
            String title = UIKitBarButtonItem.this.getTitle();
            interfaceC6988n.P(5004770);
            boolean zC = interfaceC6988n.C(UIKitBarButtonItem.this);
            final UIKitBarButtonItem uIKitBarButtonItem = UIKitBarButtonItem.this;
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.k
                    @Override // p308oi.a
                    public final Object invoke() {
                        return UIKitBarButtonItem.AnonymousClass1.invoke$lambda$1$lambda$0(uIKitBarButtonItem);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            UIKitBarButtonItemKt.BarButtonItemContent(barImageFrom, accessibilityLabel, zIsBold, zIsEnabled, style, title, (p308oi.a) objA, interfaceC6988n, 0);
            UIKitBarButtonItem.this.RenderSubViews(interfaceC6988n, 0);
            interfaceC6988n.J();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitBarButtonItem() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasActivityIndicator() {
        List<UIKitView> subviews = getSubviews();
        if ((subviews instanceof Collection) && subviews.isEmpty()) {
            return false;
        }
        Iterator<T> it = subviews.iterator();
        while (it.hasNext()) {
            if (((UIKitView) it.next()) instanceof UIKitActivityIndicatorView) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1341804031);
        RenderFrame(null, H0.i.c(-1656369046, true, new AnonymousClass1(), interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView, com.apple.mediaservices.amskit.webcontainers.IView
    public String debugDescription() {
        return toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAccessibilityLabel() {
        return (String) this.accessibilityLabel.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public p308oi.a<Unit> getAction() {
        return (p308oi.a) this.action.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public String getIconUrl() {
        return (String) this.iconUrl.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebButtonModel.Style getStyle() {
        return (WebButtonModel.Style) this.style.getValue();
    }

    public final Integer getSystemImage() {
        return this.systemImage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public String getTitle() {
        return (String) this.title.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isBold() {
        return ((Boolean) this.isBold.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isEnabled() {
        return ((Boolean) this.isEnabled.getValue()).booleanValue();
    }

    public final void setAccessibilityLabel(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.accessibilityLabel.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public void setAction(p308oi.a<Unit> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this.action.setValue(aVar);
    }

    public final void setBold(boolean z10) {
        this.isBold.setValue(Boolean.valueOf(z10));
    }

    public final void setEnabled(boolean z10) {
        this.isEnabled.setValue(Boolean.valueOf(z10));
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public void setIconUrl(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.iconUrl.setValue(str);
    }

    public final void setStyle(WebButtonModel.Style style) {
        kotlin.jvm.internal.l.g(style, "<set-?>");
        this.style.setValue(style);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IBarButtonItem
    public void setTitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.title.setValue(str);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.debugDescription());
        sb2.append(", ");
        sb2.append("accessibilityLabel=" + getAccessibilityLabel() + ", ");
        sb2.append("iconUrl=" + getIconUrl() + ", ");
        sb2.append("isBold=" + isBold() + ", ");
        sb2.append("enable=" + isEnabled() + ", ");
        sb2.append("style=" + getStyle() + ", ");
        sb2.append("systemImage=" + this.systemImage + ", ");
        StringBuilder sb3 = new StringBuilder("title=");
        sb3.append(getTitle());
        sb2.append(sb3.toString());
        return sb2.toString();
    }

    public /* synthetic */ UIKitBarButtonItem(Integer num, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : num);
    }

    public UIKitBarButtonItem(Integer num) {
        super(null, null, null, 7, null);
        this.systemImage = num;
        this.accessibilityLabel = C4.f.h("");
        this.action = C4.f.h(new C4319j());
        this.iconUrl = C4.f.h("");
        this.isBold = C4.f.h(Boolean.FALSE);
        this.isEnabled = C4.f.h(Boolean.TRUE);
        this.style = C4.f.h(WebButtonModel.Style.Default);
        this.title = C4.f.h("");
    }
}
