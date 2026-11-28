package p993z9;

import ai.C8541r;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p394Sh.AbstractC6206b;

/* JADX INFO: renamed from: z9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25771i extends AbstractC6206b {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4111l f89258c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25771i(C4111l c4111l) {
        super(0);
        this.f89258c = c4111l;
    }

    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        e10.getMessage();
        C4111l c4111l = this.f89258c;
        if (c4111l.isActive()) {
            c4111l.resumeWith(C8541r.m11033a(e10));
        } else {
            e10.getMessage();
        }
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(Object result) {
        C19981l.m26525g(result, "result");
        C4111l c4111l = this.f89258c;
        if (c4111l.isActive()) {
            c4111l.resumeWith(result);
        }
    }
}
