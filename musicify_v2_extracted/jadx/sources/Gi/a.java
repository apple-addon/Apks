package Gi;

import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.a0;
import java.util.Collection;
import kotlin.jvm.internal.l;
import p042bi.x;
import p087dj.f;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: Gi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0059a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0059a f5507a = new C0059a();

        @Override // Gi.a
        public final Collection<AbstractC6333z> b(InterfaceC1072e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return x.f36258a;
        }

        @Override // Gi.a
        public final Collection<f> c(InterfaceC1072e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return x.f36258a;
        }

        @Override // Gi.a
        public final Collection<a0> d(f name, InterfaceC1072e classDescriptor) {
            l.g(name, "name");
            l.g(classDescriptor, "classDescriptor");
            return x.f36258a;
        }

        @Override // Gi.a
        public final Collection<InterfaceC1071d> e(InterfaceC1072e classDescriptor) {
            l.g(classDescriptor, "classDescriptor");
            return x.f36258a;
        }
    }

    Collection<AbstractC6333z> b(InterfaceC1072e interfaceC1072e);

    Collection<f> c(InterfaceC1072e interfaceC1072e);

    Collection<a0> d(f fVar, InterfaceC1072e interfaceC1072e);

    Collection<InterfaceC1071d> e(InterfaceC1072e interfaceC1072e);
}
