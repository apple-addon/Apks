package p225Kc;

import android.content.Context;
import java.util.HashMap;
import p170I.C2124k1;
import p228Kf.C3300f;
import p268Mf.C3736p;
import p372Rf.C5396B;
import p372Rf.C5417p;
import p372Rf.InterfaceC5418q;
import p753lh.C20394f;

/* JADX INFO: renamed from: Kc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3278s implements InterfaceC5418q {

    /* JADX INFO: renamed from: a */
    public final Object f11053a;

    /* JADX INFO: renamed from: b */
    public final Object f11054b;

    public C3278s(C20394f c20394f, C5417p c5417p, C2124k1 c2124k1) {
        this.f11053a = c20394f;
        this.f11054b = c5417p;
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public Object mo1280o() {
        return new C3736p((Context) ((C20394f) this.f11053a).f66154a, (C5396B) ((C5417p) this.f11054b).mo1280o(), new C3300f(2));
    }

    public C3278s() {
        this.f11053a = new HashMap();
        this.f11054b = new HashMap();
    }
}
