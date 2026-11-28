package p033b9;

import H0.h;
import S.A;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p011a9.u;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f35406a = new h(-952624576, a.f35407a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35407a = new a();

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A FlowScaffold = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(FlowScaffold, "$this$FlowScaffold");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                u.a(0, null, O1.q.s(interfaceC6988n2, R.string.create_child_id_description), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
