package la;

import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.profiles.RecordLabelViewModel;
import com.apple.android.music.profiles2.ArtistViewModel;
import kotlin.jvm.internal.C19981l;
import p694ic.C19137a;

/* JADX INFO: renamed from: la.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20173L1<T extends AbstractC9159b0> extends C19137a<BaseViewModel> {

    /* JADX INFO: renamed from: f */
    public final Bundle f65262f;

    public C20173L1(ActivityC9033t activityC9033t, Bundle bundle) {
        super(activityC9033t, null);
        this.f65262f = bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Class<com.apple.android.music.profiles.AppleCuratorViewModel>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Class<com.apple.android.music.profiles.CuratorViewModel>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Class<com.apple.android.music.profiles2.ArtistViewModel>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Class<com.apple.android.music.profiles.RecordLabelViewModel>] */
    @Override // p694ic.C19137a, androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        Bundle bundle = this.f65262f;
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
        T t9 = (T) super.mo12234a(cls);
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of com.apple.android.music.profiles2.ProfileViewModelFactory.create");
        return t9;
    }
}
