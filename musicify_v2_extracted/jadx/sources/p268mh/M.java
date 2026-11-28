package p268mh;

import E5.b;
import L0.a;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import Nj.Y;
import O1.l;
import O1.m;
import O1.n;
import Uj.q;
import V0.AbstractC2555v;
import V0.I;
import V0.W;
import Vi.C2606c;
import Y0.e;
import Y0.g;
import Y0.h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.os.Trace;
import android.renderscript.RenderScript;
import android.view.Surface;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C;
import p020ai.r;
import p108ei.f;
import p150gi.c;
import p291o1.C5567i;
import p291o1.C5571k;
import p312p1.C5675o0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements InterfaceC5504a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f65504h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f65505i = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5514k f65506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RenderScript f65507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U f65508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X0.a f65509d = new X0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J0 f65510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f65512g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public M(C5514k c5514k) {
        this.f65506a = c5514k;
        this.f65507b = RenderScript.create((Context) C5567i.a(c5514k, AndroidCompositionLocals_androidKt.f29972b));
        this.f65512g = ((I) C5567i.a(c5514k, C5675o0.f67965g)).c();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #12 {all -> 0x0179, blocks: (B:46:0x00e9, B:51:0x00f9, B:76:0x017f), top: B:124:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16, types: [mh.M] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, mh.M] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [mh.M] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final Object c(M m10, e eVar, float f10, c cVar) throws Throwable {
        P p8;
        Throwable th2;
        ?? r10;
        Throwable th3;
        U u9;
        String str;
        Throwable th4;
        Throwable th5;
        String str2;
        int i10;
        e eVar2;
        int i11;
        String str3;
        String str4;
        ?? r11;
        String str5;
        C5514k c5514k;
        Throwable th6;
        String str6;
        Xj.c cVar2;
        Q q2;
        ?? r12;
        U u10;
        ?? r13;
        ?? r14;
        int i12 = 1;
        m10.getClass();
        if (cVar instanceof P) {
            p8 = (P) cVar;
            int i13 = p8.f65530k;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                p8.f65530k = i13 - Integer.MIN_VALUE;
            } else {
                p8 = new P(m10, cVar);
            }
        } else {
            p8 = new P(m10, cVar);
        }
        Object obj = p8.f65528h;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i14 = p8.f65530k;
        ?? r15 = 0;
        boolean z10 = false;
        try {
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i15 = p8.f65527g;
                    str6 = (String) p8.f65524d;
                    u10 = (U) p8.f65523c;
                    String str7 = (String) p8.f65522b;
                    M m11 = p8.f65521a;
                    try {
                        r.b(obj);
                        r12 = m11;
                        obj2 = str7;
                        m10 = i15;
                        Unit unit = Unit.f62964a;
                        p415u5.a.c(0, str6);
                        p415u5.a.b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                        try {
                            Bitmap bitmap = u10.f65539f;
                            e eVar3 = r12.f65512g;
                            C5514k c5514k2 = r12.f65506a;
                            eVar3.g(C5571k.g(c5514k2).f66481b0, (n) C5567i.a(c5514k2, C5675o0.f67971n), (((long) bitmap.getWidth()) << 32) | (((long) bitmap.getHeight()) & 4294967295L), new Di.r(bitmap, 3));
                            Trace.endSection();
                            r13 = m10;
                            r14 = obj2;
                            p415u5.a.c(r13, r14);
                            return Unit.f62964a;
                        } catch (Throwable th7) {
                            Trace.endSection();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        th6 = th8;
                        p415u5.a.c(0, str6);
                        throw th6;
                    }
                }
                i10 = p8.f65527g;
                f10 = p8.f65526f;
                str2 = p8.f65525e;
                U u11 = (U) p8.f65524d;
                String str8 = (String) p8.f65523c;
                eVar2 = (e) p8.f65522b;
                M m12 = p8.f65521a;
                try {
                    r.b(obj);
                    u9 = u11;
                    str = str2;
                    i11 = i10;
                    r11 = m12;
                    str5 = str8;
                    try {
                        Unit unit2 = Unit.f62964a;
                        try {
                            p415u5.a.c(0, str);
                            c5514k = r11.f65506a;
                            if (!c5514k.f14366H) {
                                r14 = str5;
                                r13 = i11;
                            } else {
                                if (f10 > 0.0f) {
                                    p415u5.a.a(0, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                                    try {
                                        cVar2 = Y.f13596a;
                                        q2 = new Q(u9, f10, null);
                                        p8.f65521a = r11;
                                        p8.f65522b = str5;
                                        p8.f65523c = u9;
                                        p8.f65524d = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                        p8.f65525e = null;
                                        p8.f65527g = i11 == true ? 1 : 0;
                                        p8.f65530k = 2;
                                        if (C1699g.f(cVar2, q2, p8) != obj2) {
                                            r12 = r11;
                                            m10 = i11 == true ? 1 : 0;
                                            u10 = u9;
                                            str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                            obj2 = str5;
                                            Unit unit3 = Unit.f62964a;
                                            p415u5.a.c(0, str6);
                                            p415u5.a.b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                                            Bitmap bitmap2 = u10.f65539f;
                                            e eVar4 = r12.f65512g;
                                            C5514k c5514k3 = r12.f65506a;
                                            eVar4.g(C5571k.g(c5514k3).f66481b0, (n) C5567i.a(c5514k3, C5675o0.f67971n), (((long) bitmap2.getWidth()) << 32) | (((long) bitmap2.getHeight()) & 4294967295L), new Di.r(bitmap2, 3));
                                            Trace.endSection();
                                            r13 = m10;
                                            r14 = obj2;
                                        }
                                        return obj2;
                                    } catch (Throwable th9) {
                                        th6 = th9;
                                        boolean z11 = i11 == true ? 1 : 0;
                                        str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                        p415u5.a.c(0, str6);
                                        throw th6;
                                    }
                                }
                                r11.f65512g.g(C5571k.g(c5514k).f66481b0, (n) C5567i.a(r11.f65506a, C5675o0.f67971n), eVar2.f26561u, new C2606c(eVar2, i12));
                                r14 = str5;
                                r13 = i11;
                            }
                            p415u5.a.c(r13, r14);
                            return Unit.f62964a;
                        } catch (Throwable th10) {
                            th3 = th10;
                            z10 = i11 == true ? 1 : 0;
                            str4 = str5;
                            th2 = th3;
                            r15 = z10;
                            r10 = str4;
                            p415u5.a.c(r15, r10);
                            throw th2;
                        }
                    } catch (Throwable th11) {
                        th5 = th11;
                        i10 = i11 == true ? 1 : 0;
                        str2 = str;
                        str3 = str5;
                        try {
                            p415u5.a.c(0, str2);
                            throw th5;
                        } catch (Throwable th12) {
                            th2 = th12;
                            r15 = i10;
                            r10 = str3;
                            p415u5.a.c(r15, r10);
                            throw th2;
                        }
                    }
                } catch (Throwable th13) {
                    th5 = th13;
                    str3 = str8;
                    p415u5.a.c(0, str2);
                    throw th5;
                }
            }
            r.b(obj);
            String str9 = "Haze-RenderScriptBlurEffect-updateSurface";
            p415u5.a.a(0, "Haze-RenderScriptBlurEffect-updateSurface");
            try {
                long j10 = eVar.f26561u;
                try {
                    u9 = m10.f65508c;
                    if (u9 == null || !l.b(u9.f65535b, j10)) {
                        if (u9 != null) {
                            u9.f65541h = true;
                            u9.f65536c.destroy();
                            u9.f65537d.destroy();
                            u9.f65538e.destroy();
                            u9.f65534a.destroy();
                        }
                        RenderScript renderScript = m10.f65507b;
                        kotlin.jvm.internal.l.f(renderScript, "renderScript");
                        u9 = new U(renderScript, j10);
                        m10.f65508c = u9;
                    }
                    str = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                    p415u5.a.a(0, "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface");
                    try {
                        Surface surface = u9.f65537d.getSurface();
                        kotlin.jvm.internal.l.f(surface, "getSurface(...)");
                        try {
                            try {
                                S.a(surface, eVar, C5571k.g(m10.f65506a).f66481b0, m10.f65509d);
                                p8.f65521a = m10;
                                p8.f65522b = eVar;
                                p8.f65523c = "Haze-RenderScriptBlurEffect-updateSurface";
                                p8.f65524d = u9;
                                p8.f65525e = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                p8.f65526f = f10;
                                p8.f65527g = 0;
                                p8.f65530k = 1;
                                try {
                                    Object objF = u9.f65540g.F(p8);
                                    if (objF != obj2) {
                                        objF = Unit.f62964a;
                                    }
                                    if (objF != obj2) {
                                        eVar2 = eVar;
                                        i11 = 0;
                                        str5 = str9;
                                        r11 = m10;
                                        Unit unit4 = Unit.f62964a;
                                        p415u5.a.c(0, str);
                                        c5514k = r11.f65506a;
                                        if (!c5514k.f14366H) {
                                            r14 = str5;
                                            r13 = i11;
                                        } else if (f10 > 0.0f) {
                                            p415u5.a.a(0, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                                            cVar2 = Y.f13596a;
                                            q2 = new Q(u9, f10, null);
                                            p8.f65521a = r11;
                                            p8.f65522b = str5;
                                            p8.f65523c = u9;
                                            p8.f65524d = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                            p8.f65525e = null;
                                            p8.f65527g = i11 == true ? 1 : 0;
                                            p8.f65530k = 2;
                                            if (C1699g.f(cVar2, q2, p8) != obj2) {
                                                r12 = r11;
                                                m10 = i11 == true ? 1 : 0;
                                                u10 = u9;
                                                str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                                obj2 = str5;
                                                Unit unit5 = Unit.f62964a;
                                                p415u5.a.c(0, str6);
                                                p415u5.a.b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                                                Bitmap bitmap3 = u10.f65539f;
                                                e eVar5 = r12.f65512g;
                                                C5514k c5514k4 = r12.f65506a;
                                                eVar5.g(C5571k.g(c5514k4).f66481b0, (n) C5567i.a(c5514k4, C5675o0.f67971n), (((long) bitmap3.getWidth()) << 32) | (((long) bitmap3.getHeight()) & 4294967295L), new Di.r(bitmap3, 3));
                                                Trace.endSection();
                                                r13 = m10;
                                                r14 = obj2;
                                            }
                                        } else {
                                            r11.f65512g.g(C5571k.g(c5514k).f66481b0, (n) C5567i.a(r11.f65506a, C5675o0.f67971n), eVar2.f26561u, new C2606c(eVar2, i12));
                                            r14 = str5;
                                            r13 = i11;
                                        }
                                        p415u5.a.c(r13, r14);
                                        return Unit.f62964a;
                                    }
                                    return obj2;
                                } catch (Throwable th14) {
                                    th4 = th14;
                                    th5 = th4;
                                    str2 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                    i10 = 0;
                                    str3 = str9;
                                    p415u5.a.c(0, str2);
                                    throw th5;
                                }
                            } catch (Throwable th15) {
                                th5 = th15;
                                str2 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                i10 = 0;
                                str3 = str9;
                                p415u5.a.c(0, str2);
                                throw th5;
                            }
                        } catch (Throwable th16) {
                            th4 = th16;
                        }
                    } catch (Throwable th17) {
                        th4 = th17;
                    }
                } catch (Throwable th18) {
                    th3 = th18;
                    str4 = str9;
                    th2 = th3;
                    r15 = z10;
                    r10 = str4;
                    p415u5.a.c(r15, r10);
                    throw th2;
                }
            } catch (Throwable th19) {
                th2 = th19;
                r10 = str9;
                p415u5.a.c(r15, r10);
                throw th2;
            }
        } catch (Throwable th20) {
            th2 = th20;
            r15 = m10;
            r10 = obj2;
            p415u5.a.c(r15, r10);
            throw th2;
        }
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(X0.c cVar) throws Throwable {
        X0.c cVar2;
        J0 j10;
        E1 e10 = AndroidCompositionLocals_androidKt.f29972b;
        C5514k c5514k = this.f65506a;
        final Context context = (Context) C5567i.a(c5514k, e10);
        final long j11 = c5514k.f65575b0;
        final C c10 = new C();
        c10.f62966a = C5516m.a(c5514k);
        C c11 = new C();
        float f10 = c10.f62966a;
        cVar.getDensity();
        float fA1 = cVar.A1(C5516m.f(c5514k)) * f10;
        c11.f62966a = fA1;
        if (fA1 > 25.0f) {
            c10.f62966a = (25.0f / fA1) * c10.f62966a;
            c11.f62966a = 25.0f;
        }
        e eVar = this.f65512g;
        if (l.b(eVar.f26561u, 0L) || (j10 = this.f65510e) == null || !j10.isActive()) {
            this.f65511f = false;
            cVar2 = cVar;
            e eVarA = C5507d.a(cVar2, c5514k, c10.f62966a, c5514k.f65574a0, j11);
            if (eVarA != null) {
                eVarA.i(C5516m.i(c5514k));
                if (l.b(eVar.f26561u, 0L)) {
                    C1699g.d(f.f57341a, new N(this, eVarA, c11, null));
                } else {
                    G gF2 = c5514k.f2();
                    Xj.c cVar3 = Y.f13596a;
                    this.f65510e = C1699g.c(gF2, q.f22955a.z0(), null, new O(this, eVarA, c11, null), 2);
                }
            }
        } else {
            this.f65511f = true;
            cVar2 = cVar;
        }
        final X0.c cVar4 = cVar2;
        p133g1.c.m(c5514k, new p308oi.l() { // from class: mh.K
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                AbstractC2555v abstractC2555vA;
                e layer = (e) obj;
                kotlin.jvm.internal.l.g(layer, "layer");
                final M m10 = this.f65494a;
                layer.h(m10.f65506a.f65581h0);
                C5514k c5514k2 = m10.f65506a;
                layer.i(C5516m.i(c5514k2));
                InterfaceC5520q.a aVar = c5514k2.f65582i0;
                if (aVar == null || (abstractC2555vA = C5509f.a(aVar)) == null) {
                    abstractC2555vA = null;
                }
                final AbstractC2555v abstractC2555v = abstractC2555vA;
                if (abstractC2555v != null) {
                    h hVar = layer.f26542a;
                    if (hVar.f26588y != 1) {
                        hVar.f26588y = 1;
                        hVar.f();
                    }
                }
                X0.c cVar5 = cVar4;
                long jB = m.b(cVar5.c());
                final C c12 = c10;
                final Context context2 = context;
                final long j12 = j11;
                cVar5.h1(jB, layer, new p308oi.l() { // from class: mh.L
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) throws Throwable {
                        X0.e eVar2;
                        long j13;
                        X0.e eVar3;
                        AbstractC2555v abstractC2555v2;
                        X0.e eVar4;
                        X0.e record = (X0.e) obj2;
                        kotlin.jvm.internal.l.g(record, "$this$record");
                        long j14 = j12;
                        long j15 = j14 ^ (-9223372034707292160L);
                        long jF = U0.f.f(record.c(), c12.f62966a);
                        M m11 = m10;
                        C5507d.b(record, j15, jF, C5516m.i(m11.f65506a), new Fj.n(m11, 10));
                        long jC = record.c();
                        float f11 = 2;
                        float fMax = Math.max(Float.intBitsToFloat((int) (j14 >> 32)), 0.0f) * f11;
                        float fMax2 = Math.max(Float.intBitsToFloat((int) (j14 & 4294967295L)), 0.0f) * f11;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32)) + fMax;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jC & 4294967295L)) + fMax2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        C5514k c5514k3 = m11.f65506a;
                        float fG = C5516m.g(c5514k3);
                        if (fG > 0.0f) {
                            long j16 = (((j15 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L);
                            Context context3 = context2;
                            j13 = 4294967295L;
                            if (j16 != 0 || U0.c.b(j15, 0L)) {
                                eVar2 = record;
                                b bVar = C.f65476a;
                                W wA = C.a(bVar);
                                try {
                                    wA.h();
                                    Bitmap bitmapC = J.c(fG, context3);
                                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                                    wA.f(new BitmapShader(bitmapC, tileMode, tileMode));
                                    wA.e(9);
                                    eVar2.E1().a().s(a.e(0L, jFloatToRawIntBits), wA);
                                    Unit unit = Unit.f62964a;
                                    wA.d().reset();
                                    bVar.a(wA);
                                } catch (Throwable th2) {
                                    wA.d().reset();
                                    bVar.a(wA);
                                    throw th2;
                                }
                            } else {
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j15 >> 32));
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j15 & 4294967295L));
                                record.E1().f25374a.a(fIntBitsToFloat2, fIntBitsToFloat3);
                                try {
                                    try {
                                        b bVar2 = C.f65476a;
                                        W wA2 = C.a(bVar2);
                                        try {
                                            wA2.h();
                                            Bitmap bitmapC2 = J.c(fG, context3);
                                            eVar2 = record;
                                            try {
                                                Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
                                                wA2.f(new BitmapShader(bitmapC2, tileMode2, tileMode2));
                                                wA2.e(9);
                                                eVar2.E1().a().s(a.e(0L, jFloatToRawIntBits), wA2);
                                                Unit unit2 = Unit.f62964a;
                                                wA2.d().reset();
                                                bVar2.a(wA2);
                                                eVar2.E1().f25374a.a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                wA2.d().reset();
                                                bVar2.a(wA2);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        record.E1().f25374a.a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    record.E1().f25374a.a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                    throw th;
                                }
                            }
                        } else {
                            eVar2 = record;
                            j13 = 4294967295L;
                        }
                        long j17 = (((j15 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L);
                        AbstractC2555v abstractC2555v3 = abstractC2555v;
                        if (j17 != 0 || U0.c.b(j15, 0L)) {
                            eVar3 = eVar2;
                            abstractC2555v2 = abstractC2555v3;
                            Iterator<z> it = C5516m.h(c5514k3).iterator();
                            while (it.hasNext()) {
                                C5507d.c(eVar3, it.next(), m11.f65506a, j14, jFloatToRawIntBits, abstractC2555v2);
                            }
                        } else {
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j15 >> 32));
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j15 & j13));
                            eVar2.E1().f25374a.a(fIntBitsToFloat4, fIntBitsToFloat5);
                            try {
                                Iterator<z> it2 = C5516m.h(c5514k3).iterator();
                                while (it2.hasNext()) {
                                    long j18 = j14;
                                    eVar4 = eVar2;
                                    AbstractC2555v abstractC2555v4 = abstractC2555v3;
                                    try {
                                        C5507d.c(eVar4, it2.next(), m11.f65506a, j18, jFloatToRawIntBits, abstractC2555v4);
                                        eVar2 = eVar4;
                                        abstractC2555v3 = abstractC2555v4;
                                        j14 = j18;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        eVar4.E1().f25374a.a(-fIntBitsToFloat4, -fIntBitsToFloat5);
                                        throw th;
                                    }
                                }
                                abstractC2555v2 = abstractC2555v3;
                                eVar3 = eVar2;
                                eVar3.E1().f25374a.a(-fIntBitsToFloat4, -fIntBitsToFloat5);
                            } catch (Throwable th8) {
                                th = th8;
                                eVar4 = eVar2;
                            }
                        }
                        if (abstractC2555v2 != null) {
                            X0.e.J1(eVar3, abstractC2555v2, 0L, eVar3.c(), 0.0f, null, null, 6, 58);
                        }
                        return Unit.f62964a;
                    }
                });
                g.a(cVar5, layer);
                return Unit.f62964a;
            }
        });
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
        J0 j10 = this.f65510e;
        if (j10 != null) {
            j10.a(null);
        }
        ((I) C5567i.a(this.f65506a, C5675o0.f67965g)).a(this.f65512g);
        U u9 = this.f65508c;
        if (u9 != null) {
            u9.f65541h = true;
            u9.f65536c.destroy();
            u9.f65537d.destroy();
            u9.f65538e.destroy();
            u9.f65534a.destroy();
        }
    }
}
