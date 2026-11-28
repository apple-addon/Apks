package p312p1;

/* JADX INFO: renamed from: p1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5662i implements p312p1.InterfaceC5669l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p312p1.C5664j f67929a;

    public C5662i(p312p1.C5664j r1) {
            r0 = this;
            r0.<init>()
            r0.f67929a = r1
            return
    }

    @Override // p312p1.InterfaceC5669l0
    public final kotlin.Unit a(p312p1.C5665j0 r1) {
            r0 = this;
            p1.j r0 = r0.f67929a
            android.content.ClipboardManager r0 = r0.f67941a
            if (r1 != 0) goto La
            r0.clearPrimaryClip()
            goto Lf
        La:
            android.content.ClipData r1 = r1.f67942a
            r0.setPrimaryClip(r1)
        Lf:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // p312p1.InterfaceC5669l0
    public final p312p1.C5665j0 b() {
            r1 = this;
            p1.j r1 = r1.f67929a
            android.content.ClipboardManager r1 = r1.f67941a
            android.content.ClipData r1 = r1.getPrimaryClip()
            if (r1 == 0) goto L10
            p1.j0 r0 = new p1.j0
            r0.<init>(r1)
            return r0
        L10:
            r1 = 0
            return r1
    }

    @Override // p312p1.InterfaceC5669l0
    public final android.content.ClipboardManager c() {
            r0 = this;
            p1.j r0 = r0.f67929a
            android.content.ClipboardManager r0 = r0.f67941a
            return r0
    }
}
