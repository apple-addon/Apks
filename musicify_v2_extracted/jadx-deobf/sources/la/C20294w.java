package la;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: la.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20294w implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25516D1 f65846b;

    public /* synthetic */ C20294w(InterfaceC25516D1 interfaceC25516D1, int i10) {
        this.f65845a = i10;
        this.f65846b = interfaceC25516D1;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f65845a) {
            case 0:
                InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(drawBehind, "$this$drawBehind");
                float fFloatValue = ((Number) this.f65846b.getValue()).floatValue();
                if (fFloatValue > 0.0f) {
                    InterfaceC7568e.m10047u1(drawBehind, C7017y.f23605b, 0L, 0L, fFloatValue, 0, C13449BR.drawableResId);
                }
                break;
            default:
                InterfaceC7568e drawBehind2 = (InterfaceC7568e) obj;
                C19981l.m26525g(drawBehind2, "$this$drawBehind");
                float fFloatValue2 = ((Number) this.f65846b.getValue()).floatValue();
                if (fFloatValue2 > 0.0f) {
                    InterfaceC7568e.m10047u1(drawBehind2, C7017y.f23605b, 0L, 0L, fFloatValue2, 0, C13449BR.drawableResId);
                }
                break;
        }
        return Unit.f64582a;
    }
}
