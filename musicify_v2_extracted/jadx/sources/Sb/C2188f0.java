package Sb;

import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2188f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f20150a = new H0.h(1130953994, a.f20151a, false);

    /* JADX INFO: renamed from: Sb.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20151a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p446w0.S5.b(O1.q.s(interfaceC6988n2, R.string.network_error_btn_text), null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }
}
