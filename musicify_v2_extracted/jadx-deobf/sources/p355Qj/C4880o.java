package p355Qj;

import bi.C10076o;
import com.apple.android.music.profiles.C14089f0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.AbstractC7014v;
import p438V0.C6972S;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Qj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4880o implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f16341b;

    public /* synthetic */ C4880o(long j10, int i10) {
        this.f16340a = i10;
        switch (i10) {
            case 1:
                float f10 = C14089f0.f49016a;
                this.f16341b = j10;
                break;
            default:
                this.f16341b = j10;
                break;
        }
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f16340a) {
            case 0:
                return Long.valueOf(this.f16341b);
            default:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                List listM14390t = C10076o.m14390t(new C7017y(this.f16341b), new C7017y(C7017y.f23611h));
                float f10 = C14089f0.f49021f;
                C6972S c6972sM9464g = AbstractC7014v.a.m9464g(listM14390t, 0.0f, drawWithContent.mo6312A1(f10), 10);
                long jMo10050c = drawWithContent.mo10050c();
                float fMo6312A1 = drawWithContent.mo6312A1(f10);
                InterfaceC7568e.m10037J1(drawWithContent, c6972sM9464g, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo10050c >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fMo6312A1))), 0.0f, null, null, 0, 122);
                return Unit.f64582a;
        }
    }
}
