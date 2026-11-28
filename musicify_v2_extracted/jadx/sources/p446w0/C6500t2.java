package p446w0;

import kotlin.Unit;
import p308oi.a;

/* JADX INFO: renamed from: w0.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6500t2 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f79762b;

    public /* synthetic */ C6500t2(int i10, a aVar) {
        this.f79761a = i10;
        this.f79762b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f79761a) {
            case 0:
                this.f79762b.invoke();
                return Boolean.TRUE;
            default:
                this.f79762b.invoke();
                return Unit.f62964a;
        }
    }
}
