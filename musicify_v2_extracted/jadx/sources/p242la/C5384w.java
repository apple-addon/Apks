package p242la;

import V0.C2558y;
import X0.e;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.l;
import p506z0.D1;

/* JADX INFO: renamed from: la.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5384w implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1 f64207b;

    public /* synthetic */ C5384w(D1 d10, int i10) {
        this.f64206a = i10;
        this.f64207b = d10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f64206a) {
            case 0:
                e drawBehind = (e) obj;
                kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                float fFloatValue = ((Number) this.f64207b.getValue()).floatValue();
                if (fFloatValue > 0.0f) {
                    e.u1(drawBehind, C2558y.f23304b, 0L, 0L, fFloatValue, 0, BR.drawableResId);
                }
                break;
            default:
                e drawBehind2 = (e) obj;
                kotlin.jvm.internal.l.g(drawBehind2, "$this$drawBehind");
                float fFloatValue2 = ((Number) this.f64207b.getValue()).floatValue();
                if (fFloatValue2 > 0.0f) {
                    e.u1(drawBehind2, C2558y.f23304b, 0L, 0L, fFloatValue2, 0, BR.drawableResId);
                }
                break;
        }
        return Unit.f62964a;
    }
}
