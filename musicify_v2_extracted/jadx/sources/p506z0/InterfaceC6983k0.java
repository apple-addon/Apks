package p506z0;

import kotlin.coroutines.Continuation;
import p108ei.e;
import p308oi.l;

/* JADX INFO: renamed from: z0.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6983k0 extends e.a {

    /* JADX INFO: renamed from: z0.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e.b<InterfaceC6983k0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f86048a = new a();
    }

    @Override // ei.e.a
    default e.b<?> getKey() {
        return a.f86048a;
    }

    <R> Object o(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation);
}
