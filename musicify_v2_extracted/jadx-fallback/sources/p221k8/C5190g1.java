package p221k8;

/* JADX INFO: renamed from: k8.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5190g1 implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c f62364a;

    public C5190g1(com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r1) {
            r0 = this;
            r0.<init>()
            r0.f62364a = r1
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
            r0 = this;
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            if (r2 != r1) goto L9
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r0 = r0.f62364a
            r0.invoke()
        L9:
            return
    }
}
