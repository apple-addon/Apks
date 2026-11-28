package p033b9;

import H0.h;
import O1.q;
import com.apple.android.music.R;
import kotlin.Unit;
import p011a9.u;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f35402a = new h(-982247325, a.f35403a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35403a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                u.a(0, null, q.s(interfaceC6988n2, R.string.create_id_get_birthday_description), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
