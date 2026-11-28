package p765m9;

import android.util.TypedValue;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p195J3.C2521r;
import p871s9.InterfaceC23131b;

/* JADX INFO: renamed from: m9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20597a implements InterfaceC23131b {
    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: a */
    public final String mo27141a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.set_up_social_profile_block_title, "getString(...)");
    }

    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: b */
    public final String mo27142b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.set_up_social_profile_block_subtitle, "getString(...)");
    }

    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: c */
    public final float mo27143c() {
        TypedValue typedValue = new TypedValue();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getResources().getValue(R.dimen.standard_swoosh_image_aspect_ratio, typedValue, true);
        return typedValue.getFloat();
    }

    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: d */
    public final String mo27144d() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.get_started, "getString(...)");
    }

    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: e */
    public final String mo27145e(String str) {
        if (str == null) {
            return null;
        }
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AppleMusicApplication.C10541a.m15193a().getResources().getQuantityString(R.plurals.show_episodes, Integer.parseInt(str), Integer.valueOf(Integer.parseInt(str)));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // p871s9.InterfaceC23131b
    /* JADX INFO: renamed from: f */
    public final String mo27146f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.set_up_social_profile_block_subtitle, "getString(...)");
    }
}
