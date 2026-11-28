package com.apple.android.music.profiles;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p418U.InterfaceC6518d;
import p529Zb.InterfaceC8260g;
import p803oi.InterfaceC21239r;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14067P implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC14074W.d f48950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8260g f48951b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8260g f48952c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C14042D f48953d;

    public C14067P(AbstractC14074W.d dVar, InterfaceC8260g interfaceC8260g, InterfaceC8260g interfaceC8260g2, C14042D c14042d) {
        this.f48950a = dVar;
        this.f48951b = interfaceC8260g;
        this.f48952c = interfaceC8260g2;
        this.f48953d = c14042d;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AbstractC14074W.d dVar = this.f48950a;
            C14107o0 c14107o0 = dVar.f48971d.get(iIntValue);
            interfaceC25604n2.mo31810P(257671858);
            String strM6520s = C19981l.m26521c(c14107o0.f49099a, "playlists") ? C4303q.m6520s(interfaceC25604n2, R.string.playlists) : c14107o0.f49100b;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(257677680);
            boolean z10 = c14107o0.f49112n;
            boolean zMo31813c = interfaceC25604n2.mo31813c(z10);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = Boolean.valueOf(z10);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            boolean zBooleanValue = ((Boolean) objMo31795A).booleanValue();
            interfaceC25604n2.mo31804J();
            C25520F.m31681a(C5068n.f17229h.mo31680b(zBooleanValue ? this.f48951b : this.f48952c), C1853i.m3073c(1927287377, true, new C14066O(c14107o0, strM6520s, this.f48953d, dVar), interfaceC25604n2), interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
