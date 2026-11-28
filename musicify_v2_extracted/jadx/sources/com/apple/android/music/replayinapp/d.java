package com.apple.android.music.replayinapp;

import S.A;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.c;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p446w0.M3;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s.d f48510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f48511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f48512c;

    /* JADX WARN: Multi-variable type inference failed */
    public d(s.d dVar, p308oi.l<? super MediaEntity, Unit> lVar, InterfaceC7000t0<Boolean> interfaceC7000t0) {
        this.f48510a = dVar;
        this.f48511b = lVar;
        this.f48512c = interfaceC7000t0;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A DropdownMenu = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(DropdownMenu, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final N8.q qVar = (N8.q) interfaceC6988n2.y(Rb.n.f17014i);
            for (final MediaEntity mediaEntity : this.f48510a.f48551a) {
                H0.h hVarC = H0.i.c(2136283387, true, new M3(mediaEntity, 1), interfaceC6988n2);
                interfaceC6988n2.P(-333247974);
                boolean zC = interfaceC6988n2.C(mediaEntity);
                final p308oi.l<MediaEntity, Unit> lVar = this.f48511b;
                boolean zO = zC | interfaceC6988n2.O(lVar) | interfaceC6988n2.C(qVar);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f48512c;
                    objA = new p308oi.a() { // from class: wa.O
                        @Override // p308oi.a
                        public final Object invoke() {
                            MediaEntity mediaEntity2 = mediaEntity;
                            Attributes attributes = mediaEntity2.getAttributes();
                            Object year = null;
                            String period = attributes != null ? attributes.getPeriod() : null;
                            if (l.c(period, "year")) {
                                Attributes attributes2 = mediaEntity2.getAttributes();
                                if (attributes2 != null) {
                                    year = attributes2.getYear();
                                }
                            } else if (l.c(period, "all-time")) {
                                year = "all-time";
                            }
                            lVar.invoke(mediaEntity2);
                            interfaceC7000t0.setValue(Boolean.FALSE);
                            if (year != null) {
                                c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, year.toString(), null, null, null, null, null, null, 1008);
                            }
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p446w0.r.b(hVarC, (p308oi.a) objA, null, null, false, null, null, interfaceC6988n2, 6, 508);
            }
        }
        return Unit.f62964a;
    }
}
