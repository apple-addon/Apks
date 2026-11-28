package p817pc;

import android.text.SpannableString;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import mc.InterfaceC20626a;
import p151H0.C1853i;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18641a;
import p651g3.C18646f;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p743l3.C20125f;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21624z implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f70236a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f70237b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20626a f70238c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70239d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Integer f70240e;

    public C21624z(float f10, boolean z10, InterfaceC20626a interfaceC20626a, float f11, Integer num) {
        this.f70236a = f10;
        this.f70237b = z10;
        this.f70238c = interfaceC20626a;
        this.f70239d = f11;
        this.f70240e = num;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006c A[PHI: r9
      0x006c: PHI (r9v11 java.lang.String) = (r9v9 java.lang.String), (r9v14 java.lang.String), (r9v15 java.lang.String) binds: [B:16:0x007a, B:13:0x0072, B:9:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        String title;
        String str;
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        float f10 = this.f70236a;
        InterfaceC7616s interfaceC7616sM24772e = C18637B.m24772e(aVar, f10);
        C18641a c18641a = C18641a.f60106h;
        InterfaceC20626a interfaceC20626a = this.f70238c;
        C18646f.m24781a(interfaceC7616sM24772e, c18641a, C1853i.m3073c(-1261189320, true, new C21623y(f10, interfaceC20626a, this.f70240e), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 0);
        if (this.f70237b) {
            C18639D.m24776a(C18637B.m24771d(aVar, C21181b.f69028v), interfaceC25604n2, 0);
            C20125f c20125fM27876a = C21182c.m27876a(C21182c.f69038f, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59404t, interfaceC25604n2, 0);
            if (interfaceC20626a.isExplicit()) {
                C20618O c20618o = C20618O.f66915a;
                String title2 = interfaceC20626a.getTitle();
                c20618o.getClass();
                SpannableString spannableStringM27173b = C20618O.m27173b(title2);
                if ((spannableStringM27173b == null || (title = spannableStringM27173b.toString()) == null) && (title = interfaceC20626a.getTitle()) == null) {
                    str = "";
                } else {
                    str = title;
                }
            } else {
                title = interfaceC20626a.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
            }
            C20124e.m26664a(str, C18637B.m24774g(C18637B.m24770c(aVar)), c20125fM27876a, ((double) this.f70239d) > 1.5d ? 3 : 2, interfaceC25604n2, 0, 0);
        }
        return Unit.f64582a;
    }
}
