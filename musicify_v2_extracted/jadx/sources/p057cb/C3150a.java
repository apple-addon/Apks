package p057cb;

import H0.h;
import O1.q;
import com.apple.android.music.R;
import kotlin.Unit;
import p014ac.g;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3150a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f36889a = new h(1578188229, C0449a.f36890a, false);

    /* JADX INFO: renamed from: cb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0449a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0449a f36890a = new C0449a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                g.a(null, q.s(interfaceC6988n2, R.string.select_image_dialog_name), null, 0L, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }
}
