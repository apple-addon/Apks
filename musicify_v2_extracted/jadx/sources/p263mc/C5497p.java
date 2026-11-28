package p263mc;

import Ba.C;
import H0.h;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: mc.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5497p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f65406a = new h(1810697086, a.f65407a, false);

    /* JADX INFO: renamed from: mc.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65407a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.d(O1.q.s(interfaceC6988n2, R.string.appwidget_config_recommendations_title), 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }
}
