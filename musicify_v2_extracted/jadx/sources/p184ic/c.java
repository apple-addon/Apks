package p184ic;

import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.b0;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;
import com.apple.android.music.profiles.ArtistViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import com.apple.android.music.profiles.RecordLabelViewModel;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T extends b0> extends a<BaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f59776f;

    public c(ActivityC2871t activityC2871t, Bundle bundle) {
        super(activityC2871t, null);
        this.f59776f = bundle;
    }

    @Override // p184ic.a, androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        Class<GenericProfileViewModel> cls2;
        Bundle bundle = this.f59776f;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_content_type")) : null;
        if (numValueOf != null && numValueOf.intValue() == 45) {
            cls2 = RecordLabelViewModel.class;
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            cls2 = ArtistViewModel.class;
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            cls2 = CuratorViewModel.class;
        } else {
            cls2 = (numValueOf != null && numValueOf.intValue() == 12) ? AppleCuratorViewModel.class : GenericProfileViewModel.class;
        }
        T t9 = (T) super.a(cls2);
        l.e(t9, "null cannot be cast to non-null type T of com.apple.android.music.viewmodel.factory.ProfileViewModelFactory.create");
        return t9;
    }
}
