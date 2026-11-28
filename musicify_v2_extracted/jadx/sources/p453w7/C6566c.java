package p453w7;

import H0.h;
import Rb.n;
import V0.C2558y;
import Xb.f;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.p;
import p308oi.q;
import p411u1.c;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6566c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f80464a = new h(-1452080251, a.f80467a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f80465b = new h(-10872757, b.f80468a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f80466c = new h(-1053150300, C0866c.f80469a, false);

    /* JADX INFO: renamed from: w7.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80467a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.b(c.a(R.drawable.actionitem_check, interfaceC6988n2, 6), null, null, C2558y.f23307e, interfaceC6988n2, 3128, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w7.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f80468a = new b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.b(c.a(R.drawable.actionitem_delete, interfaceC6988n2, 6), null, null, C2558y.f23307e, interfaceC6988n2, 3128, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0866c implements q<String, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0866c f80469a = new C0866c();

        @Override // p308oi.q
        public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
            String subtitle = str;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(subtitle, "subtitle");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(subtitle) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                long j10 = ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35615B;
                p140g8.a aVarA = p140g8.a.a(((g) interfaceC6988n2.y(n.f17010e)).w, 0L, 0L, 31);
                aVarA.f58666d = O1.q.p(4294967296L, O1.p.c(aVarA.f58666d) - 2);
                f.a(null, subtitle, aVarA.d(interfaceC6988n2), 1, 0, j10, 0L, 0L, false, false, null, interfaceC6988n2, ((iIntValue << 3) & 112) | 3072, 2001);
            }
            return Unit.f62964a;
        }
    }
}
