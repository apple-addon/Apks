package p276n6;

import Nj.C1709l;
import java.io.IOException;
import jk.D;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import kotlin.Unit;
import p020ai.r;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC5167f, l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC5166e f65747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1709l f65748b;

    public h(InterfaceC5166e interfaceC5166e, C1709l c1709l) {
        this.f65747a = interfaceC5166e;
        this.f65748b = c1709l;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        try {
            this.f65747a.cancel();
        } catch (Throwable unused) {
        }
        return Unit.f62964a;
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(InterfaceC5166e interfaceC5166e, IOException iOException) {
        if (interfaceC5166e.isCanceled()) {
            return;
        }
        this.f65748b.resumeWith(r.a(iOException));
    }

    @Override // jk.InterfaceC5167f
    public final void onResponse(InterfaceC5166e interfaceC5166e, D d10) {
        this.f65748b.resumeWith(d10);
    }
}
