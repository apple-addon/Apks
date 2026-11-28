package p148Gi;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import sj.C23231v;

/* JADX INFO: renamed from: Gi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1706c {

    /* JADX INFO: renamed from: Gi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1706c {

        /* JADX INFO: renamed from: a */
        public static final a f5554a = new a();

        @Override // p148Gi.InterfaceC1706c
        /* JADX INFO: renamed from: a */
        public final boolean mo1547a(InterfaceC1138e classDescriptor, C23231v c23231v) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return true;
        }
    }

    /* JADX INFO: renamed from: Gi.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1706c {

        /* JADX INFO: renamed from: a */
        public static final b f5555a = new b();

        @Override // p148Gi.InterfaceC1706c
        /* JADX INFO: renamed from: a */
        public final boolean mo1547a(InterfaceC1138e classDescriptor, C23231v c23231v) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            return !c23231v.getAnnotations().mo2478c0(C1707d.f5556a);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo1547a(InterfaceC1138e interfaceC1138e, C23231v c23231v);
}
