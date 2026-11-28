package p136G6;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p000A.C0001b;
import p006A6.C0076b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p177I6.AbstractC2287V;
import p177I6.C2306s;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p394Sh.AbstractC6206b;
import p475Wh.C7482a;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;

/* JADX INFO: renamed from: G6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1566e extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f5097b = 0;

    /* JADX INFO: renamed from: a */
    public boolean f5098a;

    /* JADX INFO: renamed from: G6.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6206b {
        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            int i10 = C1566e.f5097b;
            Objects.toString(th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(Object obj) {
            int i10 = C1566e.f5097b;
            ((SVMediaError) obj).toString();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC25927m abstractC25927mM32286e;
        if (((C20602b) InterfaceC20601a.m27159f()).mo27164g(context)) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i10 = runningAppProcessInfo.importance;
            if ((i10 == 100 || i10 == 200) && C0001b.m7g() && C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).isReady()) {
                C10503a c10503a = (C10503a) C10503a.m15114d0();
                if (c10503a.isReady()) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                    C2306s c2306s = new C2306s(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "s", c10503a);
                    c2306s.f7418f = sVMediaLibraryPtr;
                    ExecutorService executorService = AbstractC2287V.f7345e;
                    C4518o c4518o = C7482a.f25397a;
                    C3761o c3761oM32296l = c2306s.m32296l(new C4507d(executorService));
                    C1002a c1002a = c10503a.f38368d;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2306s, c1002a)), new C1569h(c2306s, c1002a)), new C1571j(c2306s, c1002a));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("flushPendingChanges error, state = " + c10503a.f38372h));
                }
                abstractC25927mM32286e.m32294i(C7482a.f25399c).mo32290b(new a(0));
            }
        }
    }
}
