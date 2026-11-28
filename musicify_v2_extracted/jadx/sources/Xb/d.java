package Xb;

import D1.s;
import Gj.A;
import V0.e0;
import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.b1;
import java.util.Map;
import kotlin.Unit;
import p024b0.L0;
import p024b0.M0;
import p252m1.C5461o;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;
import p507z1.L;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f26218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f26219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f26220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K1.h f26221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f26223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map<String, L0> f26224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f26225h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f26226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f26227k;
    public final /* synthetic */ InterfaceC7000t0 l;

    public d(X x10, O0.i iVar, long j10, K1.h hVar, int i10, int i11, Map map, boolean z10, long j11, boolean z11, InterfaceC7000t0 interfaceC7000t0) {
        this.f26218a = x10;
        this.f26219b = iVar;
        this.f26220c = j10;
        this.f26221d = hVar;
        this.f26222e = i10;
        this.f26223f = i11;
        this.f26224g = map;
        this.f26225h = z10;
        this.f26226j = j11;
        this.f26227k = z11;
        this.l = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        C7015c.b bVar;
        long j10;
        String displayText = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(displayText, "displayText");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(displayText) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Typeface typefaceA = b1.a((Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b), "fonts/NotoSansSymbols.otf");
            InterfaceC7000t0 interfaceC7000t0 = this.l;
            C7015c.b bVar2 = new C7015c.b();
            bVar2.c(displayText);
            X x10 = this.f26218a;
            boolean z10 = this.f26225h;
            boolean z11 = this.f26227k;
            if (z10) {
                L l = x10.f86331a;
                D1.n nVar = l.f86284d;
                long j11 = l.f86282b;
                O1.q.g(j11);
                j10 = 1095216660480L;
                long j12 = j11 & 1095216660480L;
                float fC = O1.p.c(j11);
                float f10 = 2;
                long jP = O1.q.p(j12, fC / f10);
                kotlin.jvm.internal.l.d(typefaceA);
                s sVarB = D1.b.b(typefaceA);
                L l10 = x10.f86331a;
                bVar = bVar2;
                long j13 = l10.f86288h;
                long j14 = this.f26226j;
                int iH = bVar.h(new L(j14, jP, (D1.p) null, nVar, (D1.o) null, sVarB, l10.f86287g, j13, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65300));
                try {
                    bVar.c(" ");
                    Unit unit = Unit.f62964a;
                    bVar.f(iH);
                    int iH2 = bVar.h(new L(j14, l10.f86282b, (D1.p) null, l10.f86284d, (D1.o) null, D1.b.b(typefaceA), l10.f86287g, l10.f86288h, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65300));
                    try {
                        bVar.c(A.k0((String) interfaceC7000t0.getValue()).toString());
                        bVar.f(iH2);
                        if (z11) {
                            long j15 = l10.f86282b;
                            O1.q.g(j15);
                            int iH3 = bVar.h(new L(j14, O1.q.p(j15 & 1095216660480L, O1.p.c(j15) / f10), (D1.p) null, l10.f86284d, (D1.o) null, D1.b.b(typefaceA), l10.f86287g, l10.f86288h, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65300));
                            try {
                                bVar.c(" ");
                                bVar.f(iH3);
                            } catch (Throwable th2) {
                                bVar.f(iH3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        bVar.f(iH2);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    bVar.f(iH);
                    throw th4;
                }
            } else {
                bVar = bVar2;
                j10 = 1095216660480L;
            }
            if (z11) {
                if (!z10) {
                    long j16 = x10.f86331a.f86282b;
                    O1.q.g(j16);
                    int iH4 = bVar.h(new L(0L, O1.q.p(j16 & j10, O1.p.c(j16) / 2), (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (K1.i) null, (e0) null, 65533));
                    try {
                        bVar.c(" ");
                        Unit unit2 = Unit.f62964a;
                        bVar.f(iH4);
                    } catch (Throwable th5) {
                        bVar.f(iH4);
                        throw th5;
                    }
                }
                M0.a(bVar, "favorite_star_id");
            }
            C7015c c7015cI = bVar.i();
            C5461o c5461o = ExtensionsKt.f51081a;
            kotlin.jvm.internal.l.g(x10, "<this>");
            interfaceC6988n2.P(2079209243);
            X xA = X.a(x10, 0L, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16711679);
            interfaceC6988n2.J();
            S5.c(c7015cI, this.f26219b, this.f26220c, 0L, 0L, this.f26221d, 0L, 0, false, this.f26222e, this.f26223f, this.f26224g, null, xA, interfaceC6988n2, 0, 0, 146424);
        }
        return Unit.f62964a;
    }
}
