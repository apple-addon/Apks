package p817pc;

import android.text.SpannableString;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import mc.InterfaceC20626a;
import p480X2.C7607j;
import p632f3.AbstractC18383a;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21617s implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC20626a f70218a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f70219b;

    public C21617s(float f10, InterfaceC20626a interfaceC20626a) {
        this.f70218a = interfaceC20626a;
        this.f70219b = f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r8
      0x0039: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String) binds: [B:15:0x003f, B:11:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        String title;
        String str;
        String string;
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        InterfaceC20626a interfaceC20626a = this.f70218a;
        if (interfaceC20626a.isExplicit()) {
            C20618O c20618o = C20618O.f66915a;
            String title2 = interfaceC20626a.getTitle();
            c20618o.getClass();
            SpannableString spannableStringM27173b = C20618O.m27173b(title2);
            if (spannableStringM27173b == null || (string = spannableStringM27173b.toString()) == null) {
                title = interfaceC20626a.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
            } else {
                str = string;
            }
        } else {
            title = interfaceC20626a.getTitle();
            if (title == null) {
                str = "";
            } else {
                str = title;
            }
        }
        C20124e.m26664a(str, null, C21182c.m27876a(C21182c.f69035c, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59404t, interfaceC25604n2, 4), ((double) this.f70219b) < 1.5d ? 2 : 1, interfaceC25604n2, 0, 2);
        return Unit.f64582a;
    }
}
