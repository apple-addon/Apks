package com.apple.android.music.player;

import I6.C1318n;
import android.view.View;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class I0 implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p522zh.m mVarF;
        L0.f45981a.getClass();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
            if (aVar.isReady()) {
                SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
                C1318n c1318n = new C1318n(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "n", aVar);
                c1318n.f7329f = sVMediaLibraryPtr;
                ExecutorService executorService = I6.V.f7270e;
                Oh.o oVar = Wh.a.f25060a;
                Mh.o oVarL = c1318n.l(new Oh.d(executorService));
                E6.a aVar2 = aVar.f37775d;
                mVarF = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(c1318n, aVar2)), new G6.h(c1318n, aVar2)), new G6.j(c1318n, aVar2)).f(new A6.j(aVar));
            } else {
                mVarF = p522zh.m.e(new A6.b("clearHistoryPlaylist error, state = " + aVar.f37779h));
            }
            mVarF.i(p502yh.a.a()).b(new M0(0));
        }
    }
}
