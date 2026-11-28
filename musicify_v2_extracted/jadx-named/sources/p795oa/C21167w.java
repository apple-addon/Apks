package p795oa;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p368Rb.C5068n;
import p418U.InterfaceC6518d;
import p529Zb.InterfaceC8260g;
import p803oi.InterfaceC21238q;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: oa.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21167w implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EditorialElement f68910a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8260g f68911b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8260g f68912c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Integer f68913d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ MediaEntity f68914e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<MediaEntity> f68915f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C21161q f68916g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f68917h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f68918j;

    public C21167w(EditorialElement editorialElement, InterfaceC8260g interfaceC8260g, InterfaceC8260g interfaceC8260g2, Integer num, MediaEntity mediaEntity, List list, C21161q c21161q, InterfaceC21238q interfaceC21238q, InterfaceC21238q interfaceC21238q2) {
        this.f68910a = editorialElement;
        this.f68911b = interfaceC8260g;
        this.f68912c = interfaceC8260g2;
        this.f68913d = num;
        this.f68914e = mediaEntity;
        this.f68915f = list;
        this.f68916g = c21161q;
        this.f68917h = interfaceC21238q;
        this.f68918j = interfaceC21238q2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        String[] resourceTypes;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            EditorialElement editorialElement = this.f68910a;
            Attributes attributes = editorialElement.getAttributes();
            C25520F.m31681a(C5068n.f17229h.mo31680b(((attributes == null || (resourceTypes = attributes.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1 ? this.f68911b : this.f68912c), C1853i.m3073c(1904830177, true, new C21166v(editorialElement, this.f68913d, this.f68914e, this.f68915f, this.f68916g, this.f68917h, this.f68918j), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
