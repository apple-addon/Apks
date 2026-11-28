package p313Oj;

import ai.C8540q;
import ai.C8541r;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Oj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4539f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f15384a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objM11033a;
        try {
            objM11033a = new C4537d(m6853a(Looper.getMainLooper()));
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        if (objM11033a instanceof C8540q.a) {
            objM11033a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m6853a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
