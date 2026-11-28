package p920w0;

import android.view.KeyEvent;
import kotlin.Unit;
import p089E1.C0953M;
import p649g1.C18621a;
import p649g1.C18622b;
import p649g1.C18623c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p902ui.InterfaceC23531b;

/* JADX INFO: renamed from: w0.J4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23932J4 implements InterfaceC21233l<C18622b, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f80082a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Float, Unit> f80083b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC23531b<Float> f80084c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f80085d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f80086e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f80087f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21222a<Unit> f80088g;

    /* JADX WARN: Multi-variable type inference failed */
    public C23932J4(boolean z10, InterfaceC21233l<? super Float, Unit> interfaceC21233l, InterfaceC23531b<Float> interfaceC23531b, int i10, boolean z11, float f10, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f80082a = z10;
        this.f80083b = interfaceC21233l;
        this.f80084c = interfaceC23531b;
        this.f80085d = i10;
        this.f80086e = z11;
        this.f80087f = f10;
        this.f80088g = interfaceC21222a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18622b c18622b) {
        KeyEvent keyEvent = c18622b.f60038a;
        if (!this.f80082a) {
            return Boolean.FALSE;
        }
        InterfaceC21233l<Float, Unit> interfaceC21233l = this.f80083b;
        if (interfaceC21233l == 0) {
            return Boolean.FALSE;
        }
        int iM24755j = C18623c.m24755j(keyEvent);
        boolean z10 = false;
        if (iM24755j == 2) {
            InterfaceC23531b<Float> interfaceC23531b = this.f80084c;
            float fAbs = Math.abs(interfaceC23531b.mo29856f().floatValue() - interfaceC23531b.mo29855e().floatValue());
            int i10 = this.f80085d;
            int i11 = i10 > 0 ? i10 + 1 : 100;
            float f10 = fAbs / i11;
            int i12 = this.f80086e ? -1 : 1;
            long jM1661b = C0953M.m1661b(keyEvent.getKeyCode());
            boolean zM24746a = C18621a.m24746a(jM1661b, C18621a.f60015d);
            float f11 = this.f80087f;
            if (zM24746a) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf((i12 * f10) + f11), interfaceC23531b));
            } else if (C18621a.m24746a(jM1661b, C18621a.f60016e)) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf(f11 - (i12 * f10)), interfaceC23531b));
            } else if (C18621a.m24746a(jM1661b, C18621a.f60018g)) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf((i12 * f10) + f11), interfaceC23531b));
            } else if (C18621a.m24746a(jM1661b, C18621a.f60017f)) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf(f11 - (i12 * f10)), interfaceC23531b));
            } else if (C18621a.m24746a(jM1661b, C18621a.f60033v)) {
                interfaceC21233l.invoke(interfaceC23531b.mo29855e());
            } else if (C18621a.m24746a(jM1661b, C18621a.f60034w)) {
                interfaceC21233l.invoke(interfaceC23531b.mo29856f());
            } else if (C18621a.m24746a(jM1661b, C18621a.f60008C)) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf(f11 - (C23539j.m29860h(i11 / 10, 1, 10) * f10)), interfaceC23531b));
            } else if (C18621a.m24746a(jM1661b, C18621a.f60009D)) {
                interfaceC21233l.invoke((Float) C23539j.m29863k(Float.valueOf((C23539j.m29860h(i11 / 10, 1, 10) * f10) + f11), interfaceC23531b));
            }
            z10 = true;
        } else if (iM24755j == 1) {
            long jM1661b2 = C0953M.m1661b(keyEvent.getKeyCode());
            if (C18621a.m24746a(jM1661b2, C18621a.f60015d) || C18621a.m24746a(jM1661b2, C18621a.f60016e) || C18621a.m24746a(jM1661b2, C18621a.f60018g) || C18621a.m24746a(jM1661b2, C18621a.f60017f) || C18621a.m24746a(jM1661b2, C18621a.f60033v) || C18621a.m24746a(jM1661b2, C18621a.f60034w) || C18621a.m24746a(jM1661b2, C18621a.f60008C) || C18621a.m24746a(jM1661b2, C18621a.f60009D)) {
                InterfaceC21222a<Unit> interfaceC21222a = this.f80088g;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
