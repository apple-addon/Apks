package Ta;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21275a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21277c;

    public /* synthetic */ c0(C2392q c2392q, C2388m c2388m, int i10) {
        this.f21276b = c2392q;
        this.f21277c = c2388m;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21275a) {
            case 0:
                ((Integer) obj2).getClass();
                j0.b((C2392q) this.f21276b, (C2388m) this.f21277c, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                kotlin.jvm.internal.C c10 = (kotlin.jvm.internal.C) this.f21276b;
                c10.f62966a += ((X.N) this.f21277c).f25206a.c(fFloatValue - c10.f62966a);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ c0(kotlin.jvm.internal.C c10, X.N n10) {
        this.f21276b = c10;
        this.f21277c = n10;
    }
}
