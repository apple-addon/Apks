package com.apple.android.music.social.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SocialBadgeView extends android.view.View implements com.apple.android.music.common.views.InterfaceC3539f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p101eb.a f50520a;

    public SocialBadgeView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public SocialBadgeView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public SocialBadgeView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(android.graphics.Bitmap r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r2) {
            r1 = this;
            eb.a r0 = r1.f50520a
            if (r0 == 0) goto L7
            r0.a(r2)
        L7:
            super.onDraw(r2)
            return
    }

    public void setBadgeContentItem(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            if (r5 == 0) goto L39
            java.util.Collection r0 = r5.getSocialProfiles()
            if (r0 == 0) goto L39
            java.util.Collection r0 = r5.getSocialProfiles()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L13
            goto L39
        L13:
            eb.a r0 = r4.f50520a
            if (r0 != 0) goto L1e
            eb.a r0 = new eb.a
            r0.<init>(r4)
            r4.f50520a = r0
        L1e:
            eb.a r0 = r4.f50520a
            android.content.Context r1 = r4.getContext()
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            int r2 = r2.width
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            int r3 = r3.height
            r0.e(r2, r3, r1, r5)
            eb.a r4 = r4.f50520a
            int r5 = r4.f57203d
            r4.f57204e = r5
        L39:
            return
    }
}
