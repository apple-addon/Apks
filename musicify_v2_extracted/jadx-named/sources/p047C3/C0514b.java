package p047C3;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17074U4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17095X4;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiFunction;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0102h;
import p032Ba.C0283F;
import p151H0.C1852h;
import p151H0.C1853i;
import p234L0.C3411d;
import p234L0.C3419l;
import p234L0.C3420m;
import p234L0.C3424q;
import p234L0.C3428u;
import p234L0.InterfaceC3421n;
import p292Nj.AbstractC4089a;
import p292Nj.C4040A;
import p292Nj.C4087Y;
import p292Nj.EnumC4056I;
import p295O1.C4297k;
import p296O2.C4315j;
import p371Re.InterfaceC5193Q;
import p396Sj.C6217a;
import p419U0.C6544d;
import p438V0.C7017y;
import p452Ve.C7202l;
import p457W.C7353t0;
import p457W.C7357v0;
import p457W.C7359w0;
import p457W.C7361x0;
import p477X.AbstractC7532U;
import p496Xj.C7858c;
import p569bk.InterfaceC10091c;
import p625ei.C18311f;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: C3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0514b implements InterfaceC5193Q, InterfaceC10427i0 {

    /* JADX INFO: renamed from: b */
    public static ExecutorService f1702b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1703a;

    public /* synthetic */ C0514b(int i10) {
        this.f1703a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final C4297k m944b(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new C4297k(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (j11 & 4294967295L)) + i11);
    }

    /* JADX INFO: renamed from: c */
    public static final void m945c(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-709502251);
        if (c25613qMo31819i.mo31829s(i10 & 1, (i10 & 3) != 2)) {
            C25519E1 c25519e1 = C3424q.f11477a;
            InterfaceC3421n interfaceC3421n = (InterfaceC3421n) c25613qMo31819i.mo31835y(c25519e1);
            c25613qMo31819i.mo31810P(1967007413);
            Object[] objArr = new Object[0];
            C3428u c3428u = C3419l.f11464e;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C3420m(0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C3419l c3419l = (C3419l) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, c25613qMo31819i, C13449BR.showDescription);
            c3419l.f11467c = (InterfaceC3421n) c25613qMo31819i.mo31835y(c25519e1);
            c25613qMo31819i.m31917Y(false);
            Object[] objArr2 = {interfaceC3421n};
            C3428u c3428u2 = new C3428u(new C7353t0(0), new C0102h(interfaceC3421n, 3, c3419l));
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC3421n) | c25613qMo31819i.mo31797C(c3419l);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0283F(interfaceC3421n, 2, c3419l);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C7357v0 c7357v0 = (C7357v0) C3411d.m5321b(objArr2, c3428u2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0);
            C25520F.m31681a(c25519e1.mo31680b(c7357v0), C1853i.m3073c(-412824043, true, new C7359w0(c1852h, c7357v0, 0), c25613qMo31819i), c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7361x0(c1852h, i10, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static CompletableFuture m946d(InterfaceC21237p interfaceC21237p) {
        C18311f c18311f = C18311f.f58862a;
        EnumC4056I enumC4056I = EnumC4056I.DEFAULT;
        enumC4056I.getClass();
        if (enumC4056I == EnumC4056I.LAZY) {
            throw new IllegalArgumentException((enumC4056I + " start is not supported").toString());
        }
        InterfaceC18310e interfaceC18310eM6118a = C4040A.m6118a(c18311f, c18311f, true);
        C7858c c7858c = C4087Y.f13770a;
        if (interfaceC18310eM6118a != c7858c && interfaceC18310eM6118a.get(InterfaceC18309d.a.f58861a) == null) {
            interfaceC18310eM6118a = interfaceC18310eM6118a.plus(c7858c);
        }
        CompletableFuture completableFuture = new CompletableFuture();
        AbstractC4089a c6217a = new C6217a(interfaceC18310eM6118a, completableFuture);
        completableFuture.handle((BiFunction) c6217a);
        c6217a.m6201B0(enumC4056I, c6217a, interfaceC21237p);
        return completableFuture;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized Executor m947e() {
        try {
            if (f1702b == null) {
                int i10 = C0519d0.f1713a;
                f1702b = Executors.newSingleThreadExecutor(new ThreadFactoryC0511Z("ExoPlayer:BackgroundExecutor"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1702b;
    }

    /* JADX INFO: renamed from: f */
    public static final String m948f(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "";
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC10091c m949h(Object obj, InterfaceC10091c... interfaceC10091cArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC10091cArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC10091cArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = InterfaceC10091c.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC10091cArr, interfaceC10091cArr.length));
            if (objInvoke instanceof InterfaceC10091c) {
                return (InterfaceC10091c) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m950i(Object obj, InterfaceC21222a message) {
        C19981l.m26525g(obj, "<this>");
        C19981l.m26525g(message, "message");
    }

    /* JADX INFO: renamed from: j */
    public static final void m951j(Object obj, InterfaceC21222a message) {
        C19981l.m26525g(obj, "<this>");
        C19981l.m26525g(message, "message");
    }

    /* JADX INFO: renamed from: k */
    public static final long m952k(long j10, float f10) {
        return (Float.isNaN(f10) || f10 >= 1.0f) ? j10 : C7017y.m9469b(j10, C7017y.m9471d(j10) * f10);
    }

    /* JADX INFO: renamed from: l */
    public static final C4297k m953l(C6544d c6544d) {
        return new C4297k(Math.round(c6544d.f22021a), Math.round(c6544d.f22022b), Math.round(c6544d.f22023c), Math.round(c6544d.f22024d));
    }

    /* JADX INFO: renamed from: m */
    public static void m954m(Status status, Object obj, C7202l c7202l) {
        if (status.m20342a0()) {
            c7202l.m9686b(obj);
        } else {
            c7202l.m9685a(C4315j.m6552g(status));
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1703a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17095X4) C17074U4.f55059b.get()).mo21373b());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20923f());
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }

    public C0514b(AbstractC7532U abstractC7532U) {
        this.f1703a = 7;
    }
}
