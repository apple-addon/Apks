package Sb;

import kotlin.Unit;

/* JADX INFO: renamed from: Sb.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2219j3 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f20255b;

    public /* synthetic */ C2219j3(int i10, p308oi.a aVar) {
        this.f20254a = i10;
        this.f20255b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f20254a) {
            case 0:
                p308oi.a aVar = this.f20255b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                this.f20255b.invoke();
                break;
        }
        return Unit.f62964a;
    }
}
