package p132g0;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p221k8.H1;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f58439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f58441d;

    public /* synthetic */ r(i iVar, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f58438a = i11;
        this.f58439b = iVar;
        this.f58441d = interfaceC2826f;
        this.f58440c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f58438a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = o.m(this.f58440c | 1);
                u.b(this.f58439b, (h) this.f58441d, interfaceC6988n, iM);
                break;
            default:
                H1.a(o.m(this.f58440c | 1), this.f58439b, (a) this.f58441d, interfaceC6988n);
                break;
        }
        return Unit.f62964a;
    }
}
