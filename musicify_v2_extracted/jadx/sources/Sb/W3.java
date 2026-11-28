package Sb;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W3 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19922b;

    public /* synthetic */ W3(int i10, p308oi.a aVar) {
        this.f19921a = i10;
        this.f19922b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19921a) {
            case 0:
                p308oi.a aVar = this.f19922b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                this.f19922b.invoke();
                break;
        }
        return Unit.f62964a;
    }
}
