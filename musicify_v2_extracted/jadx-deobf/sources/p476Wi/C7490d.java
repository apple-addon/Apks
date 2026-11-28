package p476Wi;

import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2930b;

/* JADX INFO: renamed from: Wi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7490d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7491e<Object, Object> f25422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HashMap<C7510x, List<Object>> f25423b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC7507u f25424c;

    /* JADX INFO: renamed from: Wi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends b {
        public a(C7510x c7510x) {
            super(c7510x);
        }

        /* JADX INFO: renamed from: c */
        public final C7497k m9911c(int i10, C18163b c18163b, C2930b c2930b) {
            C7510x c7510x = new C7510x(this.f25426a.f25489a + '@' + i10);
            C7490d c7490d = C7490d.this;
            List<Object> arrayList = c7490d.f25423b.get(c7510x);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c7490d.f25423b.put(c7510x, arrayList);
            }
            return c7490d.f25422a.m9929q(c18163b, c2930b, arrayList);
        }
    }

    /* JADX INFO: renamed from: Wi.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC7507u.c {

        /* JADX INFO: renamed from: a */
        public final C7510x f25426a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<Object> f25427b = new ArrayList<>();

        public b(C7510x c7510x) {
            this.f25426a = c7510x;
        }

        @Override // p476Wi.InterfaceC7507u.c
        /* JADX INFO: renamed from: a */
        public final void mo320a() {
            ArrayList<Object> arrayList = this.f25427b;
            if (arrayList.isEmpty()) {
                return;
            }
            C7490d.this.f25423b.put(this.f25426a, arrayList);
        }

        @Override // p476Wi.InterfaceC7507u.c
        /* JADX INFO: renamed from: b */
        public final InterfaceC7507u.a mo321b(C18163b c18163b, C2930b c2930b) {
            return C7490d.this.f25422a.m9929q(c18163b, c2930b, this.f25427b);
        }
    }

    public C7490d(AbstractC7491e abstractC7491e, HashMap map, InterfaceC7507u interfaceC7507u, HashMap map2) {
        this.f25422a = abstractC7491e;
        this.f25423b = map;
        this.f25424c = interfaceC7507u;
    }

    /* JADX INFO: renamed from: a */
    public final a m9910a(C18167f name, String str) {
        C19981l.m26525g(name, "name");
        String strM24185e = name.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return new a(new C7510x(strM24185e.concat(str)));
    }
}
