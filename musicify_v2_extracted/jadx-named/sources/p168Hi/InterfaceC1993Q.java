package p168Hi;

import dj.C18164c;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1107C;
import tj.C23360c;

/* JADX INFO: renamed from: Hi.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1993Q {

    /* JADX INFO: renamed from: a */
    public static final a f6479a = a.f6480a;

    /* JADX INFO: renamed from: Hi.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f6480a = new a();

        /* JADX INFO: renamed from: b */
        public static final C1107C f6481b = new C1107C("PackageViewDescriptorFactory", 0);
    }

    /* JADX INFO: renamed from: Hi.Q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1993Q {

        /* JADX INFO: renamed from: b */
        public static final b f6482b = new b();

        @Override // p168Hi.InterfaceC1993Q
        /* JADX INFO: renamed from: a */
        public final C1984H mo3292a(C1990N module, C18164c fqName, C23360c storageManager) {
            C19981l.m26525g(module, "module");
            C19981l.m26525g(fqName, "fqName");
            C19981l.m26525g(storageManager, "storageManager");
            return new C1984H(module, fqName, storageManager);
        }
    }

    /* JADX INFO: renamed from: a */
    C1984H mo3292a(C1990N c1990n, C18164c c18164c, C23360c c23360c);
}
