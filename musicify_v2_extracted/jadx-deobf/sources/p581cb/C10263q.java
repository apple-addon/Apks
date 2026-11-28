package p581cb;

import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1709B;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: cb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10263q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37683a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f37684b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37685c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37686d;

    public /* synthetic */ C10263q(InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, String str) {
        this.f37684b = interfaceC21233l;
        this.f37685c = interfaceC21237p;
        this.f37686d = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String newValue = (String) obj;
        switch (this.f37683a) {
            case 0:
                C19981l.m26525g(newValue, "newValue");
                String lowerCase = newValue.toLowerCase(Locale.ROOT);
                C19981l.m26524f(lowerCase, "toLowerCase(...)");
                StringBuilder sb2 = new StringBuilder();
                int length = lowerCase.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = lowerCase.charAt(i10);
                    if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                        sb2.append(cCharAt);
                    }
                }
                String strM2886q0 = C1709B.m2886q0(32, sb2.toString());
                this.f37684b.invoke(strM2886q0);
                ((InterfaceC21237p) this.f37685c).invoke(Boolean.valueOf(((String) this.f37686d).length() > 0), Boolean.valueOf(strM2886q0.length() > 0));
                break;
            default:
                C19981l.m26525g(newValue, "newVal");
                ((InterfaceC25623t0) this.f37685c).setValue(newValue);
                ((InterfaceC25623t0) this.f37686d).setValue(newValue);
                this.f37684b.invoke(newValue);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10263q(InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f37685c = interfaceC25623t0;
        this.f37686d = interfaceC25623t1;
        this.f37684b = interfaceC21233l;
    }
}
