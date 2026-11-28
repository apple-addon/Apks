package p927w7;

import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.InterfaceC0710q;
import p149Gj.C1722m;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p314P.C4544e;
import p388Sa.C5809n;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C23957N1;
import p920w0.C24033Y1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24340U implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f82257a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0710q f82258b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f82259c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18030a f82260d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f82261e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f82262f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MediaEntity f82263g;

    public C24340U(boolean z10, InterfaceC0710q interfaceC0710q, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC18030a interfaceC18030a, InterfaceC21222a<Unit> interfaceC21222a2, Context context, MediaEntity mediaEntity) {
        this.f82257a = z10;
        this.f82258b = interfaceC0710q;
        this.f82259c = interfaceC21222a;
        this.f82260d = interfaceC18030a;
        this.f82261e = interfaceC21222a2;
        this.f82262f = context;
        this.f82263g = mediaEntity;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i modifier = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(1786845230);
            interfaceC25604n2.mo31810P(1786851439);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (!this.f82257a) {
                interfaceC25604n2.mo31810P(24930969);
                InterfaceC21222a<Unit> interfaceC21222a = this.f82259c;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
                InterfaceC18030a interfaceC18030a = this.f82260d;
                boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(interfaceC18030a);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C4544e(interfaceC21222a, 5, interfaceC18030a);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(24938712);
                InterfaceC21222a<Unit> interfaceC21222a2 = this.f82261e;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21222a2) | interfaceC25604n2.mo31797C(interfaceC18030a);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1722m(interfaceC21222a2, 5, interfaceC18030a);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                modifier = this.f82258b.mo1290b(modifier, interfaceC21233l, (InterfaceC21222a) objMo31795A2);
            }
            InterfaceC4280i interfaceC4280i2 = modifier;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1786874652);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5809n(6);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C23957N1.m30300b((InterfaceC21222a) objMo31795A3, interfaceC4280i2, false, null, null, C1853i.m3073c(1760081792, true, new C24033Y1(this.f82262f, 1, this.f82263g), interfaceC25604n2), interfaceC25604n2, 1572870, 60);
        }
        return Unit.f64582a;
    }
}
