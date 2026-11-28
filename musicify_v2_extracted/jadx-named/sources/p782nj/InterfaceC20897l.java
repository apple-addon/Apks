package p782nj;

import bi.C10087z;
import dj.C18167f;
import java.util.Collection;
import java.util.Set;
import p106Ei.InterfaceC1131a0;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;

/* JADX INFO: renamed from: nj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC20897l extends InterfaceC20900o {

    /* JADX INFO: renamed from: a */
    public static final a f67793a = a.f67794a;

    /* JADX INFO: renamed from: nj.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f67794a = new a();
    }

    /* JADX INFO: renamed from: nj.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC20898m {

        /* JADX INFO: renamed from: b */
        public static final b f67795b = new b();

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: a */
        public final Set<C18167f> mo3364a() {
            return C10087z.f36821a;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: c */
        public final Set<C18167f> mo3366c() {
            return C10087z.f36821a;
        }

        @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20897l
        /* JADX INFO: renamed from: e */
        public final Set<C18167f> mo3319e() {
            return C10087z.f36821a;
        }
    }

    /* JADX INFO: renamed from: a */
    Set<C18167f> mo3364a();

    /* JADX INFO: renamed from: b */
    Collection mo3365b(C18167f c18167f, EnumC3767c enumC3767c);

    /* JADX INFO: renamed from: c */
    Set<C18167f> mo3366c();

    /* JADX INFO: renamed from: e */
    Set<C18167f> mo3319e();

    /* JADX INFO: renamed from: f */
    Collection<? extends InterfaceC1131a0> mo3367f(C18167f c18167f, InterfaceC3765a interfaceC3765a);
}
