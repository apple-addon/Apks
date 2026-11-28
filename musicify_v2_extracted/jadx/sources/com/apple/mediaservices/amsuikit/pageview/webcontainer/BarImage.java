package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import H.C1151a;
import J3.C1366x;
import S.C2062f1;
import S.J0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import p312p1.C5651c1;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \n2\u00020\u0001:\u0003\u000b\f\nJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "", "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "Companion", "SFDrawable", "IconUrl", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BarImage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$Companion;", "", "<init>", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "sfDrawable", "", "iconUrl", "", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final BarImage from(Integer sfDrawable, String iconUrl) {
            kotlin.jvm.internal.l.g(iconUrl, "iconUrl");
            if (sfDrawable != null) {
                return new SFDrawable(sfDrawable.intValue());
            }
            if (iconUrl.length() > 0) {
                return new IconUrl(iconUrl);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "iconUrl", "<init>", "(Ljava/lang/String;)V", "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIconUrl", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IconUrl implements BarImage {
        public static final int $stable = 0;
        private final String iconUrl;

        public IconUrl(String iconUrl) {
            kotlin.jvm.internal.l.g(iconUrl, "iconUrl");
            this.iconUrl = iconUrl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Render_Iv8Zu3U$lambda$1$lambda$0(IconUrl iconUrl, p447w1.L semantics) {
            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
            UIKitBarButtonItemKt.setIconImageResource(semantics, iconUrl.iconUrl);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Render_Iv8Zu3U$lambda$2(IconUrl iconUrl, long j10, String str, int i10, InterfaceC6988n interfaceC6988n, int i11) {
            iconUrl.mo385RenderIv8Zu3U(j10, str, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
            return Unit.f62964a;
        }

        public static /* synthetic */ IconUrl copy$default(IconUrl iconUrl, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = iconUrl.iconUrl;
            }
            return iconUrl.copy(str);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage
        /* JADX INFO: renamed from: Render-Iv8Zu3U */
        public void mo385RenderIv8Zu3U(final long j10, final String str, InterfaceC6988n interfaceC6988n, final int i10) {
            int i11;
            C6994q c6994qI = interfaceC6988n.i(1610498265);
            if ((i10 & 6) == 0) {
                i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= c6994qI.O(str) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                i11 |= c6994qI.O(this) ? 256 : 128;
            }
            if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                c6994qI.I();
            } else {
                String str2 = this.iconUrl;
                String str3 = str == null ? "" : str;
                O0.i iVarA = C5651c1.a(C2062f1.n(J0.a(O0.i.a.f14365a, 1.0f, false), UIKitBarButtonItemKt.IconSize), "UIKitBarButtonItem.Icon");
                c6994qI.P(5004770);
                boolean z10 = (i11 & 896) == 256;
                Object objA = c6994qI.A();
                if (z10 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new U(this, 1);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                Y5.r.b(str2, str3, p447w1.v.b(iVarA, false, (p308oi.l) objA), null, new V0.r(j10, 5), c6994qI, 0, 3832);
            }
            S0 s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.a
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        BarImage.IconUrl iconUrl = this.f52160a;
                        String str4 = str;
                        int i12 = i10;
                        return BarImage.IconUrl.Render_Iv8Zu3U$lambda$2(iconUrl, j10, str4, i12, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final IconUrl copy(String iconUrl) {
            kotlin.jvm.internal.l.g(iconUrl, "iconUrl");
            return new IconUrl(iconUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconUrl) && kotlin.jvm.internal.l.c(this.iconUrl, ((IconUrl) other).iconUrl);
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public int hashCode() {
            return this.iconUrl.hashCode();
        }

        public String toString() {
            return C1151a.f(new StringBuilder("IconUrl(iconUrl="), this.iconUrl, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;", "", "sfDrawable", "<init>", "(I)V", "LV0/y;", TtmlNode.ATTR_TTS_COLOR, "", "contentDesc", "", "Render-Iv8Zu3U", "(JLjava/lang/String;Lz0/n;I)V", "Render", "component1", "()I", "copy", "(I)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSfDrawable", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SFDrawable implements BarImage {
        public static final int $stable = 0;
        private final int sfDrawable;

        public SFDrawable(int i10) {
            this.sfDrawable = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Render_Iv8Zu3U$lambda$1$lambda$0(SFDrawable sFDrawable, p447w1.L semantics) {
            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
            UIKitBarButtonItemKt.setIconResource(semantics, sFDrawable.sfDrawable);
            return Unit.f62964a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Render_Iv8Zu3U$lambda$2(SFDrawable sFDrawable, long j10, String str, int i10, InterfaceC6988n interfaceC6988n, int i11) {
            sFDrawable.mo385RenderIv8Zu3U(j10, str, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
            return Unit.f62964a;
        }

        public static /* synthetic */ SFDrawable copy$default(SFDrawable sFDrawable, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = sFDrawable.sfDrawable;
            }
            return sFDrawable.copy(i10);
        }

        @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.BarImage
        /* JADX INFO: renamed from: Render-Iv8Zu3U */
        public void mo385RenderIv8Zu3U(long j10, final String str, InterfaceC6988n interfaceC6988n, final int i10) {
            int i11;
            long j11;
            C6994q c6994qI = interfaceC6988n.i(-1294478348);
            if ((i10 & 6) == 0) {
                i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= c6994qI.O(str) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                i11 |= c6994qI.O(this) ? 256 : 128;
            }
            if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                c6994qI.I();
                j11 = j10;
            } else {
                p025b1.d dVarB = p411u1.f.b(this.sfDrawable, c6994qI, 6);
                String str2 = str == null ? "" : str;
                O0.i iVarA = C5651c1.a(C2062f1.n(J0.a(O0.i.a.f14365a, 1.0f, false), UIKitBarButtonItemKt.IconSize), "UIKitBarButtonItem.Icon");
                c6994qI.P(5004770);
                boolean z10 = (i11 & 896) == 256;
                Object objA = c6994qI.A();
                if (z10 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Ba.X(this, 9);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                j11 = j10;
                R1.c(dVarB, str2, p447w1.v.b(iVarA, false, (p308oi.l) objA), j11, c6994qI, (i11 << 9) & 7168, 0);
            }
            S0 s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final long j12 = j11;
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.b
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        BarImage.SFDrawable sFDrawable = this.f52166a;
                        String str3 = str;
                        int i12 = i10;
                        return BarImage.SFDrawable.Render_Iv8Zu3U$lambda$2(sFDrawable, j12, str3, i12, (InterfaceC6988n) obj, iIntValue);
                    }
                };
            }
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSfDrawable() {
            return this.sfDrawable;
        }

        public final SFDrawable copy(int sfDrawable) {
            return new SFDrawable(sfDrawable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SFDrawable) && this.sfDrawable == ((SFDrawable) other).sfDrawable;
        }

        public final int getSfDrawable() {
            return this.sfDrawable;
        }

        public int hashCode() {
            return Integer.hashCode(this.sfDrawable);
        }

        public String toString() {
            return C1366x.d(new StringBuilder("SFDrawable(sfDrawable="), this.sfDrawable, ')');
        }
    }

    /* JADX INFO: renamed from: Render-Iv8Zu3U, reason: not valid java name */
    void mo385RenderIv8Zu3U(long j10, String str, InterfaceC6988n interfaceC6988n, int i10);
}
