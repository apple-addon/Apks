package Gi;

import Ei.InterfaceC1072e;
import kotlin.jvm.internal.l;
import p388sj.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5508a = new a();

        @Override // Gi.c
        public final boolean a(InterfaceC1072e classDescriptor, v vVar) {
            l.g(classDescriptor, "classDescriptor");
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5509a = new b();

        @Override // Gi.c
        public final boolean a(InterfaceC1072e classDescriptor, v vVar) {
            l.g(classDescriptor, "classDescriptor");
            return !vVar.getAnnotations().c0(d.f5510a);
        }
    }

    boolean a(InterfaceC1072e interfaceC1072e, v vVar);
}
