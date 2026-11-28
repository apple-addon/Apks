package la;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p135G5.C1550f;
import p282N8.C3932d;
import p361R4.C5012i;
import p368Rb.C5046A;
import p408Ta.C6392V;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20194T implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65368b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f65369c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Relationship f65370d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5046A f65371e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20704w f65372f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C20227d f65373g;

    public C20194T(C3932d c3932d, int i10, String str, Relationship relationship, C5046A c5046a, C20704w c20704w, C20227d c20227d) {
        this.f65367a = c3932d;
        this.f65368b = i10;
        this.f65369c = str;
        this.f65370d = relationship;
        this.f65371e = c5046a;
        this.f65372f = c20704w;
        this.f65373g = c20227d;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            StringBuilder sb2 = new StringBuilder("featured/FEATURED_CONTENT#");
            int i10 = this.f65368b;
            sb2.append(i10);
            C20162I.m26687f(this.f65367a, sb2.toString(), this.f65368b, this.f65369c, interfaceC25604n2, 0);
            interfaceC25604n2.mo31810P(-672020445);
            boolean zMo31809O = interfaceC25604n2.mo31809O(this.f65370d) | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31809O(this.f65369c);
            C5046A c5046a = this.f65371e;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(c5046a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                C20227d c20227d = this.f65373g;
                String str = this.f65369c;
                C20191S c20191s = new C20191S(c20227d, str, i10);
                Relationship relationship = this.f65370d;
                C20176M1 c20176m1 = new C20176M1(relationship, str, c5046a, c20191s, new C6392V(c20227d, i10, relationship), new C5012i(c20227d, 11), new C1550f(c20227d, 9));
                interfaceC25604n2.mo31830t(c20176m1);
                objMo31795A = c20176m1;
            }
            interfaceC25604n2.mo31804J();
            C20143B1.m26669a((C20176M1) objMo31795A, this.f65372f, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
