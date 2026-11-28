package p438V0;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import lk.C20414d;
import p420U1.C6552F;
import p420U1.C6554H;
import p739kk.C19958b;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: V0.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6993g0 extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23557b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6993g0(Object obj, int i10) {
        super(1);
        this.f23556a = i10;
        this.f23557b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f23557b;
        switch (this.f23556a) {
            case 0:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                C6995h0 c6995h0 = (C6995h0) obj2;
                interfaceC6967M.mo9355r0(c6995h0.f23558L);
                interfaceC6967M.mo9351f1(c6995h0.f23559M);
                interfaceC6967M.mo9354r(c6995h0.f23560Q);
                interfaceC6967M.mo9344L1(0.0f);
                interfaceC6967M.mo9340F(0.0f);
                interfaceC6967M.mo9347Q0(c6995h0.f23561T);
                interfaceC6967M.mo9343L0(0.0f);
                interfaceC6967M.mo9345N0(0.0f);
                interfaceC6967M.mo9348a1(c6995h0.f23562U);
                interfaceC6967M.mo9341K0(c6995h0.f23563V);
                interfaceC6967M.mo9357y0(c6995h0.f23564W);
                interfaceC6967M.mo9339B1(c6995h0.f23565X);
                interfaceC6967M.mo9356v0(c6995h0.f23566Y);
                interfaceC6967M.mo9342L(null);
                interfaceC6967M.mo9352o0(c6995h0.f23567Z);
                interfaceC6967M.mo9358z0(c6995h0.f23568a0);
                interfaceC6967M.mo9346P(c6995h0.f23569b0);
                interfaceC6967M.mo9350e(c6995h0.f23570c0);
                interfaceC6967M.mo9353q0();
                break;
            case 1:
                C6554H.m8848a((InterfaceC24253L) obj, (C6552F) obj2);
                break;
            default:
                IOException it = (IOException) obj;
                C19981l.m26525g(it, "it");
                byte[] bArr = C19958b.f64575a;
                ((C20414d) obj2).f66223k = true;
                break;
        }
        return Unit.f64582a;
    }
}
