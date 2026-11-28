package com.apple.android.music;

import G4.C1138f;
import J3.C1365w;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p522zh.k<UpdateLibraryEvent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppleMusicApplication f38008a;

    public H(AppleMusicApplication appleMusicApplication) {
        this.f38008a = appleMusicApplication;
    }

    @Override // p522zh.k
    public final void a(Ah.b d10) {
        kotlin.jvm.internal.l.g(d10, "d");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
    }

    @Override // p522zh.k
    public final void b() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
    }

    @Override // p522zh.k
    public final void c(UpdateLibraryEvent updateLibraryEvent) {
        p522zh.m mVarE;
        p522zh.m mVarE2;
        UpdateLibraryEvent updateLibraryEvent2 = updateLibraryEvent;
        kotlin.jvm.internal.l.g(updateLibraryEvent2, "updateLibraryEvent");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        updateLibraryEvent2.toString();
        AppleMusicApplication appleMusicApplication2 = this.f38008a;
        appleMusicApplication2.getClass();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            p202ja.J.f60481a.getClass();
            if (((Boolean) p202ja.J.g().d(p202ja.J.f60490j, Boolean.FALSE)).booleanValue()) {
                com.apple.android.music.download.controller.a.s();
            }
        }
        updateLibraryEvent2.toString();
        R6.b.f("AppleMusicApplication", "onUpdateLibraryEvent: " + updateLibraryEvent2, false);
        if (updateLibraryEvent2.a() && mediaLibraryD0 != null) {
            com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (aVar.isReady()) {
                p202ja.Y.x(true);
                boolean zR = aVar.r();
                E6.a operationManager = aVar.f37775d;
                E5.b idGenerator = aVar.f37776e;
                if (zR) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
                    F6.j jVar = new F6.j(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), "j", aVar);
                    jVar.f3932f = sVMediaLibraryPtr;
                    ExecutorService executorService = F6.n.f3939e;
                    Oh.o oVar = Wh.a.f25060a;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(jVar.l(new Oh.d(executorService)), new G6.i(jVar, operationManager)), new G6.h(jVar, operationManager)), new G6.j(jVar, operationManager));
                } else {
                    mVarE = p522zh.m.e(new A6.b("getAddToPlaylistBehavior error, state = " + aVar.f37779h));
                }
                Hh.f fVarJ = mVarE.j(new C1365w(2), F9.o.e());
                Ah.a aVar2 = appleMusicApplication2.f37889x;
                aVar2.c(fVarJ);
                if (aVar.r()) {
                    SVMediaLibrary.SVMediaLibraryPtr library = aVar.f37778g;
                    int i10 = F6.i.f3930g;
                    kotlin.jvm.internal.l.g(library, "library");
                    kotlin.jvm.internal.l.g(operationManager, "operationManager");
                    kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                    F6.i iVar = new F6.i(library, aVar, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
                    ExecutorService executorService2 = F6.n.f3939e;
                    Oh.o oVar2 = Wh.a.f25060a;
                    mVarE2 = new Mh.g(new Mh.d(new Mh.f(iVar.l(new Oh.d(executorService2)), new G6.i(iVar, operationManager)), new G6.h(iVar, operationManager)), new G6.j(iVar, operationManager));
                } else {
                    mVarE2 = p522zh.m.e(new A6.b("getAddToFavoritesBehavior error, state = " + aVar.f37779h));
                }
                aVar2.c(mVarE2.j(new B3.b(), F9.o.e()));
            }
        }
        if (appleMusicApplication2.f37879a && mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() && A.b.g()) {
            appleMusicApplication2.f37879a = false;
            Mh.k kVarG = p522zh.m.g(0);
            Oh.f fVar = Wh.a.f25062c;
            Mh.m mVarI = kVarG.i(fVar);
            J3.C c10 = new J3.C();
            Fh.a.j jVar2 = Fh.a.f4432e;
            mVarI.j(c10, jVar2);
            p522zh.m.g(0).i(fVar).j(new C1138f(new C4060s()), jVar2);
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
    }
}
