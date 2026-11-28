package p515z9;

import Nj.C1709l;
import Sh.b;
import kotlin.jvm.internal.l;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1709l f87312c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(C1709l c1709l) {
        super(0);
        this.f87312c = c1709l;
    }

    @Override // p522zh.o
    public final void onError(Throwable e10) {
        l.g(e10, "e");
        e10.getMessage();
        C1709l c1709l = this.f87312c;
        if (c1709l.isActive()) {
            c1709l.resumeWith(r.a(e10));
        } else {
            e10.getMessage();
        }
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(Object result) {
        l.g(result, "result");
        C1709l c1709l = this.f87312c;
        if (c1709l.isActive()) {
            c1709l.resumeWith(result);
        }
    }
}
