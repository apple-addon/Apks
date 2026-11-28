package p148Gi;

import bi.C10085x;
import dj.C18167f;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Gi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1704a {

    /* JADX INFO: renamed from: Gi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1704a {

        /* JADX INFO: renamed from: a */
        public static final a f5553a = new a();

        @Override // p148Gi.InterfaceC1704a
        /* JADX INFO: renamed from: b */
        public final Collection<AbstractC23607z> mo1548b(InterfaceC1138e classDescriptor) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return C10085x.f36819a;
        }

        @Override // p148Gi.InterfaceC1704a
        /* JADX INFO: renamed from: c */
        public final Collection<C18167f> mo1549c(InterfaceC1138e classDescriptor) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return C10085x.f36819a;
        }

        @Override // p148Gi.InterfaceC1704a
        /* JADX INFO: renamed from: d */
        public final Collection<InterfaceC1131a0> mo1550d(C18167f name, InterfaceC1138e classDescriptor) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return C10085x.f36819a;
        }

        @Override // p148Gi.InterfaceC1704a
        /* JADX INFO: renamed from: e */
        public final Collection<InterfaceC1136d> mo1551e(InterfaceC1138e classDescriptor) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return C10085x.f36819a;
        }
    }

    /* JADX INFO: renamed from: b */
    Collection<AbstractC23607z> mo1548b(InterfaceC1138e interfaceC1138e);

    /* JADX INFO: renamed from: c */
    Collection<C18167f> mo1549c(InterfaceC1138e interfaceC1138e);

    /* JADX INFO: renamed from: d */
    Collection<InterfaceC1131a0> mo1550d(C18167f c18167f, InterfaceC1138e interfaceC1138e);

    /* JADX INFO: renamed from: e */
    Collection<InterfaceC1136d> mo1551e(InterfaceC1138e interfaceC1138e);
}
