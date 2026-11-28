package G6;

import I6.C1322s;
import I6.V;
import Oh.o;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5059b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5060a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Sh.b {
        @Override // p522zh.o
        public final void onError(Throwable th2) {
            int i10 = e.f5059b;
            Objects.toString(th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(Object obj) {
            int i10 = e.f5059b;
            ((SVMediaError) obj).toString();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        m mVarE;
        if (((p262mb.b) p262mb.a.f()).g(context)) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i10 = runningAppProcessInfo.importance;
            if ((i10 == 100 || i10 == 200) && A.b.g() && com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
                com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0();
                if (aVar.isReady()) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
                    C1322s c1322s = new C1322s(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "s", aVar);
                    c1322s.f7342f = sVMediaLibraryPtr;
                    ExecutorService executorService = V.f7270e;
                    o oVar = Wh.a.f25060a;
                    Mh.o oVarL = c1322s.l(new Oh.d(executorService));
                    E6.a aVar2 = aVar.f37775d;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new i(c1322s, aVar2)), new h(c1322s, aVar2)), new j(c1322s, aVar2));
                } else {
                    mVarE = m.e(new A6.b("flushPendingChanges error, state = " + aVar.f37779h));
                }
                mVarE.i(Wh.a.f25062c).b(new a(0));
            }
        }
    }
}
