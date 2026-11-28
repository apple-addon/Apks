package Ta;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21246c;

    public /* synthetic */ W(int i10, int i11, Object obj) {
        this.f21244a = i11;
        this.f21246c = obj;
        this.f21245b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f21244a) {
            case 0:
                X0.c onDrawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                AbstractC2383h abstractC2383h = (AbstractC2383h) this.f21246c;
                boolean z10 = abstractC2383h instanceof AbstractC2383h.a;
                int i10 = this.f21245b;
                if (z10) {
                    X0.e.J1(onDrawWithContent, ((AbstractC2383h.a) abstractC2383h).f21302a, 0L, 0L, 0.0f, null, null, i10, 62);
                } else {
                    if (!(abstractC2383h instanceof AbstractC2383h.b)) {
                        throw new p020ai.n();
                    }
                    X0.e.u1(onDrawWithContent, ((AbstractC2383h.b) abstractC2383h).f21303a, 0L, 0L, 0.0f, i10, 62);
                }
                return Unit.f62964a;
            default:
                I.X.b keyframes = (I.X.b) obj;
                kotlin.jvm.internal.l.g(keyframes, "$this$keyframes");
                com.apple.android.music.common.views.Z z11 = (com.apple.android.music.common.views.Z) this.f21246c;
                keyframes.f6689a = z11.f42545k.getMDurationMillis();
                keyframes.f6690b = z11.f42545k.getMDelayMillis().get(this.f21245b).intValue();
                keyframes.b(0, Float.valueOf(1.0f));
                keyframes.b(620, Float.valueOf(1.0f));
                keyframes.b(920, Float.valueOf(0.0f));
                return Unit.f62964a;
        }
    }
}
