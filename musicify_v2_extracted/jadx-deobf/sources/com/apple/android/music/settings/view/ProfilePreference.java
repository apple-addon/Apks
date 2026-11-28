package com.apple.android.music.settings.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p436Uj.C6890q;
import p462W4.C7415h;
import p496Xj.C7858c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/settings/view/ProfilePreference;", "Landroidx/preference/Preference;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ProfilePreference extends Preference implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
        C7858c c7858c = C4087Y.f13770a;
        C4054H.m6142a(C6890q.f23247a);
        this.f33434g0 = R.layout.profile_preference;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        View view = c7415h.f33718a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.setPadding(0, 0, 0, 0);
        Context context = this.f33421a;
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.shareplay_settings_profile_height);
        view.setLayoutParams(layoutParams);
        CustomImageView customImageView = (CustomImageView) view.findViewById(R.id.profile_image);
        if (customImageView != null) {
            customImageView.setImageDrawable(context.getDrawable(R.drawable.np_wrangler_monogram_person));
        }
        CustomTextView customTextView = (CustomTextView) view.findViewById(R.id.profile_name);
        if (customTextView != null) {
            customTextView.setText((CharSequence) null);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }
}
