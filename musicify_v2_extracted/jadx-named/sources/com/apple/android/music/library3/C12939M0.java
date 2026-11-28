package com.apple.android.music.library3;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15582q0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p183Ic.InterfaceC2361f;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.InterfaceC5512A;
import p389Sb.C5858F0;
import p419U0.C6546f;
import p424U5.C6626J;
import p466W8.EnumC7426c;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9921f;
import p568bc.C9927l;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12939M0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f45715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f45716b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<String> f45717c;

    public C12939M0(String str, MediaEntity mediaEntity, boolean z10, InterfaceC25623t0<String> interfaceC25623t0) {
        this.f45715a = mediaEntity;
        this.f45716b = z10;
        this.f45717c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 2;
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            InterfaceC25623t0<String> interfaceC25623t0 = this.f45717c;
            interfaceC25623t0.getValue();
            MediaEntity mediaEntity = this.f45715a;
            mediaEntity.getImageAspectRatio();
            mediaEntity.getContentType();
            int contentType = mediaEntity.getContentType();
            interfaceC25604n2.mo31810P(-157487718);
            float fM19294B = ExtensionsKt.m19294B(((Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1529486548);
            int i11 = (int) ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36369a.invoke(EnumC7426c.f25137b, interfaceC25604n2, 6).f25133c;
            interfaceC25604n2.mo31804J();
            float f10 = fM19294B / i11;
            if (contentType == 30) {
                f10 /= 2;
            }
            int i12 = (int) f10;
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            int i13 = i12 % 50;
            if (i13 != 0) {
                i12 += 50 - i13;
            }
            float f11 = i12;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(aVar, mediaEntity.getImageAspectRatio(), false);
            interfaceC25604n2.mo31810P(-1743321762);
            C8364g c8364g = mediaEntity.getContentType() == 6 ? C8365h.f29043a : ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36231g;
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280iM8136a, c8364g);
            String value = interfaceC25623t0.getValue();
            String strM25649a = mediaEntity.getContentType() == 30 ? EnumC19326a.BOUNDED_BOX.m25649a() : EnumC19326a.SPECIFIC_RECTANGLE.m25649a();
            InterfaceC20527k interfaceC20527k = this.f45716b ? InterfaceC20527k.a.f66633d : InterfaceC20527k.a.f66631b;
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(C15582q0.m19468c(mediaEntity), interfaceC25604n2, 0);
            C6546f c6546f = new C6546f(jFloatToRawIntBits);
            interfaceC25604n2.mo31810P(-1015038678);
            boolean zMo31797C = interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31809O(interfaceC25623t0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6626J(mediaEntity, i10, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C5858F0.m8328a(interfaceC4280iM5179f, 0.0f, value, strM25649a, null, interfaceC20527k, null, null, 3, null, abstractC8041cM29691a, c6546f, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0, 8, 722);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
