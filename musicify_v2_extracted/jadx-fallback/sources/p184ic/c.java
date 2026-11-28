package p184ic;

import androidx.lifecycle.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T extends androidx.lifecycle.b0> extends p184ic.a<com.apple.android.music.common.BaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Bundle f59776f;

    public c(androidx.fragment.app.ActivityC2871t r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r1.f59776f = r3
            return
    }

    @Override // p184ic.a, androidx.lifecycle.e0.c
    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
            r2 = this;
            android.os.Bundle r3 = r2.f59776f
            if (r3 == 0) goto Lf
            java.lang.String r0 = "intent_key_content_type"
            int r3 = r3.getInt(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L10
        Lf:
            r3 = 0
        L10:
            if (r3 != 0) goto L13
            goto L1e
        L13:
            int r0 = r3.intValue()
            r1 = 45
            if (r0 != r1) goto L1e
            java.lang.Class<com.apple.android.music.profiles.RecordLabelViewModel> r3 = com.apple.android.music.profiles.RecordLabelViewModel.class
            goto L49
        L1e:
            if (r3 != 0) goto L21
            goto L2b
        L21:
            int r0 = r3.intValue()
            r1 = 6
            if (r0 != r1) goto L2b
            java.lang.Class<com.apple.android.music.profiles.ArtistViewModel> r3 = com.apple.android.music.profiles.ArtistViewModel.class
            goto L49
        L2b:
            if (r3 != 0) goto L2e
            goto L39
        L2e:
            int r0 = r3.intValue()
            r1 = 11
            if (r0 != r1) goto L39
            java.lang.Class<com.apple.android.music.profiles.CuratorViewModel> r3 = com.apple.android.music.profiles.CuratorViewModel.class
            goto L49
        L39:
            if (r3 != 0) goto L3c
            goto L47
        L3c:
            int r3 = r3.intValue()
            r0 = 12
            if (r3 != r0) goto L47
            java.lang.Class<com.apple.android.music.profiles.AppleCuratorViewModel> r3 = com.apple.android.music.profiles.AppleCuratorViewModel.class
            goto L49
        L47:
            java.lang.Class<com.apple.android.music.profiles.GenericProfileViewModel> r3 = com.apple.android.music.profiles.GenericProfileViewModel.class
        L49:
            androidx.lifecycle.b0 r2 = super.a(r3)
            java.lang.String r3 = "null cannot be cast to non-null type T of com.apple.android.music.viewmodel.factory.ProfileViewModelFactory.create"
            kotlin.jvm.internal.l.e(r2, r3)
            return r2
    }
}
