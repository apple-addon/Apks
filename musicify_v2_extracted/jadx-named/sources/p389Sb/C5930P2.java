package p389Sb;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.p586ui.modal.C15426e1;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p377S.C5559T0;
import p377S.C5584e;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.P2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5930P2 {

    /* JADX INFO: renamed from: Sb.P2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15426e1 f19939a;

        public a(C15426e1 c15426e1) {
            this.f19939a = c15426e1;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C15426e1 c15426e1 = this.f19939a;
            c15426e1.f52266f.invoke(c15426e1.f52261a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.P2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f19940a;

        public b(List list) {
            this.f19940a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f19940a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: Sb.P2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f19941a;

        public c(List list) {
            this.f19941a = list;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                C15426e1 c15426e1 = (C15426e1) this.f19941a.get(iIntValue);
                interfaceC25604n2.mo31810P(153654702);
                Drawable drawable = c15426e1.f52265e;
                interfaceC25604n2.mo31810P(1944621051);
                if (drawable != null) {
                    interfaceC25604n2.mo31810P(-1481639319);
                    float f10 = ((Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp;
                    float f11 = C5937Q2.f19974a;
                    float fCeil = ((f10 - f11) - (f11 * (((int) Math.ceil(4.5f)) - 1))) / 4.5f;
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31810P(1944628397);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(c15426e1);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new a(c15426e1);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C5909M2.m8341a(drawable, fCeil, c15426e1.f52262b, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8354a(List<C15426e1> sharePlatforms, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(sharePlatforms, "sharePlatforms");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1514465870);
        if ((((c25613qMo31819i.mo31797C(sharePlatforms) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float f10 = C5937Q2.f19974a;
            C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
            C5584e.j jVarM8186g = C5584e.m8186g(f10);
            c25613qMo31819i.mo31810P(1997368295);
            boolean zMo31797C = c25613qMo31819i.mo31797C(sharePlatforms);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5916N2(sharePlatforms, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8769b(null, null, c5559t0, jVarM8186g, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 24960, 491);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5923O2(i10, 0, sharePlatforms);
        }
    }
}
