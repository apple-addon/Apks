package Ba;

import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f1132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1133b;

    public /* synthetic */ h0(l0 l0Var, long j10) {
        this.f1132a = l0Var;
        this.f1133b = j10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        X0.e drawBehind = (X0.e) obj;
        kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
        l0 l0Var = this.f1132a;
        long jB = C2558y.b(F3.m.c(l0Var.f1162b.invoke().intValue()), l0Var.f1161a ? j0.f1145c : j0.f1144b);
        float[] fArrA = V0.A.a();
        V0.A.b(2.2f, fArrA);
        X0.e.f0(drawBehind, jB, 0L, 0L, this.f1133b, null, new V0.B(fArrA), BR.horizontalPadding);
        return Unit.f62964a;
    }
}
