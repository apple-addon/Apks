package com.apple.android.music.replayinapp;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p282N8.InterfaceC3945q;
import p368Rb.C5068n;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C23952M3;
import p920w0.C24179r;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14510d implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC14526s.d f49868a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f49869b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f49870c;

    /* JADX WARN: Multi-variable type inference failed */
    public C14510d(InterfaceC14526s.d dVar, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC25623t0<Boolean> interfaceC25623t0) {
        this.f49868a = dVar;
        this.f49869b = interfaceC21233l;
        this.f49870c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A DropdownMenu = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(DropdownMenu, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final InterfaceC3945q interfaceC3945q = (InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i);
            for (final MediaEntity mediaEntity : this.f49868a.f49909a) {
                C1852h c1852hM3073c = C1853i.m3073c(2136283387, true, new C23952M3(mediaEntity, 1), interfaceC25604n2);
                interfaceC25604n2.mo31810P(-333247974);
                boolean zMo31797C = interfaceC25604n2.mo31797C(mediaEntity);
                final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l = this.f49869b;
                boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(interfaceC3945q);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f49870c;
                    objMo31795A = new InterfaceC21222a() { // from class: wa.O
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            MediaEntity mediaEntity2 = mediaEntity;
                            Attributes attributes = mediaEntity2.getAttributes();
                            Object year = null;
                            String period = attributes != null ? attributes.getPeriod() : null;
                            if (C19981l.m26521c(period, "year")) {
                                Attributes attributes2 = mediaEntity2.getAttributes();
                                if (attributes2 != null) {
                                    year = attributes2.getYear();
                                }
                            } else if (C19981l.m26521c(period, "all-time")) {
                                year = "all-time";
                            }
                            interfaceC21233l.invoke(mediaEntity2);
                            interfaceC25623t0.setValue(Boolean.FALSE);
                            if (year != null) {
                                C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, year.toString(), null, null, null, null, null, null, 1008);
                            }
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C24179r.m30430b(c1852hM3073c, (InterfaceC21222a) objMo31795A, null, null, false, null, null, interfaceC25604n2, 6, 508);
            }
        }
        return Unit.f64582a;
    }
}
