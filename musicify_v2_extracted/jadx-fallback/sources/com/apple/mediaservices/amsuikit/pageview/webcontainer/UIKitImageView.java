package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "LV0/O;", "bitmap", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;", "backgroundColor", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "<init>", "(LV0/O;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V", "", "Render", "(Lz0/n;I)V", "LV0/O;", "getBitmap", "()LV0/O;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitImageView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView {
    public static final int $stable = 8;
    private final V0.O bitmap;


    public UIKitImageView(V0.O r8, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor r9, com.apple.mediaservices.amskit.webcontainers.ViewRect r10) {
            r7 = this;
            java.lang.String r0 = "backgroundColor"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.l.g(r10, r0)
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r1.bitmap = r8
            return
    }

    private static final kotlin.Unit Render$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$0(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            r0 = -731993217(0xffffffffd45eab7f, float:-3.8254399E12)
            z0.q r4 = r8.i(r0)
            r8 = r9 & 6
            r0 = 2
            if (r8 != 0) goto L17
            boolean r8 = r4.C(r7)
            if (r8 == 0) goto L14
            r8 = 4
            goto L15
        L14:
            r8 = r0
        L15:
            r8 = r8 | r9
            goto L18
        L17:
            r8 = r9
        L18:
            r1 = r8 & 3
            if (r1 != r0) goto L28
            boolean r0 = r4.j()
            if (r0 != 0) goto L23
            goto L28
        L23:
            r4.I()
            r1 = r7
            goto L41
        L28:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView$Render$1
            r0.<init>(r7)
            r1 = 1719453930(0x667cc8ea, float:2.9843564E23)
            r2 = 1
            H0.h r3 = H0.i.c(r1, r2, r0, r4)
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r8 | 48
            r6 = 1
            r2 = 0
            r1 = r7
            r1.RenderFrame(r2, r3, r4, r5, r6)
        L41:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L4e
            com.apple.mediaservices.amsuikit.pageview.webcontainer.t r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.t
            r8.<init>(r1, r9)
            r7.f85921d = r8
        L4e:
            return
    }

    public final V0.O getBitmap() {
            r0 = this;
            V0.O r0 = r0.bitmap
            return r0
    }
}
