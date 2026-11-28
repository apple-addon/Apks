package p483X5;

import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.AbstractC9187u;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import p067D1.C0767v;
import p149Gj.C1725p;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p523Z5.C8215b;
import p523Z5.EnumC8219f;
import p577c6.C10135a;
import p577c6.C10136b;
import p577c6.C10137c;
import p577c6.C10138d;
import p577c6.C10139e;
import p577c6.C10143i;
import p577c6.C10144j;
import p577c6.C10146l;
import p597d6.C18052a;
import p616e6.C18242a;
import p616e6.C18244c;
import p625ei.InterfaceC18310e;
import p635f6.C18407a;
import p635f6.C18408b;
import p635f6.C18409c;
import p635f6.C18411e;
import p635f6.C18412f;
import p635f6.C18413g;
import p654g6.InterfaceC18676b;
import p688i6.AbstractC19103h;
import p688i6.C19096a;
import p688i6.C19098c;
import p688i6.C19100e;
import p688i6.C19102g;
import p688i6.C19104i;
import p688i6.C19105j;
import p688i6.C19109n;
import p688i6.C19110o;
import p688i6.C19113r;
import p688i6.InterfaceC19108m;
import p708j6.C19321g;
import p708j6.InterfaceC19322h;
import p721jk.C19600u;
import p729k6.InterfaceC19681a;
import p729k6.InterfaceC19682b;
import p762m6.C20579b;
import p762m6.InterfaceC20580c;
import p762m6.InterfaceC20581d;
import p775n6.C20756e;
import p775n6.C20757f;
import p775n6.C20758g;
import p775n6.C20761j;
import p775n6.ComponentCallbacks2C20763l;

/* JADX INFO: renamed from: X5.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7675n implements InterfaceC7668g {

    /* JADX INFO: renamed from: a */
    public final Context f26183a;

    /* JADX INFO: renamed from: b */
    public final C19098c f26184b;

    /* JADX INFO: renamed from: c */
    public final C8543t f26185c;

    /* JADX INFO: renamed from: d */
    public final C20761j f26186d;

    /* JADX INFO: renamed from: e */
    public final C0767v f26187e;

    /* JADX INFO: renamed from: f */
    public final C6877d f26188f;

    /* JADX INFO: renamed from: g */
    public final C19109n f26189g;

    /* JADX INFO: renamed from: h */
    public final C7663b f26190h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f26191i;

    public C7675n(Context context, C19098c c19098c, C8543t c8543t, C8543t c8543t2, C8543t c8543t3, C7663b c7663b, C20761j c20761j, C0767v c0767v) {
        this.f26183a = context;
        this.f26184b = c19098c;
        this.f26185c = c8543t;
        this.f26186d = c20761j;
        this.f26187e = c0767v;
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        this.f26188f = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0()).plus(new C7674m(this)));
        ComponentCallbacks2C20763l componentCallbacks2C20763l = new ComponentCallbacks2C20763l(this);
        C19109n c19109n = new C19109n(this, componentCallbacks2C20763l);
        this.f26189g = c19109n;
        C7663b.a aVar = new C7663b.a(c7663b);
        aVar.m10202b(new C18409c(), C19600u.class);
        aVar.m10202b(new C18413g(), String.class);
        aVar.m10202b(new C18408b(), Uri.class);
        aVar.m10202b(new C18412f(), Uri.class);
        aVar.m10202b(new C18411e(), Integer.class);
        aVar.m10202b(new C18407a(), byte[].class);
        C18244c c18244c = new C18244c();
        ArrayList arrayList = aVar.f26145c;
        arrayList.add(new Pair(c18244c, Uri.class));
        arrayList.add(new Pair(new C18242a(c20761j.f67405a), File.class));
        aVar.m10201a(new C10144j.a(c8543t3, c8543t2, c20761j.f67407c), Uri.class);
        aVar.m10201a(new C10143i.a(), File.class);
        aVar.m10201a(new C10135a.a(), Uri.class);
        aVar.m10201a(new C10138d.a(), Uri.class);
        aVar.m10201a(new C10146l.a(), Uri.class);
        aVar.m10201a(new C10139e.a(), Drawable.class);
        aVar.m10201a(new C10136b.a(), Bitmap.class);
        aVar.m10201a(new C10137c.a(), ByteBuffer.class);
        aVar.f26147e.add(new C8215b.b(c20761j.f67408d, c20761j.f67409e));
        C7663b c7663bM10203c = aVar.m10203c();
        this.f26190h = c7663bM10203c;
        this.f26191i = C10083v.m14466v0(new C18052a(this, componentCallbacks2C20763l, c19109n, c0767v), c7663bM10203c.f26138a);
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
    /* JADX INFO: renamed from: c */
    public static final Object m10208c(C7675n c7675n, C19102g c19102g, int i10, AbstractC18775c abstractC18775c) {
        C7672k c7672k;
        InterfaceC7664c interfaceC7664c;
        ?? r10;
        InterfaceC7664c interfaceC7664c2;
        C7675n c7675n2;
        ?? r11;
        ?? r12;
        Bitmap bitmap;
        InterfaceC7664c interfaceC7664c3;
        C19102g c19102g2;
        InterfaceC19108m interfaceC19108m;
        C7675n c7675n3;
        C7675n c7675n4;
        C0767v c0767v;
        C7675n c7675n5;
        InterfaceC19108m interfaceC19108m2;
        C19102g c19102g3;
        InterfaceC7664c interfaceC7664c4;
        InterfaceC19108m interfaceC19108m3;
        C19102g c19102g4;
        InterfaceC7664c interfaceC7664c5;
        AbstractC19103h abstractC19103h;
        InterfaceC7664c interfaceC7664c6;
        Object objM6224f;
        InterfaceC19108m interfaceC19108m4;
        C19102g c19102g5;
        Drawable drawableM27348b;
        InterfaceC19681a interfaceC19681a;
        Object objMo10388a;
        C7675n c7675n6 = c7675n;
        C19102g c19102g6 = c19102g;
        c7675n6.getClass();
        if (abstractC18775c instanceof C7672k) {
            c7672k = (C7672k) abstractC18775c;
            int i11 = c7672k.f26175h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7672k.f26175h = i11 - Integer.MIN_VALUE;
            } else {
                c7672k = new C7672k(c7675n6, abstractC18775c);
            }
        } else {
            c7672k = new C7672k(c7675n6, abstractC18775c);
        }
        C7672k c7672k2 = c7672k;
        Object obj = c7672k2.f26173f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c7672k2.f26175h;
        if (i12 != 0) {
            try {
                if (i12 == 1) {
                    InterfaceC7664c interfaceC7664c7 = c7672k2.f26171d;
                    C19102g c19102g7 = c7672k2.f26170c;
                    InterfaceC19108m interfaceC19108m5 = c7672k2.f26169b;
                    C7675n c7675n7 = c7672k2.f26168a;
                    C8541r.m11034b(obj);
                    interfaceC7664c2 = interfaceC7664c7;
                    c7675n2 = c7675n7;
                    c19102g5 = c19102g7;
                    interfaceC19108m4 = interfaceC19108m5;
                    if (c7675n2.m10209d() != null) {
                        c19102g5.getClass();
                    }
                    c19102g5.f61152E.getClass();
                    drawableM27348b = C20757f.m27348b(c19102g5, c19102g5.f61148A, c19102g5.f61178z);
                    interfaceC19681a = c19102g5.f61155c;
                    if (interfaceC19681a != null) {
                        interfaceC19681a.mo10387b(drawableM27348b);
                    }
                    interfaceC7664c2.getClass();
                    InterfaceC19322h interfaceC19322h = c19102g5.f61175w;
                    c7672k2.f26168a = c7675n2;
                    c7672k2.f26169b = interfaceC19108m4;
                    c7672k2.f26170c = c19102g5;
                    c7672k2.f26171d = interfaceC7664c2;
                    c7672k2.f26172e = null;
                    c7672k2.f26175h = 2;
                    objMo10388a = interfaceC19322h.mo10388a(c7672k2);
                    if (objMo10388a != enumC18475a) {
                        c7675n3 = c7675n2;
                        interfaceC7664c3 = interfaceC7664c2;
                        c19102g2 = c19102g5;
                        obj = objMo10388a;
                        bitmap = null;
                        interfaceC19108m = interfaceC19108m4;
                        interfaceC7664c3.getClass();
                        AbstractC4044C abstractC4044C = c19102g2.f61170r;
                        C7673l c7673l = new C7673l(c19102g2, c7675n3, (C19321g) obj, interfaceC7664c3, bitmap, null);
                        interfaceC7664c6 = interfaceC7664c3;
                        c7672k2.f26168a = c7675n3;
                        c7672k2.f26169b = interfaceC19108m;
                        c7672k2.f26170c = c19102g2;
                        c7672k2.f26171d = interfaceC7664c6;
                        c7672k2.f26172e = null;
                        c7672k2.f26175h = 3;
                        objM6224f = C4101g.m6224f(abstractC4044C, c7673l, c7672k2);
                        if (objM6224f != enumC18475a) {
                            interfaceC7664c5 = interfaceC7664c6;
                            c19102g4 = c19102g2;
                            obj = objM6224f;
                            interfaceC19108m3 = interfaceC19108m;
                            c7675n4 = c7675n3;
                        }
                    }
                    return enumC18475a;
                }
                if (i12 == 2) {
                    Bitmap bitmap2 = c7672k2.f26172e;
                    InterfaceC7664c interfaceC7664c8 = c7672k2.f26171d;
                    C19102g c19102g8 = c7672k2.f26170c;
                    InterfaceC19108m interfaceC19108m6 = c7672k2.f26169b;
                    C7675n c7675n8 = c7672k2.f26168a;
                    try {
                        C8541r.m11034b(obj);
                        bitmap = bitmap2;
                        interfaceC7664c3 = interfaceC7664c8;
                        c19102g2 = c19102g8;
                        interfaceC19108m = interfaceC19108m6;
                        c7675n3 = c7675n8;
                        try {
                            interfaceC7664c3.getClass();
                            AbstractC4044C abstractC4044C2 = c19102g2.f61170r;
                            C7673l c7673l2 = new C7673l(c19102g2, c7675n3, (C19321g) obj, interfaceC7664c3, bitmap, null);
                            interfaceC7664c6 = interfaceC7664c3;
                            try {
                                c7672k2.f26168a = c7675n3;
                                c7672k2.f26169b = interfaceC19108m;
                                c7672k2.f26170c = c19102g2;
                                c7672k2.f26171d = interfaceC7664c6;
                                c7672k2.f26172e = null;
                                c7672k2.f26175h = 3;
                                objM6224f = C4101g.m6224f(abstractC4044C2, c7673l2, c7672k2);
                                if (objM6224f != enumC18475a) {
                                    interfaceC7664c5 = interfaceC7664c6;
                                    c19102g4 = c19102g2;
                                    obj = objM6224f;
                                    interfaceC19108m3 = interfaceC19108m;
                                    c7675n4 = c7675n3;
                                }
                                return enumC18475a;
                            } catch (Throwable th2) {
                                th = th2;
                                c19102g3 = c19102g2;
                                interfaceC7664c4 = interfaceC7664c6;
                                interfaceC19108m2 = interfaceC19108m;
                                c7675n5 = c7675n3;
                                r10 = c7675n5;
                                interfaceC7664c = interfaceC7664c4;
                                r11 = c19102g3;
                                r12 = interfaceC19108m2;
                                if (!(th instanceof CancellationException)) {
                                    r10.f26189g.getClass();
                                    C19100e c19100eM25316a = C19109n.m25316a(r11, th);
                                    r10.m10210e(c19100eM25316a, r11.f61155c, interfaceC7664c);
                                    r12.mo25304u();
                                    return c19100eM25316a;
                                }
                                c0767v = r10.f26187e;
                                if (c0767v != null) {
                                    c0767v.m1402h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f61154b, null);
                                }
                                interfaceC7664c.getClass();
                                r11.getClass();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC7664c6 = interfaceC7664c3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC7664c = interfaceC7664c8;
                        r11 = c19102g8;
                        r12 = interfaceC19108m6;
                        r10 = c7675n8;
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC7664c interfaceC7664c9 = c7672k2.f26171d;
                    C19102g c19102g9 = c7672k2.f26170c;
                    InterfaceC19108m interfaceC19108m7 = c7672k2.f26169b;
                    C7675n c7675n9 = c7672k2.f26168a;
                    C8541r.m11034b(obj);
                    c7675n4 = c7675n9;
                    interfaceC7664c5 = interfaceC7664c9;
                    c19102g4 = c19102g9;
                    interfaceC19108m3 = interfaceC19108m7;
                }
                try {
                    abstractC19103h = (AbstractC19103h) obj;
                    if (abstractC19103h instanceof C19110o) {
                        c7675n4.m10211f((C19110o) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                    } else if (abstractC19103h instanceof C19100e) {
                        c7675n4.m10210e((C19100e) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                    }
                    interfaceC19108m3.mo25304u();
                    return abstractC19103h;
                } catch (Throwable th5) {
                    th = th5;
                    interfaceC7664c4 = interfaceC7664c5;
                    c19102g3 = c19102g4;
                    interfaceC19108m2 = interfaceC19108m3;
                    c7675n5 = c7675n4;
                    r10 = c7675n5;
                    interfaceC7664c = interfaceC7664c4;
                    r11 = c19102g3;
                    r12 = interfaceC19108m2;
                    if (!(th instanceof CancellationException)) {
                        r10.f26189g.getClass();
                        C19100e c19100eM25316a2 = C19109n.m25316a(r11, th);
                        r10.m10210e(c19100eM25316a2, r11.f61155c, interfaceC7664c);
                        r12.mo25304u();
                        return c19100eM25316a2;
                    }
                    c0767v = r10.f26187e;
                    if (c0767v != null) {
                        c0767v.m1402h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f61154b, null);
                    }
                    interfaceC7664c.getClass();
                    r11.getClass();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                interfaceC7664c = c7675n6;
                r10 = -2147483648;
                r11 = i12;
                r12 = c19102g6;
            }
        } else {
            C8541r.m11034b(obj);
            InterfaceC4124r0 interfaceC4124r0M6267k = C4130u0.m6267k(c7672k2.getContext());
            C19109n c19109n = c7675n6.f26189g;
            c19109n.getClass();
            AbstractC9187u abstractC9187u = c19102g6.f61174v;
            InterfaceC19681a interfaceC19681a2 = c19102g6.f61155c;
            InterfaceC19108m c19113r = interfaceC19681a2 instanceof InterfaceC19682b ? new C19113r(c19109n.f61223a, c19102g6, (InterfaceC19682b) interfaceC19681a2, abstractC9187u, interfaceC4124r0M6267k) : new C19096a(abstractC9187u, interfaceC4124r0M6267k);
            c19113r.mo25315m();
            C19102g.a aVarM25309a = C19102g.m25309a(c19102g);
            aVarM25309a.f61180b = c7675n6.f26184b;
            aVarM25309a.f61201w = null;
            C19102g c19102gM25311a = aVarM25309a.m25311a();
            InterfaceC7664c.a aVar = InterfaceC7664c.f26148a;
            try {
                if (c19102gM25311a.f61154b == C19104i.f61202a) {
                    throw new C19105j("The request's data is null.");
                }
                c19113r.start();
                c7675n2 = c7675n6;
                interfaceC7664c2 = aVar;
                c19102g5 = c19102gM25311a;
                interfaceC19108m4 = c19113r;
                if (i10 == 0) {
                    AbstractC9187u abstractC9187u2 = c19102gM25311a.f61174v;
                    c7672k2.f26168a = c7675n6;
                    c7672k2.f26169b = c19113r;
                    c7672k2.f26170c = c19102gM25311a;
                    c7672k2.f26171d = aVar;
                    c7672k2.f26175h = 1;
                    c7675n2 = c7675n6;
                    interfaceC7664c2 = aVar;
                    c19102g5 = c19102gM25311a;
                    interfaceC19108m4 = c19113r;
                    if (C20756e.m27346a(abstractC9187u2, c7672k2) != enumC18475a) {
                        if (c7675n2.m10209d() != null) {
                            c19102g5.getClass();
                        }
                        c19102g5.f61152E.getClass();
                        drawableM27348b = C20757f.m27348b(c19102g5, c19102g5.f61148A, c19102g5.f61178z);
                        interfaceC19681a = c19102g5.f61155c;
                        if (interfaceC19681a != null) {
                            interfaceC19681a.mo10387b(drawableM27348b);
                        }
                        interfaceC7664c2.getClass();
                        InterfaceC19322h interfaceC19322h2 = c19102g5.f61175w;
                        c7672k2.f26168a = c7675n2;
                        c7672k2.f26169b = interfaceC19108m4;
                        c7672k2.f26170c = c19102g5;
                        c7672k2.f26171d = interfaceC7664c2;
                        c7672k2.f26172e = null;
                        c7672k2.f26175h = 2;
                        objMo10388a = interfaceC19322h2.mo10388a(c7672k2);
                        if (objMo10388a != enumC18475a) {
                            c7675n3 = c7675n2;
                            interfaceC7664c3 = interfaceC7664c2;
                            c19102g2 = c19102g5;
                            obj = objMo10388a;
                            bitmap = null;
                            interfaceC19108m = interfaceC19108m4;
                            interfaceC7664c3.getClass();
                            AbstractC4044C abstractC4044C3 = c19102g2.f61170r;
                            C7673l c7673l3 = new C7673l(c19102g2, c7675n3, (C19321g) obj, interfaceC7664c3, bitmap, null);
                            interfaceC7664c6 = interfaceC7664c3;
                            c7672k2.f26168a = c7675n3;
                            c7672k2.f26169b = interfaceC19108m;
                            c7672k2.f26170c = c19102g2;
                            c7672k2.f26171d = interfaceC7664c6;
                            c7672k2.f26172e = null;
                            c7672k2.f26175h = 3;
                            objM6224f = C4101g.m6224f(abstractC4044C3, c7673l3, c7672k2);
                            if (objM6224f != enumC18475a) {
                                interfaceC7664c5 = interfaceC7664c6;
                                c19102g4 = c19102g2;
                                obj = objM6224f;
                                interfaceC19108m3 = interfaceC19108m;
                                c7675n4 = c7675n3;
                                abstractC19103h = (AbstractC19103h) obj;
                                if (abstractC19103h instanceof C19110o) {
                                    c7675n4.m10211f((C19110o) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                                } else if (abstractC19103h instanceof C19100e) {
                                    c7675n4.m10210e((C19100e) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                                }
                                interfaceC19108m3.mo25304u();
                                return abstractC19103h;
                            }
                        }
                    }
                } else {
                    if (c7675n2.m10209d() != null) {
                        c19102g5.getClass();
                    }
                    c19102g5.f61152E.getClass();
                    drawableM27348b = C20757f.m27348b(c19102g5, c19102g5.f61148A, c19102g5.f61178z);
                    interfaceC19681a = c19102g5.f61155c;
                    if (interfaceC19681a != null) {
                        interfaceC19681a.mo10387b(drawableM27348b);
                    }
                    interfaceC7664c2.getClass();
                    InterfaceC19322h interfaceC19322h3 = c19102g5.f61175w;
                    c7672k2.f26168a = c7675n2;
                    c7672k2.f26169b = interfaceC19108m4;
                    c7672k2.f26170c = c19102g5;
                    c7672k2.f26171d = interfaceC7664c2;
                    c7672k2.f26172e = null;
                    c7672k2.f26175h = 2;
                    objMo10388a = interfaceC19322h3.mo10388a(c7672k2);
                    if (objMo10388a != enumC18475a) {
                        c7675n3 = c7675n2;
                        interfaceC7664c3 = interfaceC7664c2;
                        c19102g2 = c19102g5;
                        obj = objMo10388a;
                        bitmap = null;
                        interfaceC19108m = interfaceC19108m4;
                        interfaceC7664c3.getClass();
                        AbstractC4044C abstractC4044C4 = c19102g2.f61170r;
                        C7673l c7673l4 = new C7673l(c19102g2, c7675n3, (C19321g) obj, interfaceC7664c3, bitmap, null);
                        interfaceC7664c6 = interfaceC7664c3;
                        c7672k2.f26168a = c7675n3;
                        c7672k2.f26169b = interfaceC19108m;
                        c7672k2.f26170c = c19102g2;
                        c7672k2.f26171d = interfaceC7664c6;
                        c7672k2.f26172e = null;
                        c7672k2.f26175h = 3;
                        objM6224f = C4101g.m6224f(abstractC4044C4, c7673l4, c7672k2);
                        if (objM6224f != enumC18475a) {
                            interfaceC7664c5 = interfaceC7664c6;
                            c19102g4 = c19102g2;
                            obj = objM6224f;
                            interfaceC19108m3 = interfaceC19108m;
                            c7675n4 = c7675n3;
                            abstractC19103h = (AbstractC19103h) obj;
                            if (abstractC19103h instanceof C19110o) {
                                c7675n4.m10211f((C19110o) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                            } else if (abstractC19103h instanceof C19100e) {
                                c7675n4.m10210e((C19100e) abstractC19103h, c19102g4.f61155c, interfaceC7664c5);
                            }
                            interfaceC19108m3.mo25304u();
                            return abstractC19103h;
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th7) {
                th = th7;
                r10 = c7675n6;
                interfaceC7664c = aVar;
                r11 = c19102gM25311a;
                r12 = c19113r;
            }
        }
        try {
            if (!(th instanceof CancellationException)) {
                r10.f26189g.getClass();
                C19100e c19100eM25316a3 = C19109n.m25316a(r11, th);
                r10.m10210e(c19100eM25316a3, r11.f61155c, interfaceC7664c);
                r12.mo25304u();
                return c19100eM25316a3;
            }
            c0767v = r10.f26187e;
            if (c0767v != null) {
                c0767v.m1402h("RealImageLoader", 4, "🏗  Cancelled - " + r11.f61154b, null);
            }
            interfaceC7664c.getClass();
            r11.getClass();
            throw th;
        } catch (Throwable th8) {
            r12.mo25304u();
            throw th8;
        }
    }

    @Override // p483X5.InterfaceC7668g
    /* JADX INFO: renamed from: a */
    public final C19098c mo10204a() {
        return this.f26184b;
    }

    @Override // p483X5.InterfaceC7668g
    /* JADX INFO: renamed from: b */
    public final Object mo10205b(C19102g c19102g, AbstractC18775c abstractC18775c) {
        return C4054H.m6146e(new C7671j(this, c19102g, null), abstractC18775c);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC18676b m10209d() {
        return (InterfaceC18676b) this.f26185c.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m10210e(C19100e c19100e, InterfaceC19681a interfaceC19681a, InterfaceC7664c interfaceC7664c) {
        C19102g c19102g = c19100e.f61144b;
        C0767v c0767v = this.f26187e;
        if (c0767v != null) {
            c0767v.m1402h("RealImageLoader", 4, "🚨 Failed - " + c19102g.f61154b + " - " + c19100e.f61145c, null);
        }
        if (interfaceC19681a instanceof InterfaceC20581d) {
            InterfaceC20580c interfaceC20580cMo27125a = c19100e.f61144b.f61160h.mo27125a((InterfaceC20581d) interfaceC19681a, c19100e);
            if (interfaceC20580cMo27125a instanceof C20579b) {
                interfaceC19681a.getClass();
            } else {
                interfaceC7664c.getClass();
                interfaceC20580cMo27125a.mo27124a();
            }
        }
        interfaceC7664c.getClass();
        c19102g.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX INFO: renamed from: f */
    public final void m10211f(C19110o c19110o, InterfaceC19681a interfaceC19681a, InterfaceC7664c interfaceC7664c) {
        String str;
        C19102g c19102g = c19110o.f61226b;
        C0767v c0767v = this.f26187e;
        if (c0767v != null) {
            StringBuilder sb2 = new StringBuilder();
            Bitmap.Config[] configArr = C20758g.f67397a;
            int[] iArr = C20758g.a.f67400a;
            EnumC8219f enumC8219f = c19110o.f61227c;
            int i10 = iArr[enumC8219f.ordinal()];
            if (i10 == 1 || i10 == 2) {
                str = "🧠";
            } else if (i10 == 3) {
                str = "💾";
            } else {
                if (i10 != 4) {
                    throw new C8537n();
                }
                str = "☁️ ";
            }
            sb2.append(str);
            sb2.append(" Successful (");
            sb2.append(enumC8219f.name());
            sb2.append(") - ");
            sb2.append(c19102g.f61154b);
            c0767v.m1402h("RealImageLoader", 4, sb2.toString(), null);
        }
        boolean z10 = interfaceC19681a instanceof InterfaceC20581d;
        Drawable drawable = c19110o.f61225a;
        if (z10) {
            InterfaceC20580c interfaceC20580cMo27125a = c19110o.f61226b.f61160h.mo27125a((InterfaceC20581d) interfaceC19681a, c19110o);
            if (interfaceC20580cMo27125a instanceof C20579b) {
                interfaceC19681a.mo10386a(drawable);
            } else {
                interfaceC7664c.getClass();
                interfaceC20580cMo27125a.mo27124a();
            }
        } else if (interfaceC19681a != null) {
            interfaceC19681a.mo10386a(drawable);
        }
        interfaceC7664c.getClass();
        c19102g.getClass();
    }
}
