package Ba;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0968k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f1154b;

    public /* synthetic */ C0968k(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f1153a = i10;
        this.f1154b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f1153a) {
            case 0:
                this.f1154b.setValue(Boolean.FALSE);
                return Unit.f62964a;
            default:
                return C4.f.h(Boolean.valueOf(((String) this.f1154b.getValue()).length() > 0));
        }
    }
}
