package p300oa;

import E1.M;
import O0.i;
import Rb.n;
import S.C2062f1;
import Sb.I4;
import W8.c;
import X.r;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio3.f;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorialElement f67228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f67229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f67230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f67231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f67232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f67233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f67234g;

    public v(EditorialElement editorialElement, Integer num, MediaEntity mediaEntity, List list, q qVar, q qVar2, q qVar3) {
        this.f67228a = editorialElement;
        this.f67229b = num;
        this.f67230c = mediaEntity;
        this.f67231d = list;
        this.f67232e = qVar;
        this.f67233f = qVar2;
        this.f67234g = qVar3;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            EditorialElement editorialElement = this.f67228a;
            boolean zC = l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED);
            String title = editorialElement.getTitle();
            if (title == null) {
                title = editorialElement.getEditorialTitle();
            }
            c cVarB = f.b(this.f67229b, editorialElement.getDisplayStyle(), 0);
            int i10 = l.c(editorialElement.getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED) ? 3 : 1;
            String id2 = this.f67230c.getId();
            interfaceC6988n2.P(-1934458932);
            boolean zC2 = interfaceC6988n2.C(editorialElement);
            q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.f67233f;
            boolean zO = zC2 | interfaceC6988n2.O(qVar);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new r(qVar, editorialElement, 1);
                interfaceC6988n2.t(objA);
            }
            q qVar2 = (q) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1934438443);
            q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar3 = this.f67234g;
            boolean zO2 = interfaceC6988n2.O(qVar3);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new u(qVar3, 0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            I4.a(null, title, null, this.f67231d, cVarB, i10, zC, false, false, id2, null, this.f67232e, qVar2, (p) objA2, zC, interfaceC6988n2, 0, 0, 2829);
            M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
