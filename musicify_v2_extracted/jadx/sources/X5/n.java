package X5;

import D1.v;
import Gj.p;
import Nj.C;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import Uj.q;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.AbstractC2922u;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import jk.u;
import kotlin.Pair;
import p020ai.r;
import p020ai.t;
import p178i6.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.c f25835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f25836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p276n6.j f25837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f25838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2505d f25839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p178i6.n f25840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f25841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f25842i;

    public n(Context context, p178i6.c cVar, t tVar, t tVar2, t tVar3, b bVar, p276n6.j jVar, v vVar) {
        this.f25834a = context;
        this.f25835b = cVar;
        this.f25836c = tVar;
        this.f25837d = jVar;
        this.f25838e = vVar;
        L0 l0C = p.c();
        Xj.c cVar2 = Y.f13596a;
        this.f25839f = H.a(ei.e.a.C0675a.c(l0C, q.f22955a.z0()).plus(new m(this)));
        p276n6.l lVar = new p276n6.l(this);
        p178i6.n nVar = new p178i6.n(this, lVar);
        this.f25840g = nVar;
        b.a aVar = new b.a(bVar);
        aVar.b(new p117f6.c(), u.class);
        aVar.b(new p117f6.g(), String.class);
        aVar.b(new p117f6.b(), Uri.class);
        aVar.b(new p117f6.f(), Uri.class);
        aVar.b(new p117f6.e(), Integer.class);
        aVar.b(new p117f6.a(), byte[].class);
        p096e6.c cVar3 = new p096e6.c();
        ArrayList arrayList = aVar.f25796c;
        arrayList.add(new Pair(cVar3, Uri.class));
        arrayList.add(new Pair(new p096e6.a(jVar.f65749a), File.class));
        aVar.a(new c6.j.a(tVar3, tVar2, jVar.f65751c), Uri.class);
        aVar.a(new c6.i.a(), File.class);
        aVar.a(new p052c6.a.C0446a(), Uri.class);
        aVar.a(new c6.d.a(), Uri.class);
        aVar.a(new c6.l.a(), Uri.class);
        aVar.a(new c6.e.a(), Drawable.class);
        aVar.a(new c6.b.a(), Bitmap.class);
        aVar.a(new c6.c.a(), ByteBuffer.class);
        aVar.f25798e.add(new Z5.b.C0315b(jVar.f65752d, jVar.f65753e));
        b bVarC = aVar.c();
        this.f25841h = bVarC;
        this.f25842i = p042bi.v.v0(new p074d6.a(this, lVar, nVar, vVar), bVarC.f25789a);
        new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00de A[Catch: all -> 0x00db, PHI: r1 r2 r3 r4
      0x00de: PHI (r1v14 X5.n) = (r1v3 X5.n), (r1v15 X5.n), (r1v16 X5.n) binds: [B:28:0x0078, B:38:0x00c6, B:40:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r2v17 X5.c) = (r2v5 X5.c), (r2v29 X5.c), (r2v30 X5.c) binds: [B:28:0x0078, B:38:0x00c6, B:40:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r3v11 i6.g) = (r3v19 i6.g), (r3v20 i6.g), (r3v21 i6.g) binds: [B:28:0x0078, B:38:0x00c6, B:40:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r4v10 i6.m) = (r4v12 i6.m), (r4v13 i6.m), (r4v14 i6.m) binds: [B:28:0x0078, B:38:0x00c6, B:40:0x00d8] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x00db, blocks: (B:44:0x00de, B:46:0x00e4, B:47:0x00e7, B:49:0x00f8, B:50:0x00fb, B:35:0x00bd, B:37:0x00c3, B:39:0x00c8, B:75:0x016c, B:76:0x0173), top: B:100:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4 A[Catch: all -> 0x00db, TryCatch #6 {all -> 0x00db, blocks: (B:44:0x00de, B:46:0x00e4, B:47:0x00e7, B:49:0x00f8, B:50:0x00fb, B:35:0x00bd, B:37:0x00c3, B:39:0x00c8, B:75:0x016c, B:76:0x0173), top: B:100:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[Catch: all -> 0x00db, TryCatch #6 {all -> 0x00db, blocks: (B:44:0x00de, B:46:0x00e4, B:47:0x00e7, B:49:0x00f8, B:50:0x00fb, B:35:0x00bd, B:37:0x00c3, B:39:0x00c8, B:75:0x016c, B:76:0x0173), top: B:100:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:60:0x0142, B:62:0x0148, B:66:0x0155, B:68:0x0159), top: B:91:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0155 A[Catch: all -> 0x0151, TryCatch #0 {all -> 0x0151, blocks: (B:60:0x0142, B:62:0x0148, B:66:0x0155, B:68:0x0159), top: B:91:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0159 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:60:0x0142, B:62:0x0148, B:66:0x0155, B:68:0x0159), top: B:91:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0178 A[Catch: all -> 0x0199, TryCatch #5 {all -> 0x0199, blocks: (B:77:0x0174, B:79:0x0178, B:81:0x017c, B:82:0x0192, B:83:0x0198, B:86:0x019b), top: B:99:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x017c A[Catch: all -> 0x0199, TryCatch #5 {all -> 0x0199, blocks: (B:77:0x0174, B:79:0x0178, B:81:0x017c, B:82:0x0192, B:83:0x0198, B:86:0x019b), top: B:99:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x019b A[Catch: all -> 0x0199, TRY_LEAVE, TryCatch #5 {all -> 0x0199, blocks: (B:77:0x0174, B:79:0x0178, B:81:0x017c, B:82:0x0192, B:83:0x0198, B:86:0x019b), top: B:99:0x0174 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x017c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8, types: [X5.n] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [i6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [i6.m] */
    public static final Object c(n nVar, p178i6.g gVar, int i10, p150gi.c cVar) {
        k kVar;
        c cVar2;
        ?? r10;
        c cVar3;
        n nVar2;
        ?? r11;
        ?? r12;
        Bitmap bitmap;
        c cVar4;
        p178i6.g gVar2;
        p178i6.m mVar;
        n nVar3;
        n nVar4;
        v vVar;
        n nVar5;
        p178i6.m mVar2;
        p178i6.g gVar3;
        c cVar5;
        p178i6.m mVar3;
        p178i6.g gVar4;
        c cVar6;
        p178i6.h hVar;
        c cVar7;
        Object objF;
        p178i6.m mVar4;
        p178i6.g gVar5;
        Drawable drawableB;
        p219k6.a aVar;
        Object objA;
        n nVar6 = nVar;
        p178i6.g gVar6 = gVar;
        nVar6.getClass();
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f25826h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f25826h = i11 - Integer.MIN_VALUE;
            } else {
                kVar = new k(nVar6, cVar);
            }
        } else {
            kVar = new k(nVar6, cVar);
        }
        k kVar2 = kVar;
        Object obj = kVar2.f25824f;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = kVar2.f25826h;
        if (i12 != 0) {
            try {
                if (i12 == 1) {
                    c cVar8 = kVar2.f25822d;
                    p178i6.g gVar7 = kVar2.f25821c;
                    p178i6.m mVar5 = kVar2.f25820b;
                    n nVar7 = kVar2.f25819a;
                    r.b(obj);
                    cVar3 = cVar8;
                    nVar2 = nVar7;
                    gVar5 = gVar7;
                    mVar4 = mVar5;
                    if (nVar2.d() != null) {
                        gVar5.getClass();
                    }
                    gVar5.f59589E.getClass();
                    drawableB = p276n6.f.b(gVar5, gVar5.f59585A, gVar5.f59613z);
                    aVar = gVar5.f59592c;
                    if (aVar != null) {
                        aVar.b(drawableB);
                    }
                    cVar3.getClass();
                    p198j6.h hVar2 = gVar5.w;
                    kVar2.f25819a = nVar2;
                    kVar2.f25820b = mVar4;
                    kVar2.f25821c = gVar5;
                    kVar2.f25822d = cVar3;
                    kVar2.f25823e = null;
                    kVar2.f25826h = 2;
                    objA = hVar2.a(kVar2);
                    if (objA != aVar2) {
                        nVar3 = nVar2;
                        cVar4 = cVar3;
                        gVar2 = gVar5;
                        obj = objA;
                        bitmap = null;
                        mVar = mVar4;
                        cVar4.getClass();
                        C c10 = gVar2.f59606r;
                        l lVar = new l(gVar2, nVar3, (p198j6.g) obj, cVar4, bitmap, null);
                        cVar7 = cVar4;
                        kVar2.f25819a = nVar3;
                        kVar2.f25820b = mVar;
                        kVar2.f25821c = gVar2;
                        kVar2.f25822d = cVar7;
                        kVar2.f25823e = null;
                        kVar2.f25826h = 3;
                        objF = C1699g.f(c10, lVar, kVar2);
                        if (objF != aVar2) {
                            cVar6 = cVar7;
                            gVar4 = gVar2;
                            obj = objF;
                            mVar3 = mVar;
                            nVar4 = nVar3;
                        }
                    }
                    return aVar2;
                }
                if (i12 == 2) {
                    Bitmap bitmap2 = kVar2.f25823e;
                    c cVar9 = kVar2.f25822d;
                    p178i6.g gVar8 = kVar2.f25821c;
                    p178i6.m mVar6 = kVar2.f25820b;
                    n nVar8 = kVar2.f25819a;
                    try {
                        r.b(obj);
                        bitmap = bitmap2;
                        cVar4 = cVar9;
                        gVar2 = gVar8;
                        mVar = mVar6;
                        nVar3 = nVar8;
                        try {
                            cVar4.getClass();
                            C c11 = gVar2.f59606r;
                            l lVar2 = new l(gVar2, nVar3, (p198j6.g) obj, cVar4, bitmap, null);
                            cVar7 = cVar4;
                            try {
                                kVar2.f25819a = nVar3;
                                kVar2.f25820b = mVar;
                                kVar2.f25821c = gVar2;
                                kVar2.f25822d = cVar7;
                                kVar2.f25823e = null;
                                kVar2.f25826h = 3;
                                objF = C1699g.f(c11, lVar2, kVar2);
                                if (objF != aVar2) {
                                    cVar6 = cVar7;
                                    gVar4 = gVar2;
                                    obj = objF;
                                    mVar3 = mVar;
                                    nVar4 = nVar3;
                                }
                                return aVar2;
                            } catch (Throwable th2) {
                                th = th2;
                                gVar3 = gVar2;
                                cVar5 = cVar7;
                                mVar2 = mVar;
                                nVar5 = nVar3;
                                r10 = nVar5;
                                cVar2 = cVar5;
                                r11 = gVar3;
                                r12 = mVar2;
                                if (!(th instanceof CancellationException)) {
                                    r10.f25840g.getClass();
                                    p178i6.e eVarA = p178i6.n.a(r11, th);
                                    r10.e(eVarA, r11.f59592c, cVar2);
                                    r12.u();
                                    return eVarA;
                                }
                                vVar = r10.f25838e;
                                if (vVar != null) {
                                    vVar.h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f59591b, null);
                                }
                                cVar2.getClass();
                                r11.getClass();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cVar7 = cVar4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cVar2 = cVar9;
                        r11 = gVar8;
                        r12 = mVar6;
                        r10 = nVar8;
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c cVar10 = kVar2.f25822d;
                    p178i6.g gVar9 = kVar2.f25821c;
                    p178i6.m mVar7 = kVar2.f25820b;
                    n nVar9 = kVar2.f25819a;
                    r.b(obj);
                    nVar4 = nVar9;
                    cVar6 = cVar10;
                    gVar4 = gVar9;
                    mVar3 = mVar7;
                }
                try {
                    hVar = (p178i6.h) obj;
                    if (hVar instanceof o) {
                        nVar4.f((o) hVar, gVar4.f59592c, cVar6);
                    } else if (hVar instanceof p178i6.e) {
                        nVar4.e((p178i6.e) hVar, gVar4.f59592c, cVar6);
                    }
                    mVar3.u();
                    return hVar;
                } catch (Throwable th5) {
                    th = th5;
                    cVar5 = cVar6;
                    gVar3 = gVar4;
                    mVar2 = mVar3;
                    nVar5 = nVar4;
                    r10 = nVar5;
                    cVar2 = cVar5;
                    r11 = gVar3;
                    r12 = mVar2;
                    if (!(th instanceof CancellationException)) {
                        r10.f25840g.getClass();
                        p178i6.e eVarA2 = p178i6.n.a(r11, th);
                        r10.e(eVarA2, r11.f59592c, cVar2);
                        r12.u();
                        return eVarA2;
                    }
                    vVar = r10.f25838e;
                    if (vVar != null) {
                        vVar.h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f59591b, null);
                    }
                    cVar2.getClass();
                    r11.getClass();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                cVar2 = nVar6;
                r10 = -2147483648;
                r11 = i12;
                r12 = gVar6;
            }
        } else {
            r.b(obj);
            InterfaceC1721r0 interfaceC1721r0K = C1727u0.k(kVar2.getContext());
            p178i6.n nVar10 = nVar6.f25840g;
            nVar10.getClass();
            AbstractC2922u abstractC2922u = gVar6.f59610v;
            p219k6.a aVar3 = gVar6.f59592c;
            p178i6.m rVar = aVar3 instanceof p219k6.b ? new p178i6.r(nVar10.f59655a, gVar6, (p219k6.b) aVar3, abstractC2922u, interfaceC1721r0K) : new p178i6.a(abstractC2922u, interfaceC1721r0K);
            rVar.m();
            i6.g.a aVarA = p178i6.g.a(gVar);
            aVarA.f59615b = nVar6.f25835b;
            aVarA.w = null;
            p178i6.g gVarA = aVarA.a();
            c.a aVar4 = c.f25799a;
            try {
                if (gVarA.f59591b == p178i6.i.f59635a) {
                    throw new p178i6.j("The request's data is null.");
                }
                rVar.start();
                nVar2 = nVar6;
                cVar3 = aVar4;
                gVar5 = gVarA;
                mVar4 = rVar;
                if (i10 == 0) {
                    AbstractC2922u abstractC2922u2 = gVarA.f59610v;
                    kVar2.f25819a = nVar6;
                    kVar2.f25820b = rVar;
                    kVar2.f25821c = gVarA;
                    kVar2.f25822d = aVar4;
                    kVar2.f25826h = 1;
                    nVar2 = nVar6;
                    cVar3 = aVar4;
                    gVar5 = gVarA;
                    mVar4 = rVar;
                    if (p276n6.e.a(abstractC2922u2, kVar2) != aVar2) {
                        if (nVar2.d() != null) {
                            gVar5.getClass();
                        }
                        gVar5.f59589E.getClass();
                        drawableB = p276n6.f.b(gVar5, gVar5.f59585A, gVar5.f59613z);
                        aVar = gVar5.f59592c;
                        if (aVar != null) {
                            aVar.b(drawableB);
                        }
                        cVar3.getClass();
                        p198j6.h hVar3 = gVar5.w;
                        kVar2.f25819a = nVar2;
                        kVar2.f25820b = mVar4;
                        kVar2.f25821c = gVar5;
                        kVar2.f25822d = cVar3;
                        kVar2.f25823e = null;
                        kVar2.f25826h = 2;
                        objA = hVar3.a(kVar2);
                        if (objA != aVar2) {
                            nVar3 = nVar2;
                            cVar4 = cVar3;
                            gVar2 = gVar5;
                            obj = objA;
                            bitmap = null;
                            mVar = mVar4;
                            cVar4.getClass();
                            C c12 = gVar2.f59606r;
                            l lVar3 = new l(gVar2, nVar3, (p198j6.g) obj, cVar4, bitmap, null);
                            cVar7 = cVar4;
                            kVar2.f25819a = nVar3;
                            kVar2.f25820b = mVar;
                            kVar2.f25821c = gVar2;
                            kVar2.f25822d = cVar7;
                            kVar2.f25823e = null;
                            kVar2.f25826h = 3;
                            objF = C1699g.f(c12, lVar3, kVar2);
                            if (objF != aVar2) {
                                cVar6 = cVar7;
                                gVar4 = gVar2;
                                obj = objF;
                                mVar3 = mVar;
                                nVar4 = nVar3;
                                hVar = (p178i6.h) obj;
                                if (hVar instanceof o) {
                                    nVar4.f((o) hVar, gVar4.f59592c, cVar6);
                                } else if (hVar instanceof p178i6.e) {
                                    nVar4.e((p178i6.e) hVar, gVar4.f59592c, cVar6);
                                }
                                mVar3.u();
                                return hVar;
                            }
                        }
                    }
                } else {
                    if (nVar2.d() != null) {
                        gVar5.getClass();
                    }
                    gVar5.f59589E.getClass();
                    drawableB = p276n6.f.b(gVar5, gVar5.f59585A, gVar5.f59613z);
                    aVar = gVar5.f59592c;
                    if (aVar != null) {
                        aVar.b(drawableB);
                    }
                    cVar3.getClass();
                    p198j6.h hVar4 = gVar5.w;
                    kVar2.f25819a = nVar2;
                    kVar2.f25820b = mVar4;
                    kVar2.f25821c = gVar5;
                    kVar2.f25822d = cVar3;
                    kVar2.f25823e = null;
                    kVar2.f25826h = 2;
                    objA = hVar4.a(kVar2);
                    if (objA != aVar2) {
                        nVar3 = nVar2;
                        cVar4 = cVar3;
                        gVar2 = gVar5;
                        obj = objA;
                        bitmap = null;
                        mVar = mVar4;
                        cVar4.getClass();
                        C c13 = gVar2.f59606r;
                        l lVar4 = new l(gVar2, nVar3, (p198j6.g) obj, cVar4, bitmap, null);
                        cVar7 = cVar4;
                        kVar2.f25819a = nVar3;
                        kVar2.f25820b = mVar;
                        kVar2.f25821c = gVar2;
                        kVar2.f25822d = cVar7;
                        kVar2.f25823e = null;
                        kVar2.f25826h = 3;
                        objF = C1699g.f(c13, lVar4, kVar2);
                        if (objF != aVar2) {
                            cVar6 = cVar7;
                            gVar4 = gVar2;
                            obj = objF;
                            mVar3 = mVar;
                            nVar4 = nVar3;
                            hVar = (p178i6.h) obj;
                            if (hVar instanceof o) {
                                nVar4.f((o) hVar, gVar4.f59592c, cVar6);
                            } else if (hVar instanceof p178i6.e) {
                                nVar4.e((p178i6.e) hVar, gVar4.f59592c, cVar6);
                            }
                            mVar3.u();
                            return hVar;
                        }
                    }
                }
                return aVar2;
            } catch (Throwable th7) {
                th = th7;
                r10 = nVar6;
                cVar2 = aVar4;
                r11 = gVarA;
                r12 = rVar;
            }
        }
        try {
            if (!(th instanceof CancellationException)) {
                r10.f25840g.getClass();
                p178i6.e eVarA3 = p178i6.n.a(r11, th);
                r10.e(eVarA3, r11.f59592c, cVar2);
                r12.u();
                return eVarA3;
            }
            vVar = r10.f25838e;
            if (vVar != null) {
                vVar.h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f59591b, null);
            }
            cVar2.getClass();
            r11.getClass();
            throw th;
        } catch (Throwable th8) {
            r12.u();
            throw th8;
        }
    }

    @Override // X5.g
    public final p178i6.c a() {
        return this.f25835b;
    }

    @Override // X5.g
    public final Object b(p178i6.g gVar, p150gi.c cVar) {
        return H.e(new j(this, gVar, null), cVar);
    }

    public final p138g6.b d() {
        return (p138g6.b) this.f25836c.getValue();
    }

    public final void e(p178i6.e eVar, p219k6.a aVar, c cVar) {
        p178i6.g gVar = eVar.f59581b;
        v vVar = this.f25838e;
        if (vVar != null) {
            vVar.h("RealImageLoader", 4, "🚨 Failed - " + gVar.f59591b + " - " + eVar.f59582c, null);
        }
        if (aVar instanceof p257m6.d) {
            p257m6.c cVarA = eVar.f59581b.f59597h.a((p257m6.d) aVar, eVar);
            if (cVarA instanceof p257m6.b) {
                aVar.getClass();
            } else {
                cVar.getClass();
                cVarA.a();
            }
        }
        cVar.getClass();
        gVar.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    public final void f(o oVar, p219k6.a aVar, c cVar) {
        String str;
        p178i6.g gVar = oVar.f59658b;
        v vVar = this.f25838e;
        if (vVar != null) {
            StringBuilder sb2 = new StringBuilder();
            Bitmap.Config[] configArr = p276n6.g.f65741a;
            int[] iArr = n6.g.a.f65744a;
            Z5.f fVar = oVar.f59659c;
            int i10 = iArr[fVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                str = "🧠";
            } else if (i10 == 3) {
                str = "💾";
            } else {
                if (i10 != 4) {
                    throw new p020ai.n();
                }
                str = "☁️ ";
            }
            sb2.append(str);
            sb2.append(" Successful (");
            sb2.append(fVar.name());
            sb2.append(") - ");
            sb2.append(gVar.f59591b);
            vVar.h("RealImageLoader", 4, sb2.toString(), null);
        }
        boolean z10 = aVar instanceof p257m6.d;
        Drawable drawable = oVar.f59657a;
        if (z10) {
            p257m6.c cVarA = oVar.f59658b.f59597h.a((p257m6.d) aVar, oVar);
            if (cVarA instanceof p257m6.b) {
                aVar.a(drawable);
            } else {
                cVar.getClass();
                cVarA.a();
            }
        } else if (aVar != null) {
            aVar.a(drawable);
        }
        cVar.getClass();
        gVar.getClass();
    }
}
