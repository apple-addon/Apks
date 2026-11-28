package Sb;

import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p252m1.C5435b;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V5 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f19902a;

    public V5(long j10) {
        this.f19902a = j10;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 Layout, List<? extends p252m1.Z> measurables, long j10) {
        kotlin.jvm.internal.l.g(Layout, "$this$Layout");
        kotlin.jvm.internal.l.g(measurables, "measurables");
        final int i10 = 0;
        final p252m1.y0 y0VarZ = measurables.get(0).z(j10);
        final p252m1.y0 y0VarZ2 = measurables.get(1).z(j10);
        int iH = y0VarZ.h(C5435b.f64952b);
        int iH2 = y0VarZ2.h(C5435b.f64951a);
        boolean z10 = (iH == Integer.MIN_VALUE || iH2 == Integer.MIN_VALUE) ? false : true;
        long j11 = this.f19902a;
        boolean z11 = O1.p.d(j11) && O1.p.c(j11) > 0.0f;
        if (z10 && z11) {
            int iB = (p347qi.a.b(Layout.H0(j11)) + iH) - iH2;
            if (iB >= 0) {
                i10 = iB;
            }
        } else {
            i10 = y0VarZ.f65020b;
        }
        int iMax = Math.max(y0VarZ.f65019a, y0VarZ2.f65019a);
        int iMax2 = Math.max(y0VarZ.f65020b, y0VarZ2.f65020b + i10);
        C5461o c5461o = ExtensionsKt.f51081a;
        int iH3 = y0VarZ.h(c5461o);
        return Layout.G0(iMax, iMax2, iH3 == Integer.MIN_VALUE ? p042bi.y.f36259a : p042bi.G.o(new Pair(c5461o, Integer.valueOf(iH3))), new p308oi.l() { // from class: Sb.U5
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                m1.y0.a layout = (m1.y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                layout.h(y0VarZ, 0, 0, 0.0f);
                layout.h(y0VarZ2, 0, i10, 0.0f);
                return Unit.f62964a;
            }
        });
    }
}
