package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lkotlin/Function1;", "", "", "onClose", "<init>", "(Loi/l;)V", "animated", "dismiss", "(Z)V", "Render", "(Lz0/n;I)V", "Loi/l;", "getOnClose", "()Loi/l;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AdapterView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView {
    private final p308oi.l<java.lang.Boolean, kotlin.Unit> onClose;

    public AdapterView(p308oi.l<? super java.lang.Boolean, kotlin.Unit> r8) {
            r7 = this;
            java.lang.String r0 = "onClose"
            kotlin.jvm.internal.l.g(r8, r0)
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r1.onClose = r8
            return
    }

    private static final kotlin.Unit Render$lambda$0(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            r0.Render(r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.AdapterView r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = Render$lambda$0(r0, r1, r2, r3)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r0 = -1222317381(0xffffffffb724eabb, float:-9.829814E-6)
            z0.q r3 = r3.i(r0)
            r0 = r4 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r3.C(r2)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r4
            goto L18
        L17:
            r0 = r4
        L18:
            r0 = r0 & 3
            if (r0 != r1) goto L27
            boolean r0 = r3.j()
            if (r0 != 0) goto L23
            goto L27
        L23:
            r3.I()
            goto L40
        L27:
            z0.D1 r0 = r2.getPresentedView$AMSUIKit_release()
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView$PresentedView r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.PresentedView) r0
            if (r0 == 0) goto L38
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.getView()
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 != 0) goto L3c
            goto L40
        L3c:
            r1 = 0
            r0.Render(r3, r1)
        L40:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L4d
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.a r0 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.a
            r0.<init>(r2, r4)
            r3.f85921d = r0
        L4d:
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView, com.apple.mediaservices.amskit.webcontainers.IView
    public void dismiss(boolean r1) {
            r0 = this;
            oi.l<java.lang.Boolean, kotlin.Unit> r0 = r0.onClose
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r1)
            return
    }

    public final p308oi.l<java.lang.Boolean, kotlin.Unit> getOnClose() {
            r0 = this;
            oi.l<java.lang.Boolean, kotlin.Unit> r0 = r0.onClose
            return r0
    }
}
