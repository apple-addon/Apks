package Ak;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ak.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0955i implements InterfaceC0951e<Object, InterfaceC0950d<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Type f653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Executor f654b;

    public C0955i(Type type, Executor executor) {
        this.f653a = type;
        this.f654b = executor;
    }

    @Override // Ak.InterfaceC0951e
    public final Type a() {
        return this.f653a;
    }

    @Override // Ak.InterfaceC0951e
    public final Object b(v vVar) {
        Executor executor = this.f654b;
        return executor == null ? vVar : new l.a(executor, vVar);
    }
}
