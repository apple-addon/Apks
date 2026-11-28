package com.apple.android.music;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.download.controller.C12357a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0076b;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p025B3.C0230b;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p115F6.AbstractC1304n;
import p115F6.C1299i;
import p115F6.C1300j;
import p118F9.C1369o;
import p126Fh.C1434a;
import p134G4.C1524f;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p167Hh.C1973f;
import p195J3.C2448C;
import p195J3.C2531w;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3757k;
import p270Mh.C3759m;
import p311Oh.C4507d;
import p311Oh.C4509f;
import p311Oh.C4518o;
import p363R6.C5033b;
import p475Wh.C7482a;
import p712ja.C19383J;
import p712ja.C19412Y;

/* JADX INFO: renamed from: com.apple.android.music.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10565H implements InterfaceC25925k<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppleMusicApplication f38617a;

    public C10565H(AppleMusicApplication appleMusicApplication) {
        this.f38617a = appleMusicApplication;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b d10) {
        C19981l.m26525g(d10, "d");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(UpdateLibraryEvent updateLibraryEvent) {
        AbstractC25927m abstractC25927mM32286e;
        AbstractC25927m abstractC25927mM32286e2;
        UpdateLibraryEvent updateLibraryEvent2 = updateLibraryEvent;
        C19981l.m26525g(updateLibraryEvent2, "updateLibraryEvent");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        updateLibraryEvent2.toString();
        AppleMusicApplication appleMusicApplication2 = this.f38617a;
        appleMusicApplication2.getClass();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
            C19383J.f62054a.getClass();
            if (((Boolean) C19383J.m25691g().m25679d(C19383J.f62063j, Boolean.FALSE)).booleanValue()) {
                C12357a.m16323s();
            }
        }
        updateLibraryEvent2.toString();
        C5033b.m7330f("AppleMusicApplication", "onUpdateLibraryEvent: " + updateLibraryEvent2, false);
        if (updateLibraryEvent2.m15051a() && mediaLibraryM15114d0 != null) {
            C10503a c10503a = (C10503a) mediaLibraryM15114d0;
            if (c10503a.isReady()) {
                C19412Y.m25754x(true);
                boolean zMo15094r = c10503a.mo15094r();
                C1002a operationManager = c10503a.f38368d;
                C1000b idGenerator = c10503a.f38369e;
                if (zMo15094r) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                    C1300j c1300j = new C1300j(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), "j", c10503a);
                    c1300j.f3945f = sVMediaLibraryPtr;
                    ExecutorService executorService = AbstractC1304n.f3952e;
                    C4518o c4518o = C7482a.f25397a;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c1300j.m32296l(new C4507d(executorService)), new C1570i(c1300j, operationManager)), new C1569h(c1300j, operationManager)), new C1571j(c1300j, operationManager));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("getAddToPlaylistBehavior error, state = " + c10503a.f38372h));
                }
                C1973f c1973fM32295j = abstractC25927mM32286e.m32295j(new C2531w(2), C1369o.m2308e());
                C0135a c0135a = appleMusicApplication2.f38487x;
                c0135a.mo316c(c1973fM32295j);
                if (c10503a.mo15094r()) {
                    SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                    int i10 = C1299i.f3943g;
                    C19981l.m26525g(library, "library");
                    C19981l.m26525g(operationManager, "operationManager");
                    C19981l.m26525g(idGenerator, "idGenerator");
                    C1299i c1299i = new C1299i(library, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
                    ExecutorService executorService2 = AbstractC1304n.f3952e;
                    C4518o c4518o2 = C7482a.f25397a;
                    abstractC25927mM32286e2 = new C3753g(new C3750d(new C3752f(c1299i.m32296l(new C4507d(executorService2)), new C1570i(c1299i, operationManager)), new C1569h(c1299i, operationManager)), new C1571j(c1299i, operationManager));
                } else {
                    abstractC25927mM32286e2 = AbstractC25927m.m32286e(new C0076b("getAddToFavoritesBehavior error, state = " + c10503a.f38372h));
                }
                c0135a.mo316c(abstractC25927mM32286e2.m32295j(new C0230b(), C1369o.m2308e()));
            }
        }
        if (appleMusicApplication2.f38476a && mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady() && C0001b.m7g()) {
            appleMusicApplication2.f38476a = false;
            C3757k c3757kM32287g = AbstractC25927m.m32287g(0);
            C4509f c4509f = C7482a.f25399c;
            C3759m c3759mM32294i = c3757kM32287g.m32294i(c4509f);
            C2448C c2448c = new C2448C();
            C1434a.j jVar = C1434a.f4452e;
            c3759mM32294i.m32295j(c2448c, jVar);
            AbstractC25927m.m32287g(0).m32294i(c4509f).m32295j(new C1524f(new C14613s()), jVar);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
    }
}
