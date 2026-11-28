package p466W8;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import java.util.Objects;
import p295O1.C4292f;
import p368Rb.C5068n;
import p568bc.C9927l;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7428e {

    /* JADX INFO: renamed from: a */
    public static final C7428e f25154a = new C7428e();

    /* JADX INFO: renamed from: a */
    public static EnumC7424a m9873a(InterfaceC25604n interfaceC25604n) {
        EnumC7424a enumC7424a;
        interfaceC25604n.mo31810P(581502891);
        float f10 = ((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp;
        boolean z10 = false;
        float f11 = C13449BR.repeatActionAllowed;
        if (C4292f.m6471a(f10, (float) 0) >= 0 && C4292f.m6471a(f10, f11) < 0) {
            enumC7424a = EnumC7424a.CLASS_1;
        } else {
            float f12 = EnumC15503K.SMALLEST_WIDTH_TABLET;
            if (C4292f.m6471a(f10, f11) >= 0 && C4292f.m6471a(f10, f12) < 0) {
                enumC7424a = EnumC7424a.CLASS_2;
            } else {
                float f13 = 727;
                if (C4292f.m6471a(f10, f12) >= 0 && C4292f.m6471a(f10, f13) < 0) {
                    enumC7424a = EnumC7424a.CLASS_3;
                } else {
                    float f14 = 982;
                    if (C4292f.m6471a(f10, f13) >= 0 && C4292f.m6471a(f10, f14) < 0) {
                        enumC7424a = EnumC7424a.CLASS_4;
                    } else {
                        float f15 = 1195;
                        if (C4292f.m6471a(f10, f14) >= 0 && C4292f.m6471a(f10, f15) < 0) {
                            z10 = true;
                        }
                        enumC7424a = z10 ? EnumC7424a.CLASS_5 : EnumC7424a.CLASS_6;
                    }
                }
            }
        }
        C4292f.m6473g(f10);
        Objects.toString(enumC7424a);
        interfaceC25604n.mo31804J();
        return enumC7424a;
    }

    /* JADX INFO: renamed from: b */
    public static float m9874b(EnumC7426c enumC7426c, EnumC7427d enumC7427d, boolean z10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        float f10;
        float f11;
        float f12;
        interfaceC25604n.mo31810P(-527916777);
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        float f13 = ((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp;
        if (enumC7427d == EnumC7427d.Swiping) {
            interfaceC25604n.mo31810P(-728112106);
            f10 = z10 ? 0 : ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36373e;
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-727943745);
            f10 = ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36371c;
            interfaceC25604n.mo31804J();
        }
        EnumC7426c enumC7426c2 = EnumC7426c.full;
        if (enumC7426c == enumC7426c2) {
            interfaceC25604n.mo31810P(-727820117);
            f11 = ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b - f10;
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-727733441);
            f11 = ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36374f;
            interfaceC25604n.mo31804J();
        }
        C25519E1 c25519e1 = C5068n.f17224c;
        float f14 = ((C9927l) interfaceC25604n.mo31835y(c25519e1)).f36370b;
        interfaceC25604n.mo31810P(-716206652);
        EnumC7427d enumC7427d2 = EnumC7427d.Stacked;
        float f15 = enumC7427d == enumC7427d2 ? ((C9927l) interfaceC25604n.mo31835y(c25519e1)).f36370b : f11 + f10;
        interfaceC25604n.mo31804J();
        if (enumC7426c != EnumC7426c.edgeToEdge) {
            C7425b c7425bInvoke = ((C9927l) interfaceC25604n.mo31835y(c25519e1)).f36369a.invoke(enumC7426c, interfaceC25604n, Integer.valueOf(i10 & 14));
            float f16 = 1.0f;
            if (enumC7426c == enumC7426c2 || enumC7426c == EnumC7426c.fullWidth) {
                f12 = 1.0f;
            } else {
                f12 = enumC7427d == enumC7427d2 ? c7425bInvoke.f25133c : c7425bInvoke.f25131a;
            }
            if (enumC7427d != enumC7427d2 && enumC7426c != enumC7426c2 && enumC7426c != EnumC7426c.fullWidth) {
                f16 = c7425bInvoke.f25132b;
            }
            f13 = ((((f13 - f14) - f15) - ((f12 - 1) * f10)) * f16) / f12;
        }
        interfaceC25604n.mo31804J();
        return f13;
    }

    /* JADX INFO: renamed from: c */
    public static int m9875c(EnumC7426c enumC7426c, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-2013871581);
        C7425b c7425bInvoke = ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36369a.invoke(enumC7426c, interfaceC25604n, Integer.valueOf(i10 & 14));
        int iCeil = (int) Math.ceil(c7425bInvoke.f25131a / c7425bInvoke.f25132b);
        interfaceC25604n.mo31804J();
        return iCeil;
    }
}
