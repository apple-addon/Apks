package I7;

import com.apple.android.music.model.subscription.MusicStatus;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MusicStatus f7377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MusicStatus f7378b;

    public final boolean a() {
        return this.f7377a == MusicStatus.ENABLED;
    }

    public final boolean b() {
        return this.f7378b != this.f7377a;
    }

    public final boolean c() {
        return this.f7377a != MusicStatus.DISABLED;
    }

    public final boolean d() {
        return this.f7377a == MusicStatus.UNLINKED;
    }
}
