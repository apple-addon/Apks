package lk;

import java.io.IOException;
import mk.AbstractC20708a;
import p939wk.C24741e;
import p939wk.C24758v;

/* JADX INFO: renamed from: lk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20416f extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20414d f66250e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20416f(C20414d c20414d, String str) {
        super(str, true);
        this.f66250e = c20414d;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        C20414d c20414d = this.f66250e;
        synchronized (c20414d) {
            if (!c20414d.f66225x || c20414d.f66226y) {
                return -1L;
            }
            try {
                c20414d.m26924p();
            } catch (IOException unused) {
                c20414d.f66209H = true;
            }
            try {
                if (c20414d.m26918j()) {
                    c20414d.m26922n();
                    c20414d.f66222j = 0;
                }
            } catch (IOException unused2) {
                c20414d.f66210L = true;
                c20414d.f66220g = C24758v.m30834a(new C24741e());
            }
            return -1L;
        }
    }
}
