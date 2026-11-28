package p817pc;

import android.content.Context;
import android.text.SpannableString;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import mc.InterfaceC20626a;
import p149Gj.C1708A;
import p480X2.C7607j;
import p632f3.AbstractC18383a;
import p651g3.InterfaceC18651k;
import p743l3.C20124e;
import p743l3.C20125f;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21581L implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f70074a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC20626a f70075b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f70076c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f70077d;

    public C21581L(String str, InterfaceC20626a interfaceC20626a, String str2, float f10) {
        this.f70074a = str;
        this.f70075b = interfaceC20626a;
        this.f70076c = str2;
        this.f70077d = f10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b A[PHI: r11
      0x007b: PHI (r11v13 java.lang.String) = (r11v12 java.lang.String), (r11v18 java.lang.String) binds: [B:21:0x0081, B:17:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        String title;
        String string;
        String str;
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        interfaceC25604n2.mo31810P(1598820952);
        if (((Context) interfaceC25604n2.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale <= 1.2d && (str = this.f70074a) != null) {
            C20124e.m26664a(str, null, C21182c.m27876a(C21182c.f69040h, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59389e, interfaceC25604n2, 4), 1, interfaceC25604n2, 3072, 2);
        }
        interfaceC25604n2.mo31804J();
        InterfaceC20626a interfaceC20626a = this.f70075b;
        String str2 = "";
        if (interfaceC20626a.isExplicit()) {
            C20618O c20618o = C20618O.f66915a;
            String title2 = interfaceC20626a.getTitle();
            c20618o.getClass();
            SpannableString spannableStringM27173b = C20618O.m27173b(title2);
            if (spannableStringM27173b == null || (string = spannableStringM27173b.toString()) == null) {
                title = interfaceC20626a.getTitle();
                if (title != null) {
                    str2 = title;
                }
            } else {
                str2 = string;
            }
        } else {
            title = interfaceC20626a.getTitle();
            if (title != null) {
                str2 = title;
            }
        }
        C20125f c20125f = C21182c.f69035c;
        C25519E1 c25519e1 = C7607j.f25865e;
        C20125f c20125fM27876a = C21182c.m27876a(c20125f, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59404t, interfaceC25604n2, 4);
        float f10 = this.f70077d;
        String str3 = this.f70076c;
        C20124e.m26664a(str2, null, c20125fM27876a, ((str3 == null || C1708A.m2860Q(str3)) && ((double) f10) < 1.5d) ? 2 : 1, interfaceC25604n2, 0, 2);
        if (str3 != null && !C1708A.m2860Q(str3) && f10 < 1.5d) {
            C20124e.m26664a(this.f70076c, null, C21182c.m27876a(C21182c.f69036d, ((AbstractC18383a) interfaceC25604n2.mo31835y(c25519e1)).f59389e, interfaceC25604n2, 4), 1, interfaceC25604n2, 3072, 2);
        }
        return Unit.f64582a;
    }
}
