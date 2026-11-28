package com.google.firebase.ktx;

import ai.InterfaceC8527d;
import androidx.annotation.Keep;
import bi.C10076o;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p292Nj.AbstractC4044C;
import p801og.InterfaceC21210a;
import p801og.InterfaceC21211b;
import p801og.InterfaceC21212c;
import p801og.InterfaceC21213d;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC8527d
@Keep
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lpg/a;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C17787a<T> implements InterfaceC21642d {

        /* JADX INFO: renamed from: a */
        public static final C17787a<T> f57037a = new C17787a<>();

        @Override // pg.InterfaceC21642d
        /* JADX INFO: renamed from: c */
        public final Object mo135c(C21660v c21660v) {
            Object objMo28306e = c21660v.mo28306e(new C21659u<>(InterfaceC21210a.class, Executor.class));
            C19981l.m26524f(objMo28306e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1118N.m1831d((Executor) objMo28306e);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C17788b<T> implements InterfaceC21642d {

        /* JADX INFO: renamed from: a */
        public static final C17788b<T> f57038a = new C17788b<>();

        @Override // pg.InterfaceC21642d
        /* JADX INFO: renamed from: c */
        public final Object mo135c(C21660v c21660v) {
            Object objMo28306e = c21660v.mo28306e(new C21659u<>(InterfaceC21212c.class, Executor.class));
            C19981l.m26524f(objMo28306e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1118N.m1831d((Executor) objMo28306e);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C17789c<T> implements InterfaceC21642d {

        /* JADX INFO: renamed from: a */
        public static final C17789c<T> f57039a = new C17789c<>();

        @Override // pg.InterfaceC21642d
        /* JADX INFO: renamed from: c */
        public final Object mo135c(C21660v c21660v) {
            Object objMo28306e = c21660v.mo28306e(new C21659u<>(InterfaceC21211b.class, Executor.class));
            C19981l.m26524f(objMo28306e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1118N.m1831d((Executor) objMo28306e);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C17790d<T> implements InterfaceC21642d {

        /* JADX INFO: renamed from: a */
        public static final C17790d<T> f57040a = new C17790d<>();

        @Override // pg.InterfaceC21642d
        /* JADX INFO: renamed from: c */
        public final Object mo135c(C21660v c21660v) {
            Object objMo28306e = c21660v.mo28306e(new C21659u<>(InterfaceC21213d.class, Executor.class));
            C19981l.m26524f(objMo28306e, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return C1118N.m1831d((Executor) objMo28306e);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C21639a<?>> getComponents() {
        C21639a.a aVarM28297b = C21639a.m28297b(new C21659u(InterfaceC21210a.class, AbstractC4044C.class));
        aVarM28297b.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21210a.class, Executor.class), 1, 0));
        aVarM28297b.f70258f = C17787a.f57037a;
        C21639a c21639aM28300b = aVarM28297b.m28300b();
        C21639a.a aVarM28297b2 = C21639a.m28297b(new C21659u(InterfaceC21212c.class, AbstractC4044C.class));
        aVarM28297b2.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21212c.class, Executor.class), 1, 0));
        aVarM28297b2.f70258f = C17788b.f57038a;
        C21639a c21639aM28300b2 = aVarM28297b2.m28300b();
        C21639a.a aVarM28297b3 = C21639a.m28297b(new C21659u(InterfaceC21211b.class, AbstractC4044C.class));
        aVarM28297b3.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21211b.class, Executor.class), 1, 0));
        aVarM28297b3.f70258f = C17789c.f57039a;
        C21639a c21639aM28300b3 = aVarM28297b3.m28300b();
        C21639a.a aVarM28297b4 = C21639a.m28297b(new C21659u(InterfaceC21213d.class, AbstractC4044C.class));
        aVarM28297b4.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21213d.class, Executor.class), 1, 0));
        aVarM28297b4.f70258f = C17790d.f57040a;
        return C10076o.m14390t(c21639aM28300b, c21639aM28300b2, c21639aM28300b3, aVarM28297b4.m28300b());
    }
}
