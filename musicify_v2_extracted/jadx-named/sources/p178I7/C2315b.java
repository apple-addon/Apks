package p178I7;

import com.apple.android.music.model.subscription.MusicStatus;

/* JADX INFO: renamed from: I7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2315b {

    /* JADX INFO: renamed from: a */
    public MusicStatus f7454a;

    /* JADX INFO: renamed from: b */
    public MusicStatus f7455b;

    /* JADX INFO: renamed from: a */
    public final boolean m3644a() {
        return this.f7454a == MusicStatus.ENABLED;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3645b() {
        return this.f7455b != this.f7454a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3646c() {
        return this.f7454a != MusicStatus.DISABLED;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3647d() {
        return this.f7454a == MusicStatus.UNLINKED;
    }
}
