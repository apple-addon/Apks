package p753lh;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import ee.C18297r;
import ee.InterfaceC18280a;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p096E8.C1034e;
import p096E8.C1038i;
import p1000zh.InterfaceC25929o;
import p253M0.C3586s;
import p292Nj.C4111l;
import p372Rf.InterfaceC5418q;
import p438V0.C6982b;
import p603dc.C18088c;
import p870s8.C23119a;

/* JADX INFO: renamed from: lh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20394f implements InterfaceC0873e, InterfaceC5418q, InterfaceC25929o, InterfaceC18280a {

    /* JADX INFO: renamed from: a */
    public Object f66154a;

    public /* synthetic */ C20394f(Object obj) {
        this.f66154a = obj;
    }

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public void mo1545a(InterfaceC0136b d10) {
        C19981l.m26525g(d10, "d");
        ((C4111l) this.f66154a).m6247u(new C3586s(d10, 10));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        C19981l.m26525g(throwable, "throwable");
        C23119a c23119a = ((C1034e) this.f66154a).f3276d;
        C1038i c1038i = new C1038i(C0001b.m5e("DownloadManagerV3 ", throwable.getMessage()));
        c23119a.getClass();
        c1038i.getMessage();
        C18088c.m24076c(c1038i);
    }

    @Override // ee.InterfaceC18280a
    /* JADX INFO: renamed from: b */
    public void mo1741b(Bitmap bitmap) {
        ((C18297r) this.f66154a).m24314c(bitmap, 3);
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public Object mo1280o() {
        return (Context) this.f66154a;
    }

    @Override // p1000zh.InterfaceC25929o
    public void onError(Throwable error) {
        C19981l.m26525g(error, "error");
        C4111l c4111l = (C4111l) this.f66154a;
        if (c4111l.isActive()) {
            c4111l.resumeWith(C8541r.m11033a(error));
        } else {
            error.getMessage();
        }
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public void onSuccess(Object t9) {
        C19981l.m26525g(t9, "t");
        C4111l c4111l = (C4111l) this.f66154a;
        if (c4111l.isActive()) {
            c4111l.resumeWith(t9);
        }
    }

    public C20394f() {
        this.f66154a = new C6982b();
    }
}
