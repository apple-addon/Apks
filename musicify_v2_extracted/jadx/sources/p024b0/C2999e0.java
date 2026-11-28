package p024b0;

import Bh.b;
import H0.h;
import K1.g;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p251m0.q;
import p308oi.p;
import p311p0.p0;
import p311p0.s0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b0.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2999e0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34493a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34497e;

    public /* synthetic */ C2999e0(q qVar, boolean z10, h hVar, int i10) {
        this.f34496d = qVar;
        this.f34494b = z10;
        this.f34497e = hVar;
        this.f34495c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f34493a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = o.m(this.f34495c | 1);
                b.b((q) this.f34496d, this.f34494b, (h) this.f34497e, interfaceC6988n, iM);
                break;
            default:
                int iM2 = o.m(this.f34495c | 1);
                s0.a(this.f34494b, (g) this.f34496d, (p0) this.f34497e, interfaceC6988n, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2999e0(boolean z10, g gVar, p0 p0Var, int i10) {
        this.f34494b = z10;
        this.f34496d = gVar;
        this.f34497e = p0Var;
        this.f34495c = i10;
    }
}
