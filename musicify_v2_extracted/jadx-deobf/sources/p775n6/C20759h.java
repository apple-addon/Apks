package p775n6;

import ai.C8541r;
import java.io.IOException;
import kotlin.Unit;
import p292Nj.C4111l;
import p721jk.C19575D;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: n6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20759h implements InterfaceC19585f, InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19584e f67403a;

    /* JADX INFO: renamed from: b */
    public final C4111l f67404b;

    public C20759h(InterfaceC19584e interfaceC19584e, C4111l c4111l) {
        this.f67403a = interfaceC19584e;
        this.f67404b = c4111l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        try {
            this.f67403a.cancel();
        } catch (Throwable unused) {
        }
        return Unit.f64582a;
    }

    @Override // p721jk.InterfaceC19585f
    public final void onFailure(InterfaceC19584e interfaceC19584e, IOException iOException) {
        if (interfaceC19584e.isCanceled()) {
            return;
        }
        this.f67404b.resumeWith(C8541r.m11033a(iOException));
    }

    @Override // p721jk.InterfaceC19585f
    public final void onResponse(InterfaceC19584e interfaceC19584e, C19575D c19575d) {
        this.f67404b.resumeWith(c19575d);
    }
}
