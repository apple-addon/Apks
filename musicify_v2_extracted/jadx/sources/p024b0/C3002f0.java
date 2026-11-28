package p024b0;

import Bh.b;
import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.p;
import p311p0.p0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3002f0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f34500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f34501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34502d;

    public /* synthetic */ C3002f0(Object obj, h hVar, int i10, int i11) {
        this.f34499a = i11;
        this.f34502d = obj;
        this.f34500b = hVar;
        this.f34501c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f34499a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                b.c((p0) this.f34502d, this.f34500b, interfaceC6988n, o.m(this.f34501c | 1));
                break;
            default:
                int iM = o.m(this.f34501c | 1);
                p132g0.o.d((i) this.f34502d, this.f34500b, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
