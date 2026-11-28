package p242la;

import androidx.lifecycle.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L1<T extends androidx.lifecycle.b0> extends p184ic.a<com.apple.android.music.common.BaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.Bundle f63633f;

    public L1(androidx.fragment.app.ActivityC2871t r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r1.f63633f = r3
            return
    }

    @Override // p184ic.a, androidx.lifecycle.e0.c
    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r4) {
            r3 = this;
            android.os.Bundle r0 = r3.f63633f
            if (r0 == 0) goto Lf
            java.lang.String r1 = "intent_key_content_type"
            int r0 = r0.getInt(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 != 0) goto L13
            goto L1e
        L13:
            int r1 = r0.intValue()
            r2 = 45
            if (r1 != r2) goto L1e
            java.lang.Class<com.apple.android.music.profiles.RecordLabelViewModel> r4 = com.apple.android.music.profiles.RecordLabelViewModel.class
            goto L46
        L1e:
            if (r0 != 0) goto L21
            goto L2b
        L21:
            int r1 = r0.intValue()
            r2 = 6
            if (r1 != r2) goto L2b
            java.lang.Class<com.apple.android.music.profiles2.ArtistViewModel> r4 = com.apple.android.music.profiles2.ArtistViewModel.class
            goto L46
        L2b:
            if (r0 != 0) goto L2e
            goto L39
        L2e:
            int r1 = r0.intValue()
            r2 = 11
            if (r1 != r2) goto L39
            java.lang.Class<com.apple.android.music.profiles.CuratorViewModel> r4 = com.apple.android.music.profiles.CuratorViewModel.class
            goto L46
        L39:
            if (r0 != 0) goto L3c
            goto L46
        L3c:
            int r0 = r0.intValue()
            r1 = 12
            if (r0 != r1) goto L46
            java.lang.Class<com.apple.android.music.profiles.AppleCuratorViewModel> r4 = com.apple.android.music.profiles.AppleCuratorViewModel.class
        L46:
            androidx.lifecycle.b0 r3 = super.a(r4)
            java.lang.String r4 = "null cannot be cast to non-null type T of com.apple.android.music.profiles2.ProfileViewModelFactory.create"
            kotlin.jvm.internal.l.e(r3, r4)
            return r3
    }
}
