package p300oa;

import H0.i;
import Rb.n;
import U.InterfaceC2404d;
import Zb.g;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorialElement f67235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f67236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f67237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f67238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f67239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f67240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f67241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f67242h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f67243j;

    public w(EditorialElement editorialElement, g gVar, g gVar2, Integer num, MediaEntity mediaEntity, List list, q qVar, q qVar2, q qVar3) {
        this.f67235a = editorialElement;
        this.f67236b = gVar;
        this.f67237c = gVar2;
        this.f67238d = num;
        this.f67239e = mediaEntity;
        this.f67240f = list;
        this.f67241g = qVar;
        this.f67242h = qVar2;
        this.f67243j = qVar3;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        String[] resourceTypes;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            EditorialElement editorialElement = this.f67235a;
            Attributes attributes = editorialElement.getAttributes();
            F.a(n.f17013h.b(((attributes == null || (resourceTypes = attributes.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1 ? this.f67236b : this.f67237c), i.c(1904830177, true, new v(editorialElement, this.f67238d, this.f67239e, this.f67240f, this.f67241g, this.f67242h, this.f67243j), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
