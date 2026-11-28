package lk;

import java.io.IOException;
import wk.C6715e;
import wk.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f64603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d dVar, String str) {
        super(str, true);
        this.f64603e = dVar;
    }

    @Override // mk.a
    public final long a() {
        d dVar = this.f64603e;
        synchronized (dVar) {
            if (!dVar.f64578x || dVar.f64579y) {
                return -1L;
            }
            try {
                dVar.p();
            } catch (IOException unused) {
                dVar.f64563H = true;
            }
            try {
                if (dVar.j()) {
                    dVar.n();
                    dVar.f64576j = 0;
                }
            } catch (IOException unused2) {
                dVar.f64564L = true;
                dVar.f64574g = v.a(new C6715e());
            }
            return -1L;
        }
    }
}
