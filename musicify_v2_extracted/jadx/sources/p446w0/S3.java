package p446w0;

import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S3 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f78573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f78574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f78575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f78576e;

    public /* synthetic */ S3(boolean z10, k kVar, C6510u5 c6510u5, f0 f0Var, int i10) {
        this.f78572a = i10;
        this.f78573b = z10;
        this.f78574c = kVar;
        this.f78575d = c6510u5;
        this.f78576e = f0Var;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f78572a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    B5.f78004a.a(this.f78573b, false, this.f78574c, null, this.f78575d, this.f78576e, 0.0f, 0.0f, interfaceC6988n, 100663296, 200);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    B5.f78004a.a(this.f78573b, false, this.f78574c, null, this.f78575d, this.f78576e, 0.0f, 0.0f, interfaceC6988n2, 100663296, 200);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
