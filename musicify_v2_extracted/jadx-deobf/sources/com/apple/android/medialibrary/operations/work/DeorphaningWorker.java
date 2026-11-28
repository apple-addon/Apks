package com.apple.android.medialibrary.operations.work;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p083Dh.InterfaceC0873e;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p157H6.C1900a;
import p177I6.AbstractC2287V;
import p177I6.C2303p;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DeorphaningWorker extends Worker implements InterfaceC0873e<MediaLibrary.MediaLibraryState> {
    public DeorphaningWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws Throwable {
        AbstractC25927m abstractC25927mM32286e;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState2 = ((C10503a) mediaLibraryM15114d0).f38372h;
        if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.ERROR) {
                throw null;
            }
            return;
        }
        if (C10503a.m15114d0() == null) {
            throw null;
        }
        C10503a c10503a = (C10503a) C10503a.m15114d0();
        if (c10503a.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
            C2303p c2303p = new C2303p(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "p", c10503a);
            c2303p.f7409f = sVMediaLibraryPtr;
            c2303p.f7410g = c10503a.f38379o;
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2303p.m32296l(new C4507d(executorService));
            C1002a c1002a = c10503a.f38368d;
            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2303p, c1002a)), new C1569h(c2303p, c1002a)), new C1571j(c2303p, c1002a));
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("deorphanLibraryItems error, state = " + c10503a.f38372h));
        }
        abstractC25927mM32286e.m32294i(C7482a.f25399c).mo32290b(new C1900a(0));
        throw null;
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        return new AbstractC9554c.a.c();
    }
}
