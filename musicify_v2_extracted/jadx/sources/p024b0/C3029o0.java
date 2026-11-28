package p024b0;

import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p311p0.p0;
import p453w7.I;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3029o0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34620a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34622c;

    public /* synthetic */ C3029o0(p0 p0Var, boolean z10, int i10) {
        this.f34622c = p0Var;
        this.f34621b = z10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f34620a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                B0.c((p0) this.f34622c, this.f34621b, interfaceC6988n, o.m(1));
                break;
            default:
                I.d(this.f34621b, (a) this.f34622c, interfaceC6988n, o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3029o0(boolean z10, a aVar, int i10) {
        this.f34621b = z10;
        this.f34622c = aVar;
    }
}
