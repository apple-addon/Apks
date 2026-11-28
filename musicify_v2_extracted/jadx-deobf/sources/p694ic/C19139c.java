package p694ic;

import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.profiles.AppleCuratorViewModel;
import com.apple.android.music.profiles.ArtistViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.profiles.GenericProfileViewModel;
import com.apple.android.music.profiles.RecordLabelViewModel;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ic.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19139c<T extends AbstractC9159b0> extends C19137a<BaseViewModel> {

    /* JADX INFO: renamed from: f */
    public final Bundle f61344f;

    public C19139c(ActivityC9033t activityC9033t, Bundle bundle) {
        super(activityC9033t, null);
        this.f61344f = bundle;
    }

    @Override // p694ic.C19137a, androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        Class<GenericProfileViewModel> cls2;
        Bundle bundle = this.f61344f;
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
        T t9 = (T) super.mo12234a(cls2);
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of com.apple.android.music.viewmodel.factory.ProfileViewModelFactory.create");
        return t9;
    }
}
