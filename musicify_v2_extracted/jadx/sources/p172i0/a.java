package p172i0;

import H0.h;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p308oi.p;
import p331q0.g1;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f59388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f59389c;

    public /* synthetic */ a(Object obj, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f59387a = i11;
        this.f59388b = obj;
        this.f59389c = interfaceC2826f;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f59387a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((c) this.f59388b).b((p308oi.a) this.f59389c, interfaceC6988n, o.m(7));
                break;
            default:
                int iM = o.m(49);
                g1.a((X) this.f59388b, (h) this.f59389c, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
