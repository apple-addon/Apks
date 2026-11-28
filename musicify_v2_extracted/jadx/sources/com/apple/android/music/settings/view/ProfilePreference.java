package com.apple.android.music.settings.view;

import Nj.H;
import Nj.Y;
import Uj.q;
import W4.h;
import Xj.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.Preference;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/settings/view/ProfilePreference;", "Landroidx/preference/Preference;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfilePreference extends Preference implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l.g(context, "context");
        c cVar = Y.f13596a;
        H.a(q.f22955a);
        this.f32934g0 = R.layout.profile_preference;
    }

    @Override // androidx.preference.Preference
    public final void v(h hVar) {
        super.v(hVar);
        View view = hVar.f33215a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.setPadding(0, 0, 0, 0);
        Context context = this.f32921a;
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
