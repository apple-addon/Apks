package p215K2;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4125s;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3108Z<T> {

    /* JADX INFO: renamed from: K2.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC3108Z<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21237p<T, Continuation<? super T>, Object> f10082a;

        /* JADX INFO: renamed from: b */
        public final C4125s f10083b;

        /* JADX INFO: renamed from: c */
        public final AbstractC3130k0<T> f10084c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18310e f10085d;

        public a(InterfaceC21237p transform, C4125s c4125s, AbstractC3130k0 abstractC3130k0, InterfaceC18310e callerContext) {
            C19981l.m26525g(transform, "transform");
            C19981l.m26525g(callerContext, "callerContext");
            this.f10082a = transform;
            this.f10083b = c4125s;
            this.f10084c = abstractC3130k0;
            this.f10085d = callerContext;
        }
    }
}
