package com.apple.android.music.library3;

import S.C2062f1;
import S.C2076l;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f44487c;

    public M0(String str, MediaEntity mediaEntity, boolean z10, InterfaceC7000t0<String> interfaceC7000t0) {
        this.f44485a = mediaEntity;
        this.f44486b = z10;
        this.f44487c = interfaceC7000t0;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 2;
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            InterfaceC7000t0<String> interfaceC7000t0 = this.f44487c;
            interfaceC7000t0.getValue();
            MediaEntity mediaEntity = this.f44485a;
            mediaEntity.getImageAspectRatio();
            mediaEntity.getContentType();
            int contentType = mediaEntity.getContentType();
            interfaceC6988n2.P(-157487718);
            float fB = ExtensionsKt.B(((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp, interfaceC6988n2);
            interfaceC6988n2.P(-1529486548);
            int i11 = (int) ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35816a.invoke(W8.c.f24807b, interfaceC6988n2, 6).f24803c;
            interfaceC6988n2.J();
            float f10 = fB / i11;
            if (contentType == 30) {
                f10 /= 2;
            }
            int i12 = (int) f10;
            AtomicReference<Ic.f> atomicReference = p179i7.e.f59690a;
            int i13 = i12 % 50;
            if (i13 != 0) {
                i12 += 50 - i13;
            }
            float f11 = i12;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
            interfaceC6988n2.J();
            O0.i iVarA = S.J0.a(aVar, mediaEntity.getImageAspectRatio(), false);
            interfaceC6988n2.P(-1743321762);
            p003a0.g gVar = mediaEntity.getContentType() == 6 ? p003a0.h.f28635a : ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35682g;
            interfaceC6988n2.J();
            O0.i iVarF = Kf.f.f(iVarA, gVar);
            String value = interfaceC7000t0.getValue();
            String strA = mediaEntity.getContentType() == 30 ? p199j7.a.BOUNDED_BOX.a() : p199j7.a.SPECIFIC_RECTANGLE.a();
            InterfaceC5453k interfaceC5453k = this.f44486b ? InterfaceC5453k.a.f64982d : InterfaceC5453k.a.f64980b;
            Z0.c cVarA = p411u1.c.a(C4170q0.c(mediaEntity), interfaceC6988n2, 0);
            U0.f fVar = new U0.f(jFloatToRawIntBits);
            interfaceC6988n2.P(-1015038678);
            boolean zC = interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.O(interfaceC7000t0);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new U5.J(mediaEntity, i10, interfaceC7000t0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            Sb.F0.a(iVarF, 0.0f, value, strA, null, interfaceC5453k, null, null, 3, null, cVarA, fVar, (p308oi.l) objA, interfaceC6988n2, 0, 8, 722);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
