package p242la;

import H0.h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p268mh.C5525w;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f63561a = new h(485765919, a.f63562a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r<C5525w, C5325c, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f63562a = new a();

        @Override // p308oi.r
        public final Unit invoke(C5525w c5525w, C5325c c5325c, InterfaceC6988n interfaceC6988n, Integer num) {
            int i10;
            C5525w hazeState = c5525w;
            C5325c geometry = c5325c;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(hazeState, "hazeState");
            l.g(geometry, "geometry");
            if ((iIntValue & 6) == 0) {
                i10 = (interfaceC6988n2.O(hazeState) ? 4 : 2) | iIntValue;
            } else {
                i10 = iIntValue;
            }
            if ((iIntValue & 48) == 0) {
                i10 |= interfaceC6988n2.O(geometry) ? 32 : 16;
            }
            if ((i10 & BR.forceLyricsButtonEnabled) == 146 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C5365p0.b(hazeState, geometry, interfaceC6988n2, i10 & 126);
            }
            return Unit.f62964a;
        }
    }
}
