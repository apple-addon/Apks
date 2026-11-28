package p567b9;

import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p389Sb.C5952S4;
import p548a9.C8462s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9902w {

    /* JADX INFO: renamed from: b9.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f36119a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f36120b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f36121c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f36122d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, InterfaceC21222a<Unit> interfaceC21222a, String str2, InterfaceC21233l<? super String, Unit> interfaceC21233l) {
            this.f36119a = str;
            this.f36120b = interfaceC21222a;
            this.f36121c = str2;
            this.f36122d = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A PreferenceCard = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(1054607670);
                String strM6520s = this.f36119a;
                if (strM6520s == null) {
                    strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.security_question_choose_hint);
                }
                interfaceC25604n2.mo31804J();
                C5952S4.m8363a(null, strM6520s, null, true, false, false, false, this.f36120b, null, null, interfaceC25604n2, 3072, 885);
                C8462s.m10970b(interfaceC25604n2, 0);
                C8462s.m10971c(this.f36121c, this.f36122d, null, null, C4303q.m6520s(interfaceC25604n2, R.string.security_question_a), C4303q.m6520s(interfaceC25604n2, R.string.security_question_a), false, 0, 0, null, null, interfaceC25604n2, 0, 0, 1996);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14183a(String str, String str2, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1095728127);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C8462s.m10969a(null, C1853i.m3073c(-1462429898, true, new a(str, interfaceC21222a, str2, interfaceC21233l), c25613qMo31819i), c25613qMo31819i, 48, 1);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9901v(str, str2, interfaceC21233l, interfaceC21222a, i10);
        }
    }
}
