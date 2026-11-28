package p033b9;

import E1.M;
import H0.i;
import S.A;
import S.C2062f1;
import Sb.S4;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p011a9.s;
import p308oi.l;
import p308oi.q;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: b9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3108w {

    /* JADX INFO: renamed from: b9.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f35572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f35573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f35574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f35575d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, p308oi.a<Unit> aVar, String str2, l<? super String, Unit> lVar) {
            this.f35572a = str;
            this.f35573b = aVar;
            this.f35574c = str2;
            this.f35575d = lVar;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A PreferenceCard = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(1054607670);
                String strS = this.f35572a;
                if (strS == null) {
                    strS = O1.q.s(interfaceC6988n2, R.string.security_question_choose_hint);
                }
                interfaceC6988n2.J();
                S4.a(null, strS, null, true, false, false, false, this.f35573b, null, null, interfaceC6988n2, 3072, 885);
                s.b(interfaceC6988n2, 0);
                s.c(this.f35574c, this.f35575d, null, null, O1.q.s(interfaceC6988n2, R.string.security_question_a), O1.q.s(interfaceC6988n2, R.string.security_question_a), false, 0, 0, null, null, interfaceC6988n2, 0, 0, 1996);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(String str, String str2, l<? super String, Unit> lVar, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1095728127);
        if ((((c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(lVar) ? 256 : 128) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            s.a(null, i.c(-1462429898, true, new a(str, aVar, str2, lVar), c6994qI), c6994qI, 48, 1);
            M.c(C2062f1.f(O0.i.a.f14365a, M.f(c6994qI, R.dimen.default_padding)), c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3107v(str, str2, lVar, aVar, i10);
        }
    }
}
