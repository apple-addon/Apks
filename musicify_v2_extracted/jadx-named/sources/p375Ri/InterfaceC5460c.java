package p375Ri;

import bi.C10085x;
import bi.C10087z;
import dj.C18167f;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6853n;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6861v;

/* JADX INFO: renamed from: Ri.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC5460c {

    /* JADX INFO: renamed from: Ri.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5460c {

        /* JADX INFO: renamed from: a */
        public static final a f18612a = new a();

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: a */
        public final Set<C18167f> mo8083a() {
            return C10087z.f36821a;
        }

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: b */
        public final Set<C18167f> mo8084b() {
            return C10087z.f36821a;
        }

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: c */
        public final Set<C18167f> mo8085c() {
            return C10087z.f36821a;
        }

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: d */
        public final InterfaceC6853n mo8086d(C18167f name) {
            C19981l.m26525g(name, "name");
            return null;
        }

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: e */
        public final Collection mo8087e(C18167f name) {
            C19981l.m26525g(name, "name");
            return C10085x.f36819a;
        }

        @Override // p375Ri.InterfaceC5460c
        /* JADX INFO: renamed from: f */
        public final InterfaceC6861v mo8088f(C18167f name) {
            C19981l.m26525g(name, "name");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    Set<C18167f> mo8083a();

    /* JADX INFO: renamed from: b */
    Set<C18167f> mo8084b();

    /* JADX INFO: renamed from: c */
    Set<C18167f> mo8085c();

    /* JADX INFO: renamed from: d */
    InterfaceC6853n mo8086d(C18167f c18167f);

    /* JADX INFO: renamed from: e */
    Collection<InterfaceC6856q> mo8087e(C18167f c18167f);

    /* JADX INFO: renamed from: f */
    InterfaceC6861v mo8088f(C18167f c18167f);
}
