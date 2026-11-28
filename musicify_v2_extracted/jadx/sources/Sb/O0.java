package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19666c;

    public /* synthetic */ O0(Object obj, int i10, int i11, long j10) {
        this.f19664a = i11;
        this.f19666c = obj;
        this.f19665b = j10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f19664a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                P0.a((O0.i) this.f19666c, this.f19665b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p453w7.Z.a(this.f19665b, (String) this.f19666c, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
