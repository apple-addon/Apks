package p281nc;

import E1.M;
import H0.h;
import O0.i;
import S.C2062f1;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f65852a = new h(1731407782, a.f65853a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65853a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                M.c(C2062f1.f(i.a.f14365a, M.f(interfaceC6988n2, R.dimen.default_padding)), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
