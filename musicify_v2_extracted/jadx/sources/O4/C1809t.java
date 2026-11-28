package O4;

import android.os.Bundle;

/* JADX INFO: renamed from: O4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1809t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R4.d f14728a;

    public C1809t(C1808s entry) {
        kotlin.jvm.internal.l.g(entry, "entry");
        this.f14728a = new R4.d(entry, entry.f14721b.f14633b.f16919e);
    }

    public C1809t(Bundle state) {
        kotlin.jvm.internal.l.g(state, "state");
        state.setClassLoader(C1809t.class.getClassLoader());
        this.f14728a = new R4.d(state);
    }
}
