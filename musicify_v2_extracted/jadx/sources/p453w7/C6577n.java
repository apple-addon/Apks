package p453w7;

import Ta.a0;
import com.apple.android.music.collection.mediaapi.viewmodel.j;
import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: w7.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6577n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f80513b;

    public /* synthetic */ C6577n(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f80512a = i10;
        this.f80513b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f80512a) {
            case 0:
                return Boolean.valueOf(a0.e((j) this.f80513b.getValue()));
            default:
                this.f80513b.setValue(Boolean.TRUE);
                return Unit.f62964a;
        }
    }
}
