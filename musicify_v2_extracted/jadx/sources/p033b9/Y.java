package p033b9;

import I.C1260q0;
import kotlin.Unit;
import p308oi.a;
import p506z0.C7006w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f35460c;

    public /* synthetic */ Y(Object obj, a aVar, int i10) {
        this.f35458a = i10;
        this.f35459b = obj;
        this.f35460c = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        a aVar = this.f35460c;
        Object obj = this.f35459b;
        switch (this.f35458a) {
            case 0:
                int i10 = Z.f35461c;
                ((Z) obj).dismissAlertDialog();
                aVar.invoke();
                break;
            default:
                if (((C7006w0) obj).f86201a.get() == 0) {
                    ((C1260q0) aVar).invoke();
                }
                break;
        }
        return Unit.f62964a;
    }
}
