package p248lh;

import Ah.b;
import Dh.e;
import E8.i;
import M0.s;
import Nj.C1709l;
import Rf.q;
import V0.C2536b;
import android.content.Context;
import android.graphics.Bitmap;
import kotlin.jvm.internal.l;
import p080dc.c;
import p104ee.a;
import p104ee.r;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements e, q, o, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f64508a;

    public /* synthetic */ f(Object obj) {
        this.f64508a = obj;
    }

    @Override // p522zh.o
    public void a(b d10) {
        l.g(d10, "d");
        ((C1709l) this.f64508a).u(new s(d10, 10));
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        l.g(throwable, "throwable");
        p379s8.a aVar = ((E8.e) this.f64508a).f3271d;
        i iVar = new i(A.b.e("DownloadManagerV3 ", throwable.getMessage()));
        aVar.getClass();
        iVar.getMessage();
        c.c(iVar);
    }

    @Override // p104ee.a
    public void b(Bitmap bitmap) {
        ((r) this.f64508a).c(bitmap, 3);
    }

    @Override // Rf.s
    public Object o() {
        return (Context) this.f64508a;
    }

    @Override // p522zh.o
    public void onError(Throwable error) {
        l.g(error, "error");
        C1709l c1709l = (C1709l) this.f64508a;
        if (c1709l.isActive()) {
            c1709l.resumeWith(p020ai.r.a(error));
        } else {
            error.getMessage();
        }
    }

    @Override // p522zh.o, Ve.g
    public void onSuccess(Object t9) {
        l.g(t9, "t");
        C1709l c1709l = (C1709l) this.f64508a;
        if (c1709l.isActive()) {
            c1709l.resumeWith(t9);
        }
    }

    public f() {
        this.f64508a = new C2536b();
    }
}
