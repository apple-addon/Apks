package W;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p024b0.T1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f24614e;

    public /* synthetic */ s0(Object obj, Object obj2, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f24610a = i11;
        this.f24612c = obj;
        this.f24613d = obj2;
        this.f24614e = interfaceC2826f;
        this.f24611b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f24610a) {
            case 0:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f24611b | 1);
                ((v0) this.f24612c).e(this.f24613d, (H0.h) this.f24614e, interfaceC6988n, iM);
                break;
            default:
                num.intValue();
                ((T1) this.f24612c).b((Object[]) this.f24613d, (p308oi.l) this.f24614e, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f24611b | 1));
                break;
        }
        return Unit.f62964a;
    }
}
