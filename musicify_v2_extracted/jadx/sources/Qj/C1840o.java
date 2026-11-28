package Qj;

import V0.AbstractC2555v;
import V0.C2558y;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: Qj.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1840o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16142b;

    public /* synthetic */ C1840o(long j10, int i10) {
        this.f16141a = i10;
        switch (i10) {
            case 1:
                float f10 = com.apple.android.music.profiles.f0.f47728a;
                this.f16142b = j10;
                break;
            default:
                this.f16142b = j10;
                break;
        }
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f16141a) {
            case 0:
                return Long.valueOf(this.f16142b);
            default:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                List listT = p042bi.o.t(new C2558y(this.f16142b), new C2558y(C2558y.f23310h));
                float f10 = com.apple.android.music.profiles.f0.f47733f;
                V0.S sG = AbstractC2555v.a.g(listT, 0.0f, drawWithContent.A1(f10), 10);
                long jC = drawWithContent.c();
                float fA1 = drawWithContent.A1(f10);
                X0.e.J1(drawWithContent, sG, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jC >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fA1))), 0.0f, null, null, 0, 122);
                return Unit.f62964a;
        }
    }
}
