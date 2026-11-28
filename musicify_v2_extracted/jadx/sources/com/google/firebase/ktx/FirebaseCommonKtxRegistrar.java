package com.google.firebase.ktx;

import Ei.N;
import Nj.C;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.o;
import p326pg.k;
import p326pg.u;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC2824d
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lpg/a;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p326pg.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f55563a = new a<>();

        @Override // p326pg.d
        public final Object c(v vVar) {
            Object objE = vVar.e(new u<>(p306og.a.class, Executor.class));
            l.f(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return N.d((Executor) objE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements p326pg.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f55564a = new b<>();

        @Override // p326pg.d
        public final Object c(v vVar) {
            Object objE = vVar.e(new u<>(p306og.c.class, Executor.class));
            l.f(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return N.d((Executor) objE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements p326pg.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f55565a = new c<>();

        @Override // p326pg.d
        public final Object c(v vVar) {
            Object objE = vVar.e(new u<>(p306og.b.class, Executor.class));
            l.f(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return N.d((Executor) objE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements p326pg.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d<T> f55566a = new d<>();

        @Override // p326pg.d
        public final Object c(v vVar) {
            Object objE = vVar.e(new u<>(p306og.d.class, Executor.class));
            l.f(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return N.d((Executor) objE);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aB = p326pg.a.b(new u(p306og.a.class, C.class));
        c0805aB.a(new k((u<?>) new u(p306og.a.class, Executor.class), 1, 0));
        c0805aB.f68567f = a.f55563a;
        p326pg.a aVarB = c0805aB.b();
        p326pg.a.C0805a c0805aB2 = p326pg.a.b(new u(p306og.c.class, C.class));
        c0805aB2.a(new k((u<?>) new u(p306og.c.class, Executor.class), 1, 0));
        c0805aB2.f68567f = b.f55564a;
        p326pg.a aVarB2 = c0805aB2.b();
        p326pg.a.C0805a c0805aB3 = p326pg.a.b(new u(p306og.b.class, C.class));
        c0805aB3.a(new k((u<?>) new u(p306og.b.class, Executor.class), 1, 0));
        c0805aB3.f68567f = c.f55565a;
        p326pg.a aVarB3 = c0805aB3.b();
        p326pg.a.C0805a c0805aB4 = p326pg.a.b(new u(p306og.d.class, C.class));
        c0805aB4.a(new k((u<?>) new u(p306og.d.class, Executor.class), 1, 0));
        c0805aB4.f68567f = d.f55566a;
        return o.t(aVarB, aVarB2, aVarB3, c0805aB4.b());
    }
}
