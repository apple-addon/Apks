package I7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.subscription.MusicStatus f7377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.model.subscription.MusicStatus f7378b;

    public final boolean a() {
            r1 = this;
            com.apple.android.music.model.subscription.MusicStatus r1 = r1.f7377a
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final boolean b() {
            r1 = this;
            com.apple.android.music.model.subscription.MusicStatus r0 = r1.f7378b
            com.apple.android.music.model.subscription.MusicStatus r1 = r1.f7377a
            if (r0 == r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final boolean c() {
            r1 = this;
            com.apple.android.music.model.subscription.MusicStatus r1 = r1.f7377a
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final boolean d() {
            r1 = this;
            com.apple.android.music.model.subscription.MusicStatus r1 = r1.f7377a
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }
}
