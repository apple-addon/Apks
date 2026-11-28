package p260m9;

import J3.r;
import android.util.TypedValue;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p380s9.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {
    @Override // p380s9.b
    public final String a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.set_up_social_profile_block_title, "getString(...)");
    }

    @Override // p380s9.b
    public final String b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.set_up_social_profile_block_subtitle, "getString(...)");
    }

    @Override // p380s9.b
    public final float c() {
        TypedValue typedValue = new TypedValue();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getResources().getValue(R.dimen.standard_swoosh_image_aspect_ratio, typedValue, true);
        return typedValue.getFloat();
    }

    @Override // p380s9.b
    public final String d() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.get_started, "getString(...)");
    }

    @Override // p380s9.b
    public final String e(String str) {
        if (str == null) {
            return null;
        }
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getQuantityString(R.plurals.show_episodes, Integer.parseInt(str), Integer.valueOf(Integer.parseInt(str)));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // p380s9.b
    public final String f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.set_up_social_profile_block_subtitle, "getString(...)");
    }
}
