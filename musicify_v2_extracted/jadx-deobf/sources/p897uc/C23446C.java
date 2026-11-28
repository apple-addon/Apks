package p897uc;

import android.graphics.Bitmap;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.InterfaceC18651k;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23446C implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78292a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78293b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78294c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f78295d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f78296e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f78297f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C7900e f78298g;

    public C23446C(Bitmap bitmap, int i10, String str, String str2, String str3, boolean z10, C7900e c7900e) {
        float f10 = C21181b.f69006a;
        this.f78292a = bitmap;
        this.f78293b = i10;
        this.f78294c = str;
        this.f78295d = str2;
        this.f78296e = str3;
        this.f78297f = z10;
        this.f78298g = c7900e;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        float f10 = C21181b.f69006a;
        C18646f.m24781a(null, null, C1853i.m3073c(1244700594, true, new C23444A(this.f78292a, this.f78293b, this.f78294c), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 3);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C18639D.m24776a(C18637B.m24771d(aVar, 4), interfaceC25604n2, 0);
        C18650j.m24782a(C18637B.m24774g(aVar), 2, 0, C1853i.m3073c(-1535817062, true, new C23445B(this.f78295d, this.f78296e, this.f78297f, this.f78298g), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        return Unit.f64582a;
    }
}
