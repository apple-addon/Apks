package p032Ba;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p438V0.C6955A;
import p438V0.C6956B;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ba.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0318h0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0326l0 f1114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f1115b;

    public /* synthetic */ C0318h0(C0326l0 c0326l0, long j10) {
        this.f1114a = c0326l0;
        this.f1115b = j10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
        C19981l.m26525g(drawBehind, "$this$drawBehind");
        C0326l0 c0326l0 = this.f1114a;
        long jM9469b = C7017y.m9469b(C1255m.m2189c(c0326l0.f1144b.invoke().intValue()), c0326l0.f1143a ? C0322j0.f1127c : C0322j0.f1126b);
        float[] fArrM9329a = C6955A.m9329a();
        C6955A.m9330b(2.2f, fArrM9329a);
        InterfaceC7568e.m10043f0(drawBehind, jM9469b, 0L, 0L, this.f1115b, null, new C6956B(fArrM9329a), C13449BR.horizontalPadding);
        return Unit.f64582a;
    }
}
