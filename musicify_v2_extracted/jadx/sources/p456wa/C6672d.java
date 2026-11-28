package p456wa;

import H0.h;
import O0.i;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: wa.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6672d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f82053a = new h(1377067094, a.f82054a, false);

    /* JADX INFO: renamed from: wa.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<i, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f82054a = new a();

        @Override // p308oi.q
        public final Unit invoke(i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            i modifier = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(modifier, "modifier");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                H0.a(modifier, interfaceC6988n2, iIntValue & 14);
            }
            return Unit.f62964a;
        }
    }
}
