package p331q0;

import H0.h;
import H0.i;
import Sb.C2243n;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.p;
import p446w0.C6440k4;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: q0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5750b0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f69102b;

    public /* synthetic */ C5750b0(h hVar, int i10) {
        this.f69101a = 1;
        this.f69102b = hVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f69101a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    g1.a(((h1) interfaceC6988n.y(i1.f69200b)).f69191k, i.c(-1686273317, true, new C2243n((h) this.f69102b, 3), interfaceC6988n), interfaceC6988n, 48);
                } else {
                    interfaceC6988n.I();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                C6440k4.a((h) this.f69102b, (InterfaceC6988n) obj, o.m(55));
                break;
            default:
                try {
                    ((C6472p1) this.f69102b).f((Long) obj, (Long) obj2);
                    break;
                } catch (IllegalArgumentException unused) {
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C5750b0(Object obj, int i10) {
        this.f69101a = i10;
        this.f69102b = obj;
    }
}
