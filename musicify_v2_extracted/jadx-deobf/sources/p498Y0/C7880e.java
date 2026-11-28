package p498Y0;

import ai.C8537n;
import ai.C8541r;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.os.Build;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p108F.C1185L;
import p108F.C1197Y;
import p295O1.C4298l;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6543c;
import p419U0.C6544d;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.AbstractC6983b0;
import p438V0.C6971Q;
import p438V0.C6982b;
import p438V0.C6984c;
import p438V0.C6992g;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p478X0.C7567d;
import p478X0.InterfaceC7568e;
import p753lh.C20394f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Y0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7880e {

    /* JADX INFO: renamed from: y */
    public static final InterfaceC7884i f26895y;

    /* JADX INFO: renamed from: a */
    public final C7883h f26896a;

    /* JADX INFO: renamed from: f */
    public Outline f26901f;

    /* JADX INFO: renamed from: j */
    public float f26905j;

    /* JADX INFO: renamed from: k */
    public AbstractC6974U f26906k;

    /* JADX INFO: renamed from: l */
    public C7000k f26907l;

    /* JADX INFO: renamed from: m */
    public C7000k f26908m;

    /* JADX INFO: renamed from: n */
    public boolean f26909n;

    /* JADX INFO: renamed from: o */
    public C7564a f26910o;

    /* JADX INFO: renamed from: p */
    public C6996i f26911p;

    /* JADX INFO: renamed from: q */
    public int f26912q;

    /* JADX INFO: renamed from: s */
    public boolean f26914s;

    /* JADX INFO: renamed from: t */
    public long f26915t;

    /* JADX INFO: renamed from: u */
    public long f26916u;

    /* JADX INFO: renamed from: v */
    public long f26917v;

    /* JADX INFO: renamed from: w */
    public boolean f26918w;

    /* JADX INFO: renamed from: x */
    public RectF f26919x;

    /* JADX INFO: renamed from: b */
    public InterfaceC4289c f26897b = C7567d.f25721a;

    /* JADX INFO: renamed from: c */
    public EnumC4300n f26898c = EnumC4300n.Ltr;

    /* JADX INFO: renamed from: d */
    public InterfaceC21233l<? super InterfaceC7568e, Unit> f26899d = C7878c.f26891a;

    /* JADX INFO: renamed from: e */
    public final C7877b f26900e = new C7877b(this, 0);

    /* JADX INFO: renamed from: g */
    public boolean f26902g = true;

    /* JADX INFO: renamed from: h */
    public long f26903h = 0;

    /* JADX INFO: renamed from: i */
    public long f26904i = 9205357640488583168L;

    /* JADX INFO: renamed from: r */
    public final C7876a f26913r = new C7876a();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        f26895y = lowerCase.equals("robolectric") ? C7885j.f26947a : C7886k.f26948a;
    }

    public C7880e(C7883h c7883h) {
        this.f26896a = c7883h;
        c7883h.m10337d(false);
        this.f26915t = 0L;
        this.f26916u = 0L;
        this.f26917v = 9205357640488583168L;
    }

    /* JADX INFO: renamed from: a */
    public final void m10320a() {
        if (this.f26902g) {
            boolean z10 = this.f26918w;
            C7883h c7883h = this.f26896a;
            if (z10 || c7883h.f26935n > 0.0f) {
                C7000k c7000k = this.f26907l;
                if (c7000k != null) {
                    RectF rectF = this.f26919x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f26919x = rectF;
                    }
                    Path path = c7000k.f23584a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f26901f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f26901f = outline;
                    }
                    outline.setPath(path);
                    this.f26909n = !outline.canClip();
                    this.f26907l = c7000k;
                    outline.setAlpha(c7883h.f26929h);
                    c7883h.m10338e(outline, (((long) Math.round(rectF.height())) & 4294967295L) | (((long) Math.round(rectF.width())) << 32));
                    if (this.f26909n && this.f26918w) {
                        c7883h.m10337d(false);
                        c7883h.m10336c();
                    } else {
                        c7883h.m10337d(this.f26918w);
                    }
                } else {
                    c7883h.m10337d(z10);
                    Outline outline2 = this.f26901f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f26901f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jM6495c = C4299m.m6495c(this.f26916u);
                    long j10 = this.f26903h;
                    long j11 = this.f26904i;
                    long j12 = j11 == 9205357640488583168L ? jM6495c : j11;
                    int i10 = (int) (j10 >> 32);
                    int i11 = (int) (j10 & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11)), this.f26905j);
                    outline3.setAlpha(c7883h.f26929h);
                    c7883h.m10338e(outline3, C4299m.m6493a(j12));
                }
            } else {
                c7883h.m10337d(false);
                c7883h.m10338e(null, 0L);
            }
        }
        this.f26902g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[LOOP:0: B:14:0x0023->B:24:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d A[EDGE_INSN: B:29:0x005d->B:25:0x005d BREAK  A[LOOP:0: B:14:0x0023->B:24:0x005a], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m10321b() {
        if (this.f26914s && this.f26912q == 0) {
            C7876a c7876a = this.f26913r;
            C7880e c7880e = c7876a.f26884a;
            if (c7880e != null) {
                c7880e.m10325f();
                c7876a.f26884a = null;
            }
            C1185L<C7880e> c1185l = c7876a.f26886c;
            if (c1185l != null) {
                Object[] objArr = c1185l.f3565b;
                long[] jArr = c1185l.f3564a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    ((C7880e) objArr[(i10 << 3) + i12]).m10325f();
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                c1185l.m2048e();
            }
            this.f26896a.m10336c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10322c(InterfaceC7016x interfaceC7016x, C7880e c7880e) {
        boolean z10;
        float f10;
        if (this.f26914s) {
            return;
        }
        m10320a();
        C7883h c7883h = this.f26896a;
        RenderNode renderNode = c7883h.f26924c;
        if (!renderNode.hasDisplayList()) {
            try {
                InterfaceC4289c interfaceC4289c = this.f26897b;
                EnumC4300n enumC4300n = this.f26898c;
                C7877b c7877b = this.f26900e;
                C7564a c7564a = c7883h.f26923b;
                RenderNode renderNode2 = c7883h.f26924c;
                RecordingCanvas recordingCanvasBeginRecording = renderNode2.beginRecording();
                try {
                    C20394f c20394f = c7883h.f26922a;
                    C6982b c6982b = (C6982b) c20394f.f66154a;
                    Canvas canvas = c6982b.f23514a;
                    c6982b.f23514a = recordingCanvasBeginRecording;
                    C7564a.b bVar = c7564a.f25710b;
                    bVar.m10024f(interfaceC4289c);
                    bVar.m10025g(enumC4300n);
                    bVar.f25718b = this;
                    bVar.m10026h(c7883h.f26925d);
                    bVar.m10023e(c6982b);
                    c7877b.invoke(c7564a);
                    ((C6982b) c20394f.f66154a).f23514a = canvas;
                    renderNode2.endRecording();
                } catch (Throwable th2) {
                    renderNode2.endRecording();
                    throw th2;
                }
            } catch (Throwable unused) {
            }
        }
        boolean z11 = c7883h.f26935n > 0.0f;
        if (z11) {
            interfaceC7016x.mo9414i();
        }
        Canvas canvasM9427b = C6984c.m9427b(interfaceC7016x);
        boolean zIsHardwareAccelerated = canvasM9427b.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j10 = this.f26915t;
            float f11 = (int) (j10 >> 32);
            float f12 = (int) (j10 & 4294967295L);
            long j11 = this.f26916u;
            float f13 = f11 + ((int) (j11 >> 32));
            float f14 = ((int) (j11 & 4294967295L)) + f12;
            float f15 = c7883h.f26929h;
            int i10 = c7883h.f26930i;
            if (f15 < 1.0f || i10 != 3 || c7883h.f26946y == 1) {
                C6996i c6996iM9441a = this.f26911p;
                if (c6996iM9441a == null) {
                    c6996iM9441a = C6998j.m9441a();
                    this.f26911p = c6996iM9441a;
                }
                c6996iM9441a.mo9382r(f15);
                c6996iM9441a.mo9377e(i10);
                c6996iM9441a.m9436l(null);
                canvasM9427b = canvasM9427b;
                f10 = f11;
                canvasM9427b.saveLayer(f10, f12, f13, f14, c6996iM9441a.f23574a);
            } else {
                canvasM9427b.save();
                canvasM9427b = canvasM9427b;
                f10 = f11;
            }
            canvasM9427b.translate(f10, f12);
            Matrix matrix = c7883h.f26927f;
            if (matrix == null) {
                matrix = new Matrix();
                c7883h.f26927f = matrix;
            }
            renderNode.getMatrix(matrix);
            canvasM9427b.concat(matrix);
        }
        boolean z12 = !zIsHardwareAccelerated && this.f26918w;
        if (z12) {
            interfaceC7016x.save();
            AbstractC6974U abstractC6974UM10324e = m10324e();
            if (abstractC6974UM10324e instanceof AbstractC6974U.b) {
                interfaceC7016x.m9466r(((AbstractC6974U.b) abstractC6974UM10324e).f23506a);
            } else if (abstractC6974UM10324e instanceof AbstractC6974U.c) {
                C7000k c7000kM9449a = this.f26908m;
                if (c7000kM9449a != null) {
                    c7000kM9449a.mo9396t();
                } else {
                    c7000kM9449a = C7004m.m9449a();
                    this.f26908m = c7000kM9449a;
                }
                c7000kM9449a.mo9386A(((AbstractC6974U.c) abstractC6974UM10324e).f23507a, InterfaceC6977X.a.CounterClockwise);
                interfaceC7016x.mo9415j(c7000kM9449a, 1);
            } else {
                if (!(abstractC6974UM10324e instanceof AbstractC6974U.a)) {
                    throw new C8537n();
                }
                interfaceC7016x.mo9415j(((AbstractC6974U.a) abstractC6974UM10324e).f23505a, 1);
            }
        }
        if (c7880e != null) {
            C7876a c7876a = c7880e.f26913r;
            if (!c7876a.f26888e) {
                C6971Q.m9362a("Only add dependencies during a tracking");
            }
            C1185L<C7880e> c1185l = c7876a.f26886c;
            if (c1185l != null) {
                c1185l.m2047d(this);
            } else if (c7876a.f26884a != null) {
                C1185L<C7880e> c1185lM2083a = C1197Y.m2083a();
                C7880e c7880e2 = c7876a.f26884a;
                C19981l.m26522d(c7880e2);
                c1185lM2083a.m2047d(c7880e2);
                c1185lM2083a.m2047d(this);
                c7876a.f26886c = c1185lM2083a;
                c7876a.f26884a = null;
            } else {
                c7876a.f26884a = this;
            }
            C1185L<C7880e> c1185l2 = c7876a.f26887d;
            if (c1185l2 != null) {
                z10 = !c1185l2.m2055l(this);
            } else if (c7876a.f26885b != this) {
                z10 = true;
            } else {
                c7876a.f26885b = null;
                z10 = false;
            }
            if (z10) {
                this.f26912q++;
            }
        }
        if (C6984c.m9427b(interfaceC7016x).isHardwareAccelerated()) {
            C6984c.m9427b(interfaceC7016x).drawRenderNode(renderNode);
        } else {
            C7564a c7564a2 = this.f26910o;
            if (c7564a2 == null) {
                c7564a2 = new C7564a();
                this.f26910o = c7564a2;
            }
            InterfaceC4289c interfaceC4289c2 = this.f26897b;
            EnumC4300n enumC4300n2 = this.f26898c;
            long jM6495c = C4299m.m6495c(this.f26916u);
            C7564a.b bVar2 = c7564a2.f25710b;
            InterfaceC4289c interfaceC4289cM10020b = bVar2.m10020b();
            EnumC4300n enumC4300nM10021c = bVar2.m10021c();
            InterfaceC7016x interfaceC7016xM10019a = bVar2.m10019a();
            long jM10022d = bVar2.m10022d();
            C7880e c7880e3 = bVar2.f25718b;
            bVar2.m10024f(interfaceC4289c2);
            bVar2.m10025g(enumC4300n2);
            bVar2.m10023e(interfaceC7016x);
            bVar2.m10026h(jM6495c);
            bVar2.f25718b = this;
            interfaceC7016x.save();
            try {
                m10323d(c7564a2);
                interfaceC7016x.mo9412g();
                bVar2.m10024f(interfaceC4289cM10020b);
                bVar2.m10025g(enumC4300nM10021c);
                bVar2.m10023e(interfaceC7016xM10019a);
                bVar2.m10026h(jM10022d);
                bVar2.f25718b = c7880e3;
            } catch (Throwable th3) {
                interfaceC7016x.mo9412g();
                bVar2.m10024f(interfaceC4289cM10020b);
                bVar2.m10025g(enumC4300nM10021c);
                bVar2.m10023e(interfaceC7016xM10019a);
                bVar2.m10026h(jM10022d);
                bVar2.f25718b = c7880e3;
                throw th3;
            }
        }
        if (z12) {
            interfaceC7016x.mo9412g();
        }
        if (z11) {
            interfaceC7016x.mo9421p();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasM9427b.restore();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:20:0x0046->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[EDGE_INSN: B:34:0x0080->B:31:0x0080 BREAK  A[LOOP:0: B:20:0x0046->B:30:0x007d], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m10323d(InterfaceC7568e interfaceC7568e) {
        C7876a c7876a = this.f26913r;
        c7876a.f26885b = c7876a.f26884a;
        C1185L<C7880e> c1185l = c7876a.f26886c;
        if (c1185l != null && c1185l.m2082c()) {
            C1185L<C7880e> c1185lM2083a = c7876a.f26887d;
            if (c1185lM2083a == null) {
                c1185lM2083a = C1197Y.m2083a();
                c7876a.f26887d = c1185lM2083a;
            }
            c1185lM2083a.m2053j(c1185l);
            c1185l.m2048e();
        }
        c7876a.f26888e = true;
        this.f26899d.invoke(interfaceC7568e);
        c7876a.f26888e = false;
        C7880e c7880e = c7876a.f26885b;
        if (c7880e != null) {
            c7880e.m10325f();
        }
        C1185L<C7880e> c1185l2 = c7876a.f26887d;
        if (c1185l2 == null || !c1185l2.m2082c()) {
            return;
        }
        Object[] objArr = c1185l2.f3565b;
        long[] jArr = c1185l2.f3564a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((C7880e) objArr[(i10 << 3) + i12]).m10325f();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        c1185l2.m2048e();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC6974U m10324e() {
        AbstractC6974U bVar;
        AbstractC6974U abstractC6974U = this.f26906k;
        C7000k c7000k = this.f26907l;
        if (abstractC6974U != null) {
            return abstractC6974U;
        }
        if (c7000k != null) {
            AbstractC6974U.a aVar = new AbstractC6974U.a(c7000k);
            this.f26906k = aVar;
            return aVar;
        }
        long jM6495c = C4299m.m6495c(this.f26916u);
        long j10 = this.f26903h;
        long j11 = this.f26904i;
        if (j11 != 9205357640488583168L) {
            jM6495c = j11;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM6495c >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM6495c & 4294967295L)) + fIntBitsToFloat2;
        float f10 = this.f26905j;
        if (f10 > 0.0f) {
            bVar = new AbstractC6974U.c(C1118N.m1829b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10)))));
        } else {
            bVar = new AbstractC6974U.b(new C6544d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f26906k = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: f */
    public final void m10325f() {
        this.f26912q--;
        m10321b();
    }

    /* JADX INFO: renamed from: g */
    public final void m10326g(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n, long j10, InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
        boolean zM6491b = C4298l.m6491b(this.f26916u, j10);
        C7883h c7883h = this.f26896a;
        if (!zM6491b) {
            this.f26916u = j10;
            long j11 = this.f26915t;
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            RenderNode renderNode = c7883h.f26924c;
            renderNode.setPosition(i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
            c7883h.f26925d = C4299m.m6495c(j10);
            if (this.f26904i == 9205357640488583168L) {
                this.f26902g = true;
                m10320a();
            }
        }
        this.f26897b = interfaceC4289c;
        this.f26898c = enumC4300n;
        this.f26899d = interfaceC21233l;
        C7877b c7877b = this.f26900e;
        C7564a c7564a = c7883h.f26923b;
        RenderNode renderNode2 = c7883h.f26924c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode2.beginRecording();
        try {
            C20394f c20394f = c7883h.f26922a;
            C6982b c6982b = (C6982b) c20394f.f66154a;
            Canvas canvas = c6982b.f23514a;
            c6982b.f23514a = recordingCanvasBeginRecording;
            C7564a.b bVar = c7564a.f25710b;
            bVar.m10024f(interfaceC4289c);
            bVar.m10025g(enumC4300n);
            bVar.f25718b = this;
            bVar.m10026h(c7883h.f26925d);
            bVar.m10023e(c6982b);
            c7877b.invoke(c7564a);
            ((C6982b) c20394f.f66154a).f23514a = canvas;
        } finally {
            renderNode2.endRecording();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10327h(float f10) {
        C7883h c7883h = this.f26896a;
        if (c7883h.f26929h == f10) {
            return;
        }
        c7883h.f26929h = f10;
        c7883h.f26924c.setAlpha(f10);
    }

    /* JADX INFO: renamed from: i */
    public final void m10328i(boolean z10) {
        if (this.f26918w != z10) {
            this.f26918w = z10;
            this.f26902g = true;
            m10320a();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m10329j(AbstractC6983b0 abstractC6983b0) {
        RenderEffect renderEffectMo9425a;
        C7883h c7883h = this.f26896a;
        if (C19981l.m26521c(c7883h.f26945x, abstractC6983b0)) {
            return;
        }
        c7883h.f26945x = abstractC6983b0;
        if (Build.VERSION.SDK_INT >= 31) {
            if (abstractC6983b0 != null) {
                renderEffectMo9425a = abstractC6983b0.f23517a;
                if (renderEffectMo9425a == null) {
                    renderEffectMo9425a = abstractC6983b0.mo9425a();
                    abstractC6983b0.f23517a = renderEffectMo9425a;
                }
            } else {
                renderEffectMo9425a = null;
            }
            c7883h.f26924c.setRenderEffect(renderEffectMo9425a);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10330k(long j10, long j11, float f10) {
        if (C6543c.m8812b(this.f26903h, j10) && C6546f.m8832a(this.f26904i, j11) && this.f26905j == f10 && this.f26907l == null) {
            return;
        }
        this.f26906k = null;
        this.f26907l = null;
        this.f26902g = true;
        this.f26909n = false;
        this.f26903h = j10;
        this.f26904i = j11;
        this.f26905j = f10;
        m10320a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m10331l(AbstractC18775c abstractC18775c) {
        C7879d c7879d;
        if (abstractC18775c instanceof C7879d) {
            c7879d = (C7879d) abstractC18775c;
            int i10 = c7879d.f26894c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7879d.f26894c = i10 - Integer.MIN_VALUE;
            } else {
                c7879d = new C7879d(this, abstractC18775c);
            }
        } else {
            c7879d = new C7879d(this, abstractC18775c);
        }
        Object objMo10340a = c7879d.f26892a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7879d.f26894c;
        if (i11 == 0) {
            C8541r.m11034b(objMo10340a);
            c7879d.f26894c = 1;
            objMo10340a = f26895y.mo10340a(this, c7879d);
            if (objMo10340a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo10340a);
        }
        return new C6992g((Bitmap) objMo10340a);
    }
}
