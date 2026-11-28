package p408Ta;

import ai.C8537n;
import com.apple.android.music.common.views.C12120Z;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2086X;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ta.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6393W implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21510b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21511c;

    public /* synthetic */ C6393W(int i10, int i11, Object obj) {
        this.f21509a = i11;
        this.f21511c = obj;
        this.f21510b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f21509a) {
            case 0:
                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                AbstractC6411h abstractC6411h = (AbstractC6411h) this.f21511c;
                boolean z10 = abstractC6411h instanceof AbstractC6411h.a;
                int i10 = this.f21510b;
                if (z10) {
                    InterfaceC7568e.m10037J1(onDrawWithContent, ((AbstractC6411h.a) abstractC6411h).f21567a, 0L, 0L, 0.0f, null, null, i10, 62);
                } else {
                    if (!(abstractC6411h instanceof AbstractC6411h.b)) {
                        throw new C8537n();
                    }
                    InterfaceC7568e.m10047u1(onDrawWithContent, ((AbstractC6411h.b) abstractC6411h).f21568a, 0L, 0L, 0.0f, i10, 62);
                }
                return Unit.f64582a;
            default:
                C2086X.b keyframes = (C2086X.b) obj;
                C19981l.m26525g(keyframes, "$this$keyframes");
                C12120Z c12120z = (C12120Z) this.f21511c;
                keyframes.f6754a = c12120z.f43749k.getMDurationMillis();
                keyframes.f6755b = c12120z.f43749k.getMDelayMillis().get(this.f21510b).intValue();
                keyframes.m3473b(0, Float.valueOf(1.0f));
                keyframes.m3473b(620, Float.valueOf(1.0f));
                keyframes.m3473b(920, Float.valueOf(0.0f));
                return Unit.f64582a;
        }
    }
}
