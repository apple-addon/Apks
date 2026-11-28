package com.apple.android.music.player;

import android.view.View;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p006A6.C0084j;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2301n;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.player.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13600I0 implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC25927m abstractC25927mM32292f;
        C13606L0.f47246a.getClass();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            C10503a c10503a = (C10503a) mediaLibraryM15114d0;
            if (c10503a.isReady()) {
                SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                C2301n c2301n = new C2301n(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "n", c10503a);
                c2301n.f7405f = sVMediaLibraryPtr;
                ExecutorService executorService = AbstractC2287V.f7345e;
                C4518o c4518o = C7482a.f25397a;
                C3761o c3761oM32296l = c2301n.m32296l(new C4507d(executorService));
                C1002a c1002a = c10503a.f38368d;
                abstractC25927mM32292f = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2301n, c1002a)), new C1569h(c2301n, c1002a)), new C1571j(c2301n, c1002a)).m32292f(new C0084j(c10503a));
            } else {
                abstractC25927mM32292f = AbstractC25927m.m32286e(new C0076b("clearHistoryPlaylist error, state = " + c10503a.f38372h));
            }
            abstractC25927mM32292f.m32294i(C25431a.m31570a()).mo32290b(new C13609M0(0));
        }
    }
}
