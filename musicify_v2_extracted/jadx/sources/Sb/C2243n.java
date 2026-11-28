package Sb;

import Nj.C1709l;
import Nj.InterfaceC1705j;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.Set;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p263mc.AbstractC5499s;
import p291o1.InterfaceC5563g;
import p331q0.C5752c0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2243n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20324b;

    public /* synthetic */ C2243n(int i10, int i11, Object obj) {
        this.f20323a = i11;
        this.f20324b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081 A[Catch: all -> 0x0074, LOOP:0: B:13:0x003c->B:30:0x0081, LOOP_END, TryCatch #0 {all -> 0x0074, blocks: (B:6:0x0016, B:8:0x0026, B:10:0x002d, B:13:0x003c, B:15:0x004c, B:17:0x0058, B:19:0x0061, B:21:0x006a, B:26:0x0076, B:27:0x0079, B:30:0x0081, B:40:0x00a6, B:31:0x0084, B:32:0x008a, B:34:0x0090, B:36:0x0098, B:39:0x00a2), top: B:79:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00a6 A[SYNTHETIC] */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1705j<Unit> interfaceC1705jB;
        switch (this.f20323a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C2298v) this.f20324b).b((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(55));
                return Unit.f62964a;
            case 1:
                return PlaylistEditViewModel.getQuickActionData$lambda$4((PlaylistEditViewModel) this.f20324b, (K9.a) obj, (String) obj2);
            case 2:
                ((Integer) obj2).getClass();
                ((AbstractC5499s) this.f20324b).e1((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 3:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    O0.i.a aVar = O0.i.a.f14365a;
                    float f10 = C5752c0.f69106a;
                    O0.i iVarA = C2062f1.a(aVar, f10, f10);
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                    int iK = interfaceC6988n.K();
                    p506z0.J0 j0Q = interfaceC6988n.q();
                    O0.i iVarC = O0.h.c(iVarA, interfaceC6988n);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n.G();
                    if (interfaceC6988n.g()) {
                        interfaceC6988n.H(aVar2);
                    } else {
                        interfaceC6988n.r();
                    }
                    p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
                    p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    if (interfaceC6988n.g() || !kotlin.jvm.internal.l.c(interfaceC6988n.A(), Integer.valueOf(iK))) {
                        F9.f.d(iK, interfaceC6988n, iK, bVar);
                    }
                    p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                    ((H0.h) this.f20324b).invoke(interfaceC6988n, 0);
                    interfaceC6988n.u();
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                p506z0.U0 u9 = (p506z0.U0) this.f20324b;
                Set set = (Set) obj;
                synchronized (u9.f85932d) {
                    try {
                        if (((z0.U0.d) u9.f85949v.getValue()).compareTo(z0.U0.d.Idle) >= 0) {
                            F.L<Object> l = u9.f85937i;
                            if (set instanceof B0.e) {
                                F.X<T> x10 = ((B0.e) set).f764a;
                                Object[] objArr = x10.f3555b;
                                long[] jArr = x10.f3554a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j10 = jArr[i10];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((255 & j10) < 128) {
                                                    Object obj3 = objArr[(i10 << 3) + i12];
                                                    if (!(obj3 instanceof M0.x) || ((M0.x) obj3).h(1)) {
                                                        l.d(obj3);
                                                    }
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i11 == 8) {
                                                if (i10 != length) {
                                                    i10++;
                                                }
                                            }
                                        } else if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof M0.x) || ((M0.x) obj4).h(1)) {
                                        l.d(obj4);
                                    }
                                }
                            }
                            interfaceC1705jB = u9.B();
                        } else {
                            interfaceC1705jB = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (interfaceC1705jB != null) {
                    ((C1709l) interfaceC1705jB).resumeWith(Unit.f62964a);
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C2243n(Object obj, int i10) {
        this.f20323a = i10;
        this.f20324b = obj;
    }
}
