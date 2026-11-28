package Vh;

import Bh.c;
import Bh.d;
import Bh.g;
import Rh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(Throwable th2) {
        if (th2 == null) {
            th2 = f.a("onError called with a null Throwable.");
        } else if (!(th2 instanceof d) && !(th2 instanceof c) && !(th2 instanceof Bh.f) && !(th2 instanceof IllegalStateException) && !(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof Bh.a)) {
            th2 = new g("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th2, th2);
        }
        th2.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }
}
