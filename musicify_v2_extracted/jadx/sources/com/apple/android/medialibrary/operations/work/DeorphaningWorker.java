package com.apple.android.medialibrary.operations.work;

import A6.b;
import Dh.e;
import G6.h;
import G6.i;
import G6.j;
import I6.C1320p;
import I6.V;
import Mh.f;
import Mh.g;
import Oh.d;
import Oh.o;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.library.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DeorphaningWorker extends Worker implements e<MediaLibrary.MediaLibraryState> {
    public DeorphaningWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // Dh.e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws Throwable {
        m mVarE;
        MediaLibrary mediaLibraryD0 = a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState2 = ((a) mediaLibraryD0).f37779h;
        if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.ERROR) {
                throw null;
            }
            return;
        }
        if (a.d0() == null) {
            throw null;
        }
        a aVar = (a) a.d0();
        if (aVar.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
            C1320p c1320p = new C1320p(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "p", aVar);
            c1320p.f7333f = sVMediaLibraryPtr;
            c1320p.f7334g = aVar.f37785o;
            ExecutorService executorService = V.f7270e;
            o oVar = Wh.a.f25060a;
            Mh.o oVarL = c1320p.l(new d(executorService));
            E6.a aVar2 = aVar.f37775d;
            mVarE = new g(new Mh.d(new f(oVarL, new i(c1320p, aVar2)), new h(c1320p, aVar2)), new j(c1320p, aVar2));
        } else {
            mVarE = m.e(new b("deorphanLibraryItems error, state = " + aVar.f37779h));
        }
        mVarE.i(Wh.a.f25062c).b(new H6.a(0));
        throw null;
    }

    @Override // androidx.work.Worker
    public final c.a doWork() {
        return new c.a.C0409c();
    }
}
