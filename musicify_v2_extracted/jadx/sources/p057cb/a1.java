package p057cb;

import kotlin.Unit;
import p308oi.a;
import p397t7.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a1 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f36900b;

    public /* synthetic */ a1(int i10, a aVar) {
        this.f36899a = i10;
        this.f36900b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36899a) {
            case 0:
                this.f36900b.invoke();
                return Unit.f62964a;
            case 1:
                return Float.valueOf(((b) this.f36900b.invoke()).f76113d);
            default:
                a aVar = this.f36900b;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
        }
    }
}
