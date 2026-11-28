package p455Vh;

import p039Bh.C0403a;
import p039Bh.C0405c;
import p039Bh.C0406d;
import p039Bh.C0408f;
import p039Bh.C0409g;
import p374Rh.C5434f;

/* JADX INFO: renamed from: Vh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7220a {
    /* JADX INFO: renamed from: a */
    public static void m9702a(Throwable th2) {
        if (th2 == null) {
            th2 = C5434f.m8060a("onError called with a null Throwable.");
        } else if (!(th2 instanceof C0406d) && !(th2 instanceof C0405c) && !(th2 instanceof C0408f) && !(th2 instanceof IllegalStateException) && !(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof C0403a)) {
            th2 = new C0409g("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th2, th2);
        }
        th2.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }
}
