package p242la;

import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.b0;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.profiles.RecordLabelViewModel;
import com.apple.android.music.profiles2.ArtistViewModel;
import kotlin.jvm.internal.l;
import p184ic.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L1<T extends b0> extends a<BaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f63633f;

    public L1(ActivityC2871t activityC2871t, Bundle bundle) {
        super(activityC2871t, null);
        this.f63633f = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Class<com.apple.android.music.profiles.AppleCuratorViewModel>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Class<com.apple.android.music.profiles.CuratorViewModel>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Class<com.apple.android.music.profiles2.ArtistViewModel>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Class<com.apple.android.music.profiles.RecordLabelViewModel>] */
    @Override // p184ic.a, androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        Bundle bundle = this.f63633f;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_content_type")) : null;
        if (numValueOf != null && numValueOf.intValue() == 45) {
            cls = RecordLabelViewModel.class;
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            cls = ArtistViewModel.class;
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            cls = CuratorViewModel.class;
        } else if (numValueOf != null && numValueOf.intValue() == 12) {
            cls = AppleCuratorViewModel.class;
        }
        T t9 = (T) super.a(cls);
        l.e(t9, "null cannot be cast to non-null type T of com.apple.android.music.profiles2.ProfileViewModelFactory.create");
        return t9;
    }
}
