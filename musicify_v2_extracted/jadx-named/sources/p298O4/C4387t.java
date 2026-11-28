package p298O4;

import android.os.Bundle;
import kotlin.jvm.internal.C19981l;
import p361R4.C5007d;

/* JADX INFO: renamed from: O4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4387t {

    /* JADX INFO: renamed from: a */
    public final C5007d f14916a;

    public C4387t(C4386s entry) {
        C19981l.m26525g(entry, "entry");
        this.f14916a = new C5007d(entry, entry.f14909b.f14820b.f17135e);
    }

    public C4387t(Bundle state) {
        C19981l.m26525g(state, "state");
        state.setClassLoader(C4387t.class.getClassLoader());
        this.f14916a = new C5007d(state);
    }
}
