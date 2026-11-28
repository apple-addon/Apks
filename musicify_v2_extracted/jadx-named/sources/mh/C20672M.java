package mh;

import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.os.Trace;
import android.renderscript.RenderScript;
import android.view.Surface;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p084Di.C0895r;
import p093E5.C1000b;
import p128Fj.C1465n;
import p234L0.C3408a;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4298l;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p419U0.C6543c;
import p419U0.C6546f;
import p436Uj.C6890q;
import p438V0.AbstractC7014v;
import p438V0.InterfaceC6963I;
import p438V0.InterfaceC6976W;
import p456Vi.C7250c;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p496Xj.C7858c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.C7883h;
import p625ei.C18311f;
import p649g1.C18623c;
import p786o1.C21004i;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p892u5.C23421a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: mh.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20672M implements InterfaceC20682a {

    /* JADX INFO: renamed from: h */
    public static final a f67160h = new a();

    /* JADX INFO: renamed from: i */
    public static boolean f67161i = true;

    /* JADX INFO: renamed from: a */
    public final C20692k f67162a;

    /* JADX INFO: renamed from: b */
    public final RenderScript f67163b;

    /* JADX INFO: renamed from: c */
    public C20679U f67164c;

    /* JADX INFO: renamed from: d */
    public final C7564a f67165d = new C7564a();

    /* JADX INFO: renamed from: e */
    public C4059J0 f67166e;

    /* JADX INFO: renamed from: f */
    public boolean f67167f;

    /* JADX INFO: renamed from: g */
    public final C7880e f67168g;

    /* JADX INFO: renamed from: mh.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C20672M(C20692k c20692k) {
        this.f67162a = c20692k;
        this.f67163b = RenderScript.create((Context) C21004i.m27763a(c20692k, AndroidCompositionLocals_androidKt.f30409b));
        this.f67168g = ((InterfaceC6963I) C21004i.m27763a(c20692k, C21471o0.f69650g)).mo8266c();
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
    /* JADX INFO: renamed from: c */
    public static final Object m27230c(C20672M c20672m, C7880e c7880e, float f10, AbstractC18775c abstractC18775c) throws Throwable {
        C20675P c20675p;
        Throwable th2;
        ?? r10;
        Throwable th3;
        C20679U c20679u;
        String str;
        Throwable th4;
        Throwable th5;
        String str2;
        int i10;
        C7880e c7880e2;
        int i11;
        String str3;
        String str4;
        ?? r11;
        String str5;
        C20692k c20692k;
        Throwable th6;
        String str6;
        C7858c c7858c;
        C20676Q c20676q;
        ?? r12;
        C20679U c20679u2;
        ?? r13;
        ?? r14;
        int i12 = 1;
        c20672m.getClass();
        if (abstractC18775c instanceof C20675P) {
            c20675p = (C20675P) abstractC18775c;
            int i13 = c20675p.f67186k;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c20675p.f67186k = i13 - Integer.MIN_VALUE;
            } else {
                c20675p = new C20675P(c20672m, abstractC18775c);
            }
        } else {
            c20675p = new C20675P(c20672m, abstractC18775c);
        }
        Object obj = c20675p.f67184h;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i14 = c20675p.f67186k;
        ?? r15 = 0;
        boolean z10 = false;
        try {
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i15 = c20675p.f67183g;
                    str6 = (String) c20675p.f67180d;
                    c20679u2 = (C20679U) c20675p.f67179c;
                    String str7 = (String) c20675p.f67178b;
                    C20672M c20672m2 = c20675p.f67177a;
                    try {
                        C8541r.m11034b(obj);
                        r12 = c20672m2;
                        obj2 = str7;
                        c20672m = i15;
                        Unit unit = Unit.f64582a;
                        C23421a.m29715c(0, str6);
                        C23421a.m29714b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                        try {
                            Bitmap bitmap = c20679u2.f67195f;
                            C7880e c7880e3 = r12.f67168g;
                            C20692k c20692k2 = r12.f67162a;
                            c7880e3.m10326g(C21008k.m27770g(c20692k2).f68150b0, (EnumC4300n) C21004i.m27763a(c20692k2, C21471o0.f69657n), (((long) bitmap.getWidth()) << 32) | (((long) bitmap.getHeight()) & 4294967295L), new C0895r(bitmap, 3));
                            Trace.endSection();
                            r13 = c20672m;
                            r14 = obj2;
                            C23421a.m29715c(r13, r14);
                            return Unit.f64582a;
                        } catch (Throwable th7) {
                            Trace.endSection();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        th6 = th8;
                        C23421a.m29715c(0, str6);
                        throw th6;
                    }
                }
                i10 = c20675p.f67183g;
                f10 = c20675p.f67182f;
                str2 = c20675p.f67181e;
                C20679U c20679u3 = (C20679U) c20675p.f67180d;
                String str8 = (String) c20675p.f67179c;
                c7880e2 = (C7880e) c20675p.f67178b;
                C20672M c20672m3 = c20675p.f67177a;
                try {
                    C8541r.m11034b(obj);
                    c20679u = c20679u3;
                    str = str2;
                    i11 = i10;
                    r11 = c20672m3;
                    str5 = str8;
                    try {
                        Unit unit2 = Unit.f64582a;
                        try {
                            C23421a.m29715c(0, str);
                            c20692k = r11.f67162a;
                            if (!c20692k.f14548H) {
                                r14 = str5;
                                r13 = i11;
                            } else {
                                if (f10 > 0.0f) {
                                    C23421a.m29713a(0, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                                    try {
                                        c7858c = C4087Y.f13770a;
                                        c20676q = new C20676Q(c20679u, f10, null);
                                        c20675p.f67177a = r11;
                                        c20675p.f67178b = str5;
                                        c20675p.f67179c = c20679u;
                                        c20675p.f67180d = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                        c20675p.f67181e = null;
                                        c20675p.f67183g = i11 == true ? 1 : 0;
                                        c20675p.f67186k = 2;
                                        if (C4101g.m6224f(c7858c, c20676q, c20675p) != obj2) {
                                            r12 = r11;
                                            c20672m = i11 == true ? 1 : 0;
                                            c20679u2 = c20679u;
                                            str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                            obj2 = str5;
                                            Unit unit3 = Unit.f64582a;
                                            C23421a.m29715c(0, str6);
                                            C23421a.m29714b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                                            Bitmap bitmap2 = c20679u2.f67195f;
                                            C7880e c7880e4 = r12.f67168g;
                                            C20692k c20692k3 = r12.f67162a;
                                            c7880e4.m10326g(C21008k.m27770g(c20692k3).f68150b0, (EnumC4300n) C21004i.m27763a(c20692k3, C21471o0.f69657n), (((long) bitmap2.getWidth()) << 32) | (((long) bitmap2.getHeight()) & 4294967295L), new C0895r(bitmap2, 3));
                                            Trace.endSection();
                                            r13 = c20672m;
                                            r14 = obj2;
                                        }
                                        return obj2;
                                    } catch (Throwable th9) {
                                        th6 = th9;
                                        boolean z11 = i11 == true ? 1 : 0;
                                        str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                        C23421a.m29715c(0, str6);
                                        throw th6;
                                    }
                                }
                                r11.f67168g.m10326g(C21008k.m27770g(c20692k).f68150b0, (EnumC4300n) C21004i.m27763a(r11.f67162a, C21471o0.f69657n), c7880e2.f26916u, new C7250c(c7880e2, i12));
                                r14 = str5;
                                r13 = i11;
                            }
                            C23421a.m29715c(r13, r14);
                            return Unit.f64582a;
                        } catch (Throwable th10) {
                            th3 = th10;
                            z10 = i11 == true ? 1 : 0;
                            str4 = str5;
                            th2 = th3;
                            r15 = z10;
                            r10 = str4;
                            C23421a.m29715c(r15, r10);
                            throw th2;
                        }
                    } catch (Throwable th11) {
                        th5 = th11;
                        i10 = i11 == true ? 1 : 0;
                        str2 = str;
                        str3 = str5;
                        try {
                            C23421a.m29715c(0, str2);
                            throw th5;
                        } catch (Throwable th12) {
                            th2 = th12;
                            r15 = i10;
                            r10 = str3;
                            C23421a.m29715c(r15, r10);
                            throw th2;
                        }
                    }
                } catch (Throwable th13) {
                    th5 = th13;
                    str3 = str8;
                    C23421a.m29715c(0, str2);
                    throw th5;
                }
            }
            C8541r.m11034b(obj);
            String str9 = "Haze-RenderScriptBlurEffect-updateSurface";
            C23421a.m29713a(0, "Haze-RenderScriptBlurEffect-updateSurface");
            try {
                long j10 = c7880e.f26916u;
                try {
                    c20679u = c20672m.f67164c;
                    if (c20679u == null || !C4298l.m6491b(c20679u.f67191b, j10)) {
                        if (c20679u != null) {
                            c20679u.f67197h = true;
                            c20679u.f67192c.destroy();
                            c20679u.f67193d.destroy();
                            c20679u.f67194e.destroy();
                            c20679u.f67190a.destroy();
                        }
                        RenderScript renderScript = c20672m.f67163b;
                        C19981l.m26524f(renderScript, "renderScript");
                        c20679u = new C20679U(renderScript, j10);
                        c20672m.f67164c = c20679u;
                    }
                    str = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                    C23421a.m29713a(0, "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface");
                    try {
                        Surface surface = c20679u.f67193d.getSurface();
                        C19981l.m26524f(surface, "getSurface(...)");
                        try {
                            try {
                                C20677S.m27231a(surface, c7880e, C21008k.m27770g(c20672m.f67162a).f68150b0, c20672m.f67165d);
                                c20675p.f67177a = c20672m;
                                c20675p.f67178b = c7880e;
                                c20675p.f67179c = "Haze-RenderScriptBlurEffect-updateSurface";
                                c20675p.f67180d = c20679u;
                                c20675p.f67181e = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                c20675p.f67182f = f10;
                                c20675p.f67183g = 0;
                                c20675p.f67186k = 1;
                                try {
                                    Object objMo6939F = c20679u.f67196g.mo6939F(c20675p);
                                    if (objMo6939F != obj2) {
                                        objMo6939F = Unit.f64582a;
                                    }
                                    if (objMo6939F != obj2) {
                                        c7880e2 = c7880e;
                                        i11 = 0;
                                        str5 = str9;
                                        r11 = c20672m;
                                        Unit unit4 = Unit.f64582a;
                                        C23421a.m29715c(0, str);
                                        c20692k = r11.f67162a;
                                        if (!c20692k.f14548H) {
                                            r14 = str5;
                                            r13 = i11;
                                        } else if (f10 > 0.0f) {
                                            C23421a.m29713a(0, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                                            c7858c = C4087Y.f13770a;
                                            c20676q = new C20676Q(c20679u, f10, null);
                                            c20675p.f67177a = r11;
                                            c20675p.f67178b = str5;
                                            c20675p.f67179c = c20679u;
                                            c20675p.f67180d = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                            c20675p.f67181e = null;
                                            c20675p.f67183g = i11 == true ? 1 : 0;
                                            c20675p.f67186k = 2;
                                            if (C4101g.m6224f(c7858c, c20676q, c20675p) != obj2) {
                                                r12 = r11;
                                                c20672m = i11 == true ? 1 : 0;
                                                c20679u2 = c20679u;
                                                str6 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                                obj2 = str5;
                                                Unit unit5 = Unit.f64582a;
                                                C23421a.m29715c(0, str6);
                                                C23421a.m29714b("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                                                Bitmap bitmap3 = c20679u2.f67195f;
                                                C7880e c7880e5 = r12.f67168g;
                                                C20692k c20692k4 = r12.f67162a;
                                                c7880e5.m10326g(C21008k.m27770g(c20692k4).f68150b0, (EnumC4300n) C21004i.m27763a(c20692k4, C21471o0.f69657n), (((long) bitmap3.getWidth()) << 32) | (((long) bitmap3.getHeight()) & 4294967295L), new C0895r(bitmap3, 3));
                                                Trace.endSection();
                                                r13 = c20672m;
                                                r14 = obj2;
                                            }
                                        } else {
                                            r11.f67168g.m10326g(C21008k.m27770g(c20692k).f68150b0, (EnumC4300n) C21004i.m27763a(r11.f67162a, C21471o0.f69657n), c7880e2.f26916u, new C7250c(c7880e2, i12));
                                            r14 = str5;
                                            r13 = i11;
                                        }
                                        C23421a.m29715c(r13, r14);
                                        return Unit.f64582a;
                                    }
                                    return obj2;
                                } catch (Throwable th14) {
                                    th4 = th14;
                                    th5 = th4;
                                    str2 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                    i10 = 0;
                                    str3 = str9;
                                    C23421a.m29715c(0, str2);
                                    throw th5;
                                }
                            } catch (Throwable th15) {
                                th5 = th15;
                                str2 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                i10 = 0;
                                str3 = str9;
                                C23421a.m29715c(0, str2);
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
                    C23421a.m29715c(r15, r10);
                    throw th2;
                }
            } catch (Throwable th19) {
                th2 = th19;
                r10 = str9;
                C23421a.m29715c(r15, r10);
                throw th2;
            }
        } catch (Throwable th20) {
            th2 = th20;
            r15 = c20672m;
            r10 = obj2;
            C23421a.m29715c(r15, r10);
            throw th2;
        }
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: a */
    public final void mo27223a(InterfaceC7566c interfaceC7566c) throws Throwable {
        InterfaceC7566c interfaceC7566c2;
        C4059J0 c4059j0;
        C25519E1 c25519e1 = AndroidCompositionLocals_androidKt.f30409b;
        C20692k c20692k = this.f67162a;
        final Context context = (Context) C21004i.m27763a(c20692k, c25519e1);
        final long j10 = c20692k.f67231b0;
        final C19961C c19961c = new C19961C();
        c19961c.f64584a = C20694m.m27255a(c20692k);
        C19961C c19961c2 = new C19961C();
        float f10 = c19961c.f64584a;
        interfaceC7566c.getDensity();
        float fMo6312A1 = interfaceC7566c.mo6312A1(C20694m.m27260f(c20692k)) * f10;
        c19961c2.f64584a = fMo6312A1;
        if (fMo6312A1 > 25.0f) {
            c19961c.f64584a = (25.0f / fMo6312A1) * c19961c.f64584a;
            c19961c2.f64584a = 25.0f;
        }
        C7880e c7880e = this.f67168g;
        if (C4298l.m6491b(c7880e.f26916u, 0L) || (c4059j0 = this.f67166e) == null || !c4059j0.isActive()) {
            this.f67167f = false;
            interfaceC7566c2 = interfaceC7566c;
            C7880e c7880eM27233a = C20685d.m27233a(interfaceC7566c2, c20692k, c19961c.f64584a, c20692k.f67230a0, j10);
            if (c7880eM27233a != null) {
                c7880eM27233a.m10328i(C20694m.m27263i(c20692k));
                if (C4298l.m6491b(c7880e.f26916u, 0L)) {
                    C4101g.m6222d(C18311f.f58862a, new C20673N(this, c7880eM27233a, c19961c2, null));
                } else {
                    InterfaceC4052G interfaceC4052GM6437f2 = c20692k.m6437f2();
                    C7858c c7858c = C4087Y.f13770a;
                    this.f67166e = C4101g.m6221c(interfaceC4052GM6437f2, C6890q.f23247a.mo6852z0(), null, new C20674O(this, c7880eM27233a, c19961c2, null), 2);
                }
            }
        } else {
            this.f67167f = true;
            interfaceC7566c2 = interfaceC7566c;
        }
        final InterfaceC7566c interfaceC7566c3 = interfaceC7566c2;
        C18623c.m24758m(c20692k, new InterfaceC21233l() { // from class: mh.K
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC7014v abstractC7014vM27236a;
                C7880e layer = (C7880e) obj;
                C19981l.m26525g(layer, "layer");
                final C20672M c20672m = this.f67150a;
                layer.m10327h(c20672m.f67162a.f67237h0);
                C20692k c20692k2 = c20672m.f67162a;
                layer.m10328i(C20694m.m27263i(c20692k2));
                InterfaceC20698q.a aVar = c20692k2.f67238i0;
                if (aVar == null || (abstractC7014vM27236a = C20687f.m27236a(aVar)) == null) {
                    abstractC7014vM27236a = null;
                }
                final AbstractC7014v abstractC7014v = abstractC7014vM27236a;
                if (abstractC7014v != null) {
                    C7883h c7883h = layer.f26896a;
                    if (c7883h.f26946y != 1) {
                        c7883h.f26946y = 1;
                        c7883h.m10339f();
                    }
                }
                InterfaceC7566c interfaceC7566c4 = interfaceC7566c3;
                long jM6494b = C4299m.m6494b(interfaceC7566c4.mo10050c());
                final C19961C c19961c3 = c19961c;
                final Context context2 = context;
                final long j11 = j10;
                interfaceC7566c4.mo10051h1(jM6494b, layer, new InterfaceC21233l() { // from class: mh.L
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) throws Throwable {
                        InterfaceC7568e interfaceC7568e;
                        long j12;
                        InterfaceC7568e interfaceC7568e2;
                        AbstractC7014v abstractC7014v2;
                        InterfaceC7568e interfaceC7568e3;
                        InterfaceC7568e record = (InterfaceC7568e) obj2;
                        C19981l.m26525g(record, "$this$record");
                        long j13 = j11;
                        long j14 = j13 ^ (-9223372034707292160L);
                        long jM8837f = C6546f.m8837f(record.mo10050c(), c19961c3.f64584a);
                        C20672M c20672m2 = c20672m;
                        C20685d.m27234b(record, j14, jM8837f, C20694m.m27263i(c20672m2.f67162a), new C1465n(c20672m2, 10));
                        long jMo10050c = record.mo10050c();
                        float f11 = 2;
                        float fMax = Math.max(Float.intBitsToFloat((int) (j13 >> 32)), 0.0f) * f11;
                        float fMax2 = Math.max(Float.intBitsToFloat((int) (j13 & 4294967295L)), 0.0f) * f11;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo10050c >> 32)) + fMax;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo10050c & 4294967295L)) + fMax2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        C20692k c20692k3 = c20672m2.f67162a;
                        float fM27261g = C20694m.m27261g(c20692k3);
                        if (fM27261g > 0.0f) {
                            long j15 = (((j14 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L);
                            Context context3 = context2;
                            j12 = 4294967295L;
                            if (j15 != 0 || C6543c.m8812b(j14, 0L)) {
                                interfaceC7568e = record;
                                C1000b c1000b = C20662C.f67132a;
                                InterfaceC6976W interfaceC6976WM27222a = C20662C.m27222a(c1000b);
                                try {
                                    interfaceC6976WM27222a.mo9380h();
                                    Bitmap bitmapM27229c = C20669J.m27229c(fM27261g, context3);
                                    Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                                    interfaceC6976WM27222a.mo9378f(new BitmapShader(bitmapM27229c, tileMode, tileMode));
                                    interfaceC6976WM27222a.mo9377e(9);
                                    interfaceC7568e.mo10004E1().m10019a().m9467s(C3408a.m5300e(0L, jFloatToRawIntBits), interfaceC6976WM27222a);
                                    Unit unit = Unit.f64582a;
                                    interfaceC6976WM27222a.mo9376d().reset();
                                    c1000b.m1720a(interfaceC6976WM27222a);
                                } catch (Throwable th2) {
                                    interfaceC6976WM27222a.mo9376d().reset();
                                    c1000b.m1720a(interfaceC6976WM27222a);
                                    throw th2;
                                }
                            } else {
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j14 >> 32));
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j14 & 4294967295L));
                                record.mo10004E1().f25717a.mo10027a(fIntBitsToFloat2, fIntBitsToFloat3);
                                try {
                                    try {
                                        C1000b c1000b2 = C20662C.f67132a;
                                        InterfaceC6976W interfaceC6976WM27222a2 = C20662C.m27222a(c1000b2);
                                        try {
                                            interfaceC6976WM27222a2.mo9380h();
                                            Bitmap bitmapM27229c2 = C20669J.m27229c(fM27261g, context3);
                                            interfaceC7568e = record;
                                            try {
                                                Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
                                                interfaceC6976WM27222a2.mo9378f(new BitmapShader(bitmapM27229c2, tileMode2, tileMode2));
                                                interfaceC6976WM27222a2.mo9377e(9);
                                                interfaceC7568e.mo10004E1().m10019a().m9467s(C3408a.m5300e(0L, jFloatToRawIntBits), interfaceC6976WM27222a2);
                                                Unit unit2 = Unit.f64582a;
                                                interfaceC6976WM27222a2.mo9376d().reset();
                                                c1000b2.m1720a(interfaceC6976WM27222a2);
                                                interfaceC7568e.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                interfaceC6976WM27222a2.mo9376d().reset();
                                                c1000b2.m1720a(interfaceC6976WM27222a2);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat2, -fIntBitsToFloat3);
                                    throw th;
                                }
                            }
                        } else {
                            interfaceC7568e = record;
                            j12 = 4294967295L;
                        }
                        long j16 = (((j14 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L);
                        AbstractC7014v abstractC7014v3 = abstractC7014v;
                        if (j16 != 0 || C6543c.m8812b(j14, 0L)) {
                            interfaceC7568e2 = interfaceC7568e;
                            abstractC7014v2 = abstractC7014v3;
                            Iterator<C20707z> it = C20694m.m27262h(c20692k3).iterator();
                            while (it.hasNext()) {
                                C20685d.m27235c(interfaceC7568e2, it.next(), c20672m2.f67162a, j13, jFloatToRawIntBits, abstractC7014v2);
                            }
                        } else {
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j14 >> 32));
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j14 & j12));
                            interfaceC7568e.mo10004E1().f25717a.mo10027a(fIntBitsToFloat4, fIntBitsToFloat5);
                            try {
                                Iterator<C20707z> it2 = C20694m.m27262h(c20692k3).iterator();
                                while (it2.hasNext()) {
                                    long j17 = j13;
                                    interfaceC7568e3 = interfaceC7568e;
                                    AbstractC7014v abstractC7014v4 = abstractC7014v3;
                                    try {
                                        C20685d.m27235c(interfaceC7568e3, it2.next(), c20672m2.f67162a, j17, jFloatToRawIntBits, abstractC7014v4);
                                        interfaceC7568e = interfaceC7568e3;
                                        abstractC7014v3 = abstractC7014v4;
                                        j13 = j17;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        interfaceC7568e3.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat4, -fIntBitsToFloat5);
                                        throw th;
                                    }
                                }
                                abstractC7014v2 = abstractC7014v3;
                                interfaceC7568e2 = interfaceC7568e;
                                interfaceC7568e2.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat4, -fIntBitsToFloat5);
                            } catch (Throwable th8) {
                                th = th8;
                                interfaceC7568e3 = interfaceC7568e;
                            }
                        }
                        if (abstractC7014v2 != null) {
                            InterfaceC7568e.m10037J1(interfaceC7568e2, abstractC7014v2, 0L, interfaceC7568e2.mo10050c(), 0.0f, null, null, 6, 58);
                        }
                        return Unit.f64582a;
                    }
                });
                C7882g.m10332a(interfaceC7566c4, layer);
                return Unit.f64582a;
            }
        });
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: b */
    public final void mo27224b() {
        C4059J0 c4059j0 = this.f67166e;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        ((InterfaceC6963I) C21004i.m27763a(this.f67162a, C21471o0.f69650g)).mo8264a(this.f67168g);
        C20679U c20679u = this.f67164c;
        if (c20679u != null) {
            c20679u.f67197h = true;
            c20679u.f67192c.destroy();
            c20679u.f67193d.destroy();
            c20679u.f67194e.destroy();
            c20679u.f67190a.destroy();
        }
    }
}
