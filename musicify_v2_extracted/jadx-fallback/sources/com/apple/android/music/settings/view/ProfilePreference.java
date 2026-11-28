package com.apple.android.music.settings.view;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/settings/view/ProfilePreference;", "Landroidx/preference/Preference;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfilePreference extends androidx.preference.Preference implements android.view.View.OnClickListener {
    public ProfilePreference(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Nj.H.a(r2)
            r2 = 2131559631(0x7f0d04cf, float:1.8744612E38)
            r1.f32934g0 = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // androidx.preference.Preference
    public final void v(W4.h r4) {
            r3 = this;
            super.v(r4)
            android.view.View r4 = r4.f33215a
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            r1 = 0
            r4.setPadding(r1, r1, r1, r1)
            android.content.Context r3 = r3.f32921a
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131166619(0x7f07059b, float:1.7947488E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r0.height = r1
            r4.setLayoutParams(r0)
            r0 = 2131364084(0x7f0a08f4, float:1.8347995E38)
            android.view.View r0 = r4.findViewById(r0)
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            if (r0 == 0) goto L34
            r1 = 2131232636(0x7f08077c, float:1.8081387E38)
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r1)
            r0.setImageDrawable(r3)
        L34:
            r3 = 2131364090(0x7f0a08fa, float:1.8348007E38)
            android.view.View r3 = r4.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            if (r3 == 0) goto L43
            r4 = 0
            r3.setText(r4)
        L43:
            return
    }
}
