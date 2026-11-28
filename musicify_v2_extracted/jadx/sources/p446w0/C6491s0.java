package p446w0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6491s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f79711a = new h(-91331245, a.f79712a, false);

    /* JADX INFO: renamed from: w0.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79712a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (!interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }
}
