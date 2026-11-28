package p795oa;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio3.C14298f;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C5883I4;
import p466W8.EnumC7426c;
import p477X.C7555r;
import p568bc.C9927l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: oa.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21166v implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EditorialElement f68903a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Integer f68904b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f68905c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<MediaEntity> f68906d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21161q f68907e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f68908f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f68909g;

    public C21166v(EditorialElement editorialElement, Integer num, MediaEntity mediaEntity, List list, C21161q c21161q, InterfaceC21238q interfaceC21238q, InterfaceC21238q interfaceC21238q2) {
        this.f68903a = editorialElement;
        this.f68904b = num;
        this.f68905c = mediaEntity;
        this.f68906d = list;
        this.f68907e = c21161q;
        this.f68908f = interfaceC21238q;
        this.f68909g = interfaceC21238q2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            EditorialElement editorialElement = this.f68903a;
            boolean zM26521c = C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
            String title = editorialElement.getTitle();
            if (title == null) {
                title = editorialElement.getEditorialTitle();
            }
            EnumC7426c enumC7426cM17713b = C14298f.m17713b(this.f68904b, editorialElement.getDisplayStyle(), 0);
            int i10 = C19981l.m26521c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) ? 3 : 1;
            String id2 = this.f68905c.getId();
            interfaceC25604n2.mo31810P(-1934458932);
            boolean zMo31797C = interfaceC25604n2.mo31797C(editorialElement);
            InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f68908f;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC21238q);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C7555r(interfaceC21238q, editorialElement, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1934438443);
            InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q3 = this.f68909g;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21238q3);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C21165u(interfaceC21238q3, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C5883I4.m8336a(null, title, null, this.f68906d, enumC7426cM17713b, i10, zM26521c, false, false, id2, null, this.f68907e, interfaceC21238q2, (InterfaceC21237p) objMo31795A2, zM26521c, interfaceC25604n2, 0, 0, 2829);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
