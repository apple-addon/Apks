package Wi;

import J3.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f25068a = new A();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.l.g(it, "it");
        return it.length() > 1 ? J.c(';', "L", it) : it;
    }
}
