package androidx.lifecycle;

import kotlin.jvm.internal.C19981l;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CoroutineLiveDataKt {
    /* JADX INFO: renamed from: a */
    public static CoroutineLiveData m12768a(ExecutorC7857b context, InterfaceC21237p interfaceC21237p) {
        C19981l.m26525g(context, "context");
        return new CoroutineLiveData(context, 5000L, interfaceC21237p);
    }
}
