package p322pc;

import C4.f;
import F3.m;
import H0.h;
import H0.i;
import Nj.C1699g;
import Nj.Y;
import Qj.InterfaceC1832g;
import X2.C2699a;
import X2.C2701c;
import X2.C2703e;
import X2.C2704f;
import X2.F;
import X2.j;
import X2.s;
import Xj.b;
import Xj.c;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.B;
import p135g3.C4987a;
import p202ja.g1;
import p202ja.h1;
import p263mc.O;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: pc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5707k implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f68511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f68516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f68517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f68518h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f68519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f68520k;
    public final /* synthetic */ h l;

    public C5707k(Context context, boolean z10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, boolean z11, String str, float f10, boolean z12, String str2, h hVar) {
        this.f68511a = context;
        this.f68512b = z10;
        this.f68513c = interfaceC7000t0;
        this.f68514d = interfaceC7000t1;
        this.f68515e = interfaceC7000t2;
        this.f68516f = z11;
        this.f68517g = str;
        this.f68518h = f10;
        this.f68519j = z12;
        this.f68520k = str2;
        this.l = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        boolean zBooleanValue;
        Bitmap bitmap;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean zBooleanValue2 = ((Boolean) this.f68513c.getValue()).booleanValue();
            InterfaceC7000t0 interfaceC7000t0 = this.f68514d;
            boolean zBooleanValue3 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            O.d playbackInfo = (O.d) this.f68515e.getValue();
            Context context = this.f68511a;
            l.g(context, "context");
            l.g(playbackInfo, "playbackInfo");
            interfaceC6988n2.P(903788654);
            s.a aVar = s.a.f25535a;
            s sVarA = C2701c.a(aVar, new C2699a(R.drawable.appwidget_background), null, 6);
            interfaceC6988n2.P(-652050046);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = h1.a();
                interfaceC6988n2.t(objA);
            }
            InterfaceC1832g interfaceC1832g = (InterfaceC1832g) objA;
            interfaceC6988n2.J();
            AtomicReference<Boolean> atomicReference = h1.f60831f;
            Boolean bool = atomicReference.get();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                c cVar = Y.f13596a;
                Boolean bool2 = (Boolean) C1699g.d(b.f26480b, new g1(2, null));
                boolean zBooleanValue4 = bool2.booleanValue();
                while (!atomicReference.compareAndSet(null, bool2) && atomicReference.get() == null) {
                }
                Boolean bool3 = atomicReference.get();
                zBooleanValue = bool3 != null ? bool3.booleanValue() : zBooleanValue4;
            }
            InterfaceC7000t0 interfaceC7000t0B = f.b(interfaceC1832g, Boolean.valueOf(zBooleanValue), null, interfaceC6988n2, 0, 2);
            if (zBooleanValue2 && this.f68512b) {
                Bitmap bitmap2 = playbackInfo.f65290g;
                if (Build.VERSION.SDK_INT < 31 || !((Boolean) interfaceC7000t0B.getValue()).booleanValue() || bitmap2 == null || (bitmap = playbackInfo.f65291h) == null) {
                    int i10 = playbackInfo.f65289f;
                    sVarA = C2701c.a(aVar, new C2699a(R.drawable.appwidget_background), new C2704f(new F(new p114f3.c(m.c(i10), m.c(i10)))), 2);
                    interfaceC6988n2.J();
                } else {
                    sVarA = C2701c.a(aVar, new C2703e(bitmap), null, 4);
                    interfaceC6988n2.J();
                }
            } else {
                if (zBooleanValue3) {
                    sVarA = C2701c.a(aVar, new C2699a(R.drawable.appwidget_background), new C2704f(new F(((a) interfaceC6988n2.y(j.f25520e)).f57844A)), 2);
                }
                interfaceC6988n2.J();
            }
            p135g3.f.a(B.b(aVar), C4987a.f58548e, i.c(-876189993, true, new C5706j(sVarA, this.f68516f, this.f68511a, this.f68517g, this.f68518h, this.f68519j, this.f68520k, this.l, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        }
        return Unit.f62964a;
    }
}
