package I;

import Nj.InterfaceC1721r0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: I.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1236e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<a> f6739a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.c f6740b = Zj.d.a();

    /* JADX INFO: renamed from: I.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumC1232c0 f6741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1721r0 f6742b;

        public a(EnumC1232c0 enumC1232c0, InterfaceC1721r0 interfaceC1721r0) {
            this.f6741a = enumC1232c0;
            this.f6742b = interfaceC1721r0;
        }
    }

    public static Object a(C1236e0 c1236e0, p308oi.l lVar, Continuation continuation) {
        EnumC1232c0 enumC1232c0 = EnumC1232c0.Default;
        c1236e0.getClass();
        return Nj.H.e(new C1238f0(enumC1232c0, c1236e0, lVar, null), continuation);
    }
}
