package ng;

import android.os.Bundle;
import p350Qe.C4788a;

/* JADX INFO: renamed from: ng.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20874d implements C4788a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20875e f67719a;

    public C20874d(C20875e c20875e) {
        this.f67719a = c20875e;
    }

    @Override // p371Re.InterfaceC5150H1
    /* JADX INFO: renamed from: a */
    public final void mo7455a(long j10, Bundle bundle, String str, String str2) {
        if (str == null || C20871a.f67712a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        this.f67719a.f67720a.m439e(bundle2);
    }
}
