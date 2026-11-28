package W8;

import O1.f;
import Rb.n;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;
import java.util.Objects;
import p036bc.l;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f24820a = new e();

    public static a a(InterfaceC6988n interfaceC6988n) {
        a aVar;
        interfaceC6988n.P(581502891);
        float f10 = ((Configuration) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
        boolean z10 = false;
        float f11 = BR.repeatActionAllowed;
        if (f.a(f10, (float) 0) >= 0 && f.a(f10, f11) < 0) {
            aVar = a.CLASS_1;
        } else {
            float f12 = K.SMALLEST_WIDTH_TABLET;
            if (f.a(f10, f11) >= 0 && f.a(f10, f12) < 0) {
                aVar = a.CLASS_2;
            } else {
                float f13 = 727;
                if (f.a(f10, f12) >= 0 && f.a(f10, f13) < 0) {
                    aVar = a.CLASS_3;
                } else {
                    float f14 = 982;
                    if (f.a(f10, f13) >= 0 && f.a(f10, f14) < 0) {
                        aVar = a.CLASS_4;
                    } else {
                        float f15 = 1195;
                        if (f.a(f10, f14) >= 0 && f.a(f10, f15) < 0) {
                            z10 = true;
                        }
                        aVar = z10 ? a.CLASS_5 : a.CLASS_6;
                    }
                }
            }
        }
        f.g(f10);
        Objects.toString(aVar);
        interfaceC6988n.J();
        return aVar;
    }

    public static float b(c cVar, d dVar, boolean z10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        float f10;
        float f11;
        float f12;
        interfaceC6988n.P(-527916777);
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        float f13 = ((Configuration) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
        if (dVar == d.Swiping) {
            interfaceC6988n.P(-728112106);
            f10 = z10 ? 0 : ((l) interfaceC6988n.y(n.f17008c)).f35820e;
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-727943745);
            f10 = ((l) interfaceC6988n.y(n.f17008c)).f35818c;
            interfaceC6988n.J();
        }
        c cVar2 = c.full;
        if (cVar == cVar2) {
            interfaceC6988n.P(-727820117);
            f11 = ((l) interfaceC6988n.y(n.f17008c)).f35817b - f10;
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-727733441);
            f11 = ((l) interfaceC6988n.y(n.f17008c)).f35821f;
            interfaceC6988n.J();
        }
        E1 e10 = n.f17008c;
        float f14 = ((l) interfaceC6988n.y(e10)).f35817b;
        interfaceC6988n.P(-716206652);
        d dVar2 = d.Stacked;
        float f15 = dVar == dVar2 ? ((l) interfaceC6988n.y(e10)).f35817b : f11 + f10;
        interfaceC6988n.J();
        if (cVar != c.edgeToEdge) {
            b bVarInvoke = ((l) interfaceC6988n.y(e10)).f35816a.invoke(cVar, interfaceC6988n, Integer.valueOf(i10 & 14));
            float f16 = 1.0f;
            if (cVar == cVar2 || cVar == c.fullWidth) {
                f12 = 1.0f;
            } else {
                f12 = dVar == dVar2 ? bVarInvoke.f24803c : bVarInvoke.f24801a;
            }
            if (dVar != dVar2 && cVar != cVar2 && cVar != c.fullWidth) {
                f16 = bVarInvoke.f24802b;
            }
            f13 = ((((f13 - f14) - f15) - ((f12 - 1) * f10)) * f16) / f12;
        }
        interfaceC6988n.J();
        return f13;
    }

    public static int c(c cVar, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-2013871581);
        b bVarInvoke = ((l) interfaceC6988n.y(n.f17008c)).f35816a.invoke(cVar, interfaceC6988n, Integer.valueOf(i10 & 14));
        int iCeil = (int) Math.ceil(bVarInvoke.f24801a / bVarInvoke.f24802b);
        interfaceC6988n.J();
        return iCeil;
    }
}
