package p221k8;

import N8.q;
import O0.i;
import Rb.n;
import U0.d;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p036bc.g;
import p252m1.C5460n0;
import p308oi.l;
import p308oi.p;
import p371s0.c;
import p411u1.f;
import p446w0.C6443l0;
import p446w0.G1;
import p446w0.R1;
import p446w0.S5;
import p446w0.V3;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: k8.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5181d1 {

    /* JADX INFO: renamed from: k8.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f62340a;

        public a(String str) {
            this.f62340a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f62340a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35711o.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.d1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62341a;

        public b(boolean z10) {
            this.f62341a = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else if (this.f62341a) {
                interfaceC6988n2.P(-1252977566);
                R1.c(f.b(R.drawable.concerts_bubbletip_button_locationfill, interfaceC6988n2, 54), null, null, 0L, interfaceC6988n2, 48, 12);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1252853225);
                R1.c(c.a(), null, null, 0L, interfaceC6988n2, 48, 12);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final String filterLabel, final boolean z10, p308oi.a<Unit> aVar, final boolean z11, final l<? super d, Unit> onPositioned, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final p308oi.a<Unit> onShowPicker = aVar;
        kotlin.jvm.internal.l.g(filterLabel, "filterLabel");
        kotlin.jvm.internal.l.g(onShowPicker, "onShowPicker");
        kotlin.jvm.internal.l.g(onPositioned, "onPositioned");
        C6994q c6994qI = interfaceC6988n.i(-2128091832);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(filterLabel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onShowPicker) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onPositioned) ? 16384 : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            q qVar = (q) c6994qI.y(n.f17014i);
            i iVarB = ExtensionsKt.b(i.a.f14365a, "concert_hub_location_filter_chip", c6994qI);
            c6994qI.P(1329391777);
            boolean z12 = (i11 & 57344) == 16384;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z12 || objA == c0912a) {
                objA = new C5175b1(onPositioned, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarA = C5460n0.a(iVarB, (l) objA);
            float f10 = G1.f78194a;
            E1 e10 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e10)).l;
            long j11 = ((p036bc.a) c6994qI.y(e10)).l;
            long j12 = ((p036bc.a) c6994qI.y(e10)).f35623J;
            long j13 = ((p036bc.a) c6994qI.y(e10)).f35658p;
            long j14 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            int i12 = i11;
            V3 v3A = G1.a(j13, j14, 0L, j12, j10, j11, c6994qI, 2428);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(n.f17011f)).f35686k;
            c6994qI.P(1329399399);
            boolean zC = ((i12 & 896) == 256) | c6994qI.C(qVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                onShowPicker = aVar;
                objA2 = new Xa.a(onShowPicker, 3, qVar);
                c6994qI.t(objA2);
            } else {
                onShowPicker = aVar;
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6443l0.b(z10, (p308oi.a) objA2, H0.i.c(-1707265675, true, new a(filterLabel), c6994qI), iVarA, z10, H0.i.c(578378258, true, new b(z11), c6994qI), gVar, v3A, null, null, c6994q, ((i12 >> 3) & 14) | 196992 | ((i12 << 9) & 57344), 3648);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.c1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C5181d1.a(filterLabel, z10, onShowPicker, z11, onPositioned, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
