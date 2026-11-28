package Vb;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23831a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23833c;

    public /* synthetic */ V(N8.d dVar, String str) {
        this.f23833c = dVar;
        this.f23832b = str;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23831a) {
            case 0:
                ((InterfaceC7000t0) this.f23833c).setValue(this.f23832b);
                break;
            default:
                N8.d dVar = (N8.d) this.f23833c;
                if (dVar != null) {
                    dVar.j(this.f23832b);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ V(InterfaceC7000t0 interfaceC7000t0, String str) {
        this.f23832b = str;
        this.f23833c = interfaceC7000t0;
    }
}
