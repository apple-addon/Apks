package p285ng;

import Qe.a;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f66061a;

    public d(e eVar) {
        this.f66061a = eVar;
    }

    @Override // Re.H1
    public final void a(long j10, Bundle bundle, String str, String str2) {
        if (str == null || a.f66054a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        this.f66061a.f66062a.e(bundle2);
    }
}
