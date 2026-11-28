package p311p0;

import K1.g;
import Nj.H;
import O0.i;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p024b0.C2999e0;
import p024b0.F0;
import p024b0.InterfaceC3024m1;
import p024b0.N1;
import p024b0.O1;
import p024b0.U0;
import p024b0.Z0;
import p173i1.E;
import p173i1.M;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0 f67695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f67696b;

        public a(p0 p0Var, boolean z10) {
            this.f67695a = p0Var;
            this.f67696b = z10;
        }

        @Override // p311p0.r
        public final long a() {
            return this.f67695a.l(this.f67696b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3024m1 f67697a;

        public b(InterfaceC3024m1 interfaceC3024m1) {
            this.f67697a = interfaceC3024m1;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(E e10, Continuation<? super Unit> continuation) {
            Object objE = H.e(new Z0(e10, this.f67697a, null), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objE != aVar) {
                objE = Unit.f62964a;
            }
            return objE == aVar ? objE : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f67698a;

        static {
            int[] iArr = new int[F0.values().length];
            try {
                iArr[F0.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F0.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[F0.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f67698a = iArr;
        }
    }

    public static final void a(boolean z10, g gVar, p0 p0Var, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        O1 o1D;
        C6994q c6994qI = interfaceC6988n.i(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.e(gVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(p0Var) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            int i12 = i11 & 14;
            boolean zO = (i12 == 4) | c6994qI.O(p0Var);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new n0(p0Var, z10);
                c6994qI.t(objA);
            }
            InterfaceC3024m1 interfaceC3024m1 = (InterfaceC3024m1) objA;
            boolean zC = c6994qI.C(p0Var) | (i12 == 4);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new a(p0Var, z10);
                c6994qI.t(objA2);
            }
            r rVar = (r) objA2;
            boolean zH = W.h(p0Var.n().f3072b);
            int i13 = (int) (z10 ? p0Var.n().f3072b >> 32 : p0Var.n().f3072b & 4294967295L);
            U0 u9 = p0Var.f67661d;
            float fA = (u9 == null || (o1D = u9.d()) == null) ? 0.0f : N1.a(o1D.f34333a, i13);
            i.a aVar = i.a.f14365a;
            boolean zC2 = c6994qI.C(interfaceC3024m1);
            Object objA3 = c6994qI.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new b(interfaceC3024m1);
                c6994qI.t(objA3);
            }
            C5627j.b(rVar, z10, gVar, zH, 0L, fA, M.b(aVar, interfaceC3024m1, (PointerInputEventHandler) objA3), c6994qI, (i11 << 3) & 1008, 16);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2999e0(z10, gVar, p0Var, i10);
        }
    }
}
