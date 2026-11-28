package Sb;

import S.C2057e;
import U.C2403c;
import U.InterfaceC2404d;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ui.modal.e1 f19685a;

        public a(com.apple.android.music.ui.modal.e1 e1Var) {
            this.f19685a = e1Var;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            com.apple.android.music.ui.modal.e1 e1Var = this.f19685a;
            e1Var.f50890f.invoke(e1Var.f50885a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f19686a;

        public b(List list) {
            this.f19686a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f19686a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f19687a;

        public c(List list) {
            this.f19687a = list;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                com.apple.android.music.ui.modal.e1 e1Var = (com.apple.android.music.ui.modal.e1) this.f19687a.get(iIntValue);
                interfaceC6988n2.P(153654702);
                Drawable drawable = e1Var.f50889e;
                interfaceC6988n2.P(1944621051);
                if (drawable != null) {
                    interfaceC6988n2.P(-1481639319);
                    float f10 = ((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
                    float f11 = Q2.f19720a;
                    float fCeil = ((f10 - f11) - (f11 * (((int) Math.ceil(4.5f)) - 1))) / 4.5f;
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(1944628397);
                    boolean zC = interfaceC6988n2.C(e1Var);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new a(e1Var);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    M2.a(drawable, fCeil, e1Var.f50886b, (p308oi.a) objA, interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(List<com.apple.android.music.ui.modal.e1> sharePlatforms, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(sharePlatforms, "sharePlatforms");
        C6994q c6994qI = interfaceC6988n.i(1514465870);
        if ((((c6994qI.C(sharePlatforms) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f10 = Q2.f19720a;
            S.T0 t9 = new S.T0(f10, f10, f10, f10);
            C2057e.j jVarG = C2057e.g(f10);
            c6994qI.P(1997368295);
            boolean zC = c6994qI.C(sharePlatforms);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new N2(sharePlatforms, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.b(null, null, t9, jVarG, null, null, false, null, (p308oi.l) objA, c6994qI, 24960, 491);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O2(i10, 0, sharePlatforms);
        }
    }
}
