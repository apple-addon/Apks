package Rb;

import android.content.ContentResolver;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.figarometrics.events.ClickEvent;
import kotlin.Unit;
import p024b0.F0;
import p024b0.O1;
import p024b0.U0;
import p311p0.p0;
import p311p0.s0;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16980c;

    public /* synthetic */ F(Object obj, int i10, Object obj2) {
        this.f16978a = i10;
        this.f16979b = obj;
        this.f16980c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        C7015c c7015cM;
        long j10;
        O1 o1D;
        U0 u9;
        C7015c c7015c;
        boolean z10 = false;
        Object obj = this.f16979b;
        Object obj2 = this.f16980c;
        switch (this.f16978a) {
            case 0:
                ((ContentResolver) obj).unregisterContentObserver((G.a) obj2);
                return Unit.f62964a;
            case 1:
                if (((AbstractC2922u.b) ((InterfaceC7000t0) obj2).getValue()).a(AbstractC2922u.b.STARTED) && ((Boolean) ((p308oi.a) obj).invoke()).booleanValue()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 2:
                ((p308oi.a) obj).invoke();
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            case 3:
                ((p308oi.a) obj).invoke();
                com.apple.android.music.metrics.c.h((N8.q) obj2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GenresFilter", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
            default:
                long j11 = ((O1.l) ((InterfaceC7000t0) obj2).getValue()).f14406a;
                p0 p0Var = (p0) obj;
                U0.c cVarI = p0Var.i();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (cVarI != null && (c7015cM = p0Var.m()) != null && c7015cM.f86347b.length() != 0) {
                    F0 f10 = (F0) p0Var.f67675s.getValue();
                    int i10 = f10 == null ? -1 : s0.c.f67698a[f10.ordinal()];
                    if (i10 != -1) {
                        if (i10 == 1 || i10 == 2) {
                            long j12 = p0Var.n().f3072b;
                            int i11 = W.f86328c;
                            j10 = j12 >> 32;
                        } else {
                            if (i10 != 3) {
                                throw new p020ai.n();
                            }
                            long j13 = p0Var.n().f3072b;
                            int i12 = W.f86328c;
                            j10 = j13 & 4294967295L;
                        }
                        int i13 = (int) j10;
                        U0 u10 = p0Var.f67661d;
                        if (u10 != null && (o1D = u10.d()) != null && (u9 = p0Var.f67661d) != null && (c7015c = u9.f34390a.f34566a) != null) {
                            int iH = p425ui.j.h(p0Var.f67659b.b(i13), 0, c7015c.f86347b.length());
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (o1D.d(cVarI.f21743a) >> 32));
                            Q q2 = o1D.f34333a;
                            C7030s c7030s = q2.f86314b;
                            int iD = c7030s.d(iH);
                            float f11 = q2.f(iD);
                            float fG = q2.g(iD);
                            float fG2 = p425ui.j.g(fIntBitsToFloat, Math.min(f11, fG), Math.max(f11, fG));
                            if (O1.l.b(j11, 0L) || Math.abs(fIntBitsToFloat - fG2) <= ((int) (j11 >> 32)) / 2) {
                                float f12 = c7030s.f(iD);
                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fG2)) << 32) | (((long) Float.floatToRawIntBits(((c7030s.b(iD) - f12) / 2) + f12)) & 4294967295L);
                            }
                        }
                    }
                }
                return new U0.c(jFloatToRawIntBits);
        }
    }
}
