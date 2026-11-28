package p488Xb;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.utils.C15545b1;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0747b;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.C0764s;
import p131G1.C1483c;
import p149Gj.C1708A;
import p214K1.C3069a;
import p214K1.C3076h;
import p214K1.C3077i;
import p214K1.C3080l;
import p294O0.InterfaceC4280i;
import p295O1.C4302p;
import p295O1.C4303q;
import p438V0.C6989e0;
import p558b0.C9615L0;
import p558b0.C9618M0;
import p757m1.C20535o;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: Xb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7780d implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25665X f26568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f26569b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f26570c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3076h f26571d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f26572e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f26573f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map<String, C9615L0> f26574g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f26575h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f26576j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f26577k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC25623t0 f26578l;

    public C7780d(C25665X c25665x, InterfaceC4280i interfaceC4280i, long j10, C3076h c3076h, int i10, int i11, Map map, boolean z10, long j11, boolean z11, InterfaceC25623t0 interfaceC25623t0) {
        this.f26568a = c25665x;
        this.f26569b = interfaceC4280i;
        this.f26570c = j10;
        this.f26571d = c3076h;
        this.f26572e = i10;
        this.f26573f = i11;
        this.f26574g = map;
        this.f26575h = z10;
        this.f26576j = j11;
        this.f26577k = z11;
        this.f26578l = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        C25672c.b bVar;
        long j10;
        String displayText = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(displayText, "displayText");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(displayText) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            Typeface typefaceM19389a = C15545b1.m19389a((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b), "fonts/NotoSansSymbols.otf");
            InterfaceC25623t0 interfaceC25623t0 = this.f26578l;
            C25672c.b bVar2 = new C25672c.b();
            bVar2.m32018c(displayText);
            C25665X c25665x = this.f26568a;
            boolean z10 = this.f26575h;
            boolean z11 = this.f26577k;
            if (z10) {
                C25654L c25654l = c25665x.f88249a;
                C0759n c0759n = c25654l.f88201d;
                long j11 = c25654l.f88199b;
                C4303q.m6508g(j11);
                j10 = 1095216660480L;
                long j12 = j11 & 1095216660480L;
                float fM6500c = C4302p.m6500c(j11);
                float f10 = 2;
                long jM6517p = C4303q.m6517p(j12, fM6500c / f10);
                C19981l.m26522d(typefaceM19389a);
                C0764s c0764sM1359b = C0747b.m1359b(typefaceM19389a);
                C25654L c25654l2 = c25665x.f88249a;
                bVar = bVar2;
                long j13 = c25654l2.f88205h;
                long j14 = this.f26576j;
                int iM32023h = bVar.m32023h(new C25654L(j14, jM6517p, (C0761p) null, c0759n, (C0760o) null, c0764sM1359b, c25654l2.f88204g, j13, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65300));
                try {
                    bVar.m32018c(" ");
                    Unit unit = Unit.f64582a;
                    bVar.m32021f(iM32023h);
                    int iM32023h2 = bVar.m32023h(new C25654L(j14, c25654l2.f88199b, (C0761p) null, c25654l2.f88201d, (C0760o) null, C0747b.m1359b(typefaceM19389a), c25654l2.f88204g, c25654l2.f88205h, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65300));
                    try {
                        bVar.m32018c(C1708A.m2880k0((String) interfaceC25623t0.getValue()).toString());
                        bVar.m32021f(iM32023h2);
                        if (z11) {
                            long j15 = c25654l2.f88199b;
                            C4303q.m6508g(j15);
                            int iM32023h3 = bVar.m32023h(new C25654L(j14, C4303q.m6517p(j15 & 1095216660480L, C4302p.m6500c(j15) / f10), (C0761p) null, c25654l2.f88201d, (C0760o) null, C0747b.m1359b(typefaceM19389a), c25654l2.f88204g, c25654l2.f88205h, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65300));
                            try {
                                bVar.m32018c(" ");
                                bVar.m32021f(iM32023h3);
                            } catch (Throwable th2) {
                                bVar.m32021f(iM32023h3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        bVar.m32021f(iM32023h2);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    bVar.m32021f(iM32023h);
                    throw th4;
                }
            } else {
                bVar = bVar2;
                j10 = 1095216660480L;
            }
            if (z11) {
                if (!z10) {
                    long j16 = c25665x.f88249a.f88199b;
                    C4303q.m6508g(j16);
                    int iM32023h4 = bVar.m32023h(new C25654L(0L, C4303q.m6517p(j16 & j10, C4302p.m6500c(j16) / 2), (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65533));
                    try {
                        bVar.m32018c(" ");
                        Unit unit2 = Unit.f64582a;
                        bVar.m32021f(iM32023h4);
                    } catch (Throwable th5) {
                        bVar.m32021f(iM32023h4);
                        throw th5;
                    }
                }
                C9618M0.m13979a(bVar, "favorite_star_id");
            }
            C25672c c25672cM32024i = bVar.m32024i();
            C20535o c20535o = ExtensionsKt.f52459a;
            C19981l.m26525g(c25665x, "<this>");
            interfaceC25604n2.mo31810P(2079209243);
            C25665X c25665xM31994a = C25665X.m31994a(c25665x, 0L, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16711679);
            interfaceC25604n2.mo31804J();
            C23995S5.m30326c(c25672cM32024i, this.f26569b, this.f26570c, 0L, 0L, this.f26571d, 0L, 0, false, this.f26572e, this.f26573f, this.f26574g, null, c25665xM31994a, interfaceC25604n2, 0, 0, 146424);
        }
        return Unit.f64582a;
    }
}
