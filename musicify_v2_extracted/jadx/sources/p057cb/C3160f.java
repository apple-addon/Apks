package p057cb;

import H0.h;
import com.apple.android.music.R;
import kotlin.Unit;
import p308oi.p;
import p411u1.c;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3160f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f36979a = new h(-40917671, a.f36980a, false);

    /* JADX INFO: renamed from: cb.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36980a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.b(c.a(R.drawable.actionitem_close, interfaceC6988n2, 6), null, null, p411u1.a.a(interfaceC6988n2, R.color.color_primary), interfaceC6988n2, 56, 4);
            }
            return Unit.f62964a;
        }
    }
}
