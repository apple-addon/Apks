package p446w0;

import O0.i;
import O1.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import p042bi.y;
import p252m1.AbstractC5433a;
import p252m1.C5461o;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Q0;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p308oi.l;
import p347qi.a;

/* JADX INFO: renamed from: w0.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6452m2 extends i.c implements InterfaceC5565h, B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public LinkedHashMap f79394L;

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        float f10 = ((f) C5567i.a(this, W1.f78710c)).f14397a;
        float f11 = 0;
        if (f10 < f11) {
            f10 = f11;
        }
        final y0 y0VarZ = z10.z(j10);
        boolean z11 = this.f14366H && !Float.isNaN(f10) && f.a(f10, f11) > 0;
        int iX0 = !Float.isNaN(f10) ? interfaceC5440d0.x0(f10) : 0;
        final int iMax = z11 ? Math.max(y0VarZ.f65019a, iX0) : y0VarZ.f65019a;
        final int iMax2 = z11 ? Math.max(y0VarZ.f65020b, iX0) : y0VarZ.f65020b;
        if (z11) {
            LinkedHashMap linkedHashMap = this.f79394L;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.f79394L = linkedHashMap;
            }
            Q0 q2 = W1.f78709b;
            int iRound = Math.round((iX0 - y0VarZ.f65019a) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(q2, Integer.valueOf(iRound));
            C5461o c5461o = W1.f78708a;
            int iRound2 = Math.round((iX0 - y0VarZ.f65020b) / 2.0f);
            linkedHashMap.put(c5461o, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map<AbstractC5433a, Integer> map = this.f79394L;
        if (map == null) {
            map = y.f36259a;
        }
        return interfaceC5440d0.G0(iMax, iMax2, map, new l() { // from class: w0.l2
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                y0 y0Var = y0VarZ;
                ((y0.a) obj).h(y0Var, a.b((iMax - y0Var.f65019a) / 2.0f), a.b((iMax2 - y0Var.f65020b) / 2.0f), 0.0f);
                return Unit.f62964a;
            }
        });
    }
}
