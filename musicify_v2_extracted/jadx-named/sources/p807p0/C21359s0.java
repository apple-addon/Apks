package p807p0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p214K1.EnumC3075g;
import p292Nj.C4054H;
import p294O0.InterfaceC4280i;
import p558b0.C9622N1;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.C9656Z0;
import p558b0.C9675e0;
import p558b0.EnumC9597F0;
import p558b0.InterfaceC9700m1;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21359s0 {

    /* JADX INFO: renamed from: p0.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21356r {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21353p0 f69378a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f69379b;

        public a(C21353p0 c21353p0, boolean z10) {
            this.f69378a = c21353p0;
            this.f69379b = z10;
        }

        @Override // p807p0.InterfaceC21356r
        /* JADX INFO: renamed from: a */
        public final long mo13967a() {
            return this.f69378a.m28119l(this.f69379b);
        }
    }

    /* JADX INFO: renamed from: p0.s0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9700m1 f69380a;

        public b(InterfaceC9700m1 interfaceC9700m1) {
            this.f69380a = interfaceC9700m1;
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6146e = C4054H.m6146e(new C9656Z0(interfaceC19043E, this.f69380a, null), continuation);
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6146e != enumC18475a) {
                objM6146e = Unit.f64582a;
            }
            return objM6146e == enumC18475a ? objM6146e : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: p0.s0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69381a;

        static {
            int[] iArr = new int[EnumC9597F0.values().length];
            try {
                iArr[EnumC9597F0.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9597F0.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9597F0.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69381a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28133a(boolean z10, EnumC3075g enumC3075g, C21353p0 c21353p0, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C9625O1 c9625o1M14004d;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31815e(enumC3075g.ordinal()) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c21353p0) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            int i12 = i11 & 14;
            boolean zMo31809O = (i12 == 4) | c25613qMo31819i.mo31809O(c21353p0);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C21349n0(c21353p0, z10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC9700m1 interfaceC9700m1 = (InterfaceC9700m1) objMo31795A;
            boolean zMo31797C = c25613qMo31819i.mo31797C(c21353p0) | (i12 == 4);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(c21353p0, z10);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21356r interfaceC21356r = (InterfaceC21356r) objMo31795A2;
            boolean zM31992h = C25664W.m31992h(c21353p0.m28121n().f3075b);
            int i13 = (int) (z10 ? c21353p0.m28121n().f3075b >> 32 : c21353p0.m28121n().f3075b & 4294967295L);
            C9641U0 c9641u0 = c21353p0.f69342d;
            float fM13981a = (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) ? 0.0f : C9622N1.m13981a(c9625o1M14004d.f34860a, i13);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC9700m1);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new b(interfaceC9700m1);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C21340j.m28089b(interfaceC21356r, z10, enumC3075g, zM31992h, 0L, fM13981a, C19051M.m25265b(aVar, interfaceC9700m1, (PointerInputEventHandler) objMo31795A3), c25613qMo31819i, (i11 << 3) & 1008, 16);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9675e0(z10, enumC3075g, c21353p0, i10);
        }
    }
}
