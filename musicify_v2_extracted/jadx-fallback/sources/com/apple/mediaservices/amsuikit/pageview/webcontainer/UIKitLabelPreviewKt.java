package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "LabelTextAlignmentsPreview", "(Lz0/n;I)V", "LV0/y;", "PreviewBackgroundLight", "J", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitLabelPreviewKt {
    private static final long PreviewBackgroundLight = 0;

    static {
            r0 = 4293980400(0xfff0f0f0, double:2.1215081996E-314)
            long r0 = F3.m.e(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelPreviewKt.PreviewBackgroundLight = r0
            return
    }

    private static final void LabelTextAlignmentsPreview(p506z0.InterfaceC6988n r12, int r13) {
            r0 = -566102934(0xffffffffde41f46a, float:-3.493978E18)
            z0.q r9 = r12.i(r0)
            if (r13 != 0) goto L14
            boolean r12 = r9.j()
            if (r12 != 0) goto L10
            goto L14
        L10:
            r9.I()
            goto L28
        L14:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitLabelPreviewKt r12 = com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitLabelPreviewKt.INSTANCE
            oi.p r8 = r12.m390getLambda$396038106$AMSUIKit_release()
            r6 = 0
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 127(0x7f, float:1.78E-43)
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.AMSUIKitTheme(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L28:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L36
            com.apple.mediaservices.amsuikit.pageview.webcontainer.w r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.w
            r1 = 0
            r0.<init>(r13, r1)
            r12.f85921d = r0
        L36:
            return
    }

    private static final kotlin.Unit LabelTextAlignmentsPreview$lambda$0(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            LabelTextAlignmentsPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = LabelTextAlignmentsPreview$lambda$0(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ long access$getPreviewBackgroundLight$p() {
            long r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelPreviewKt.PreviewBackgroundLight
            return r0
    }
}
