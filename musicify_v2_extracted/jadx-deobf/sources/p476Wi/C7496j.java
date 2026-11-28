package p476Wi;

import bi.C10083v;
import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p106Ei.C1112H;
import p106Ei.C1167u;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1436b;
import p168Hi.C1990N;
import p210Ji.C2935g;
import p234L0.C3408a;
import p583cj.C10371e;
import p699ij.AbstractC19227g;
import p699ij.AbstractC19231k;
import p699ij.C19221a;
import p699ij.C19226f;
import p699ij.C19228h;
import p699ij.C19230j;
import p699ij.C19240t;
import p699ij.C19245y;
import p838qj.C22850f;
import p903uj.AbstractC23607z;
import tj.C23360c;

/* JADX INFO: renamed from: Wi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7496j extends AbstractC7491e<InterfaceC1436b, AbstractC19227g<?>> {

    /* JADX INFO: renamed from: c */
    public final C1990N f25437c;

    /* JADX INFO: renamed from: d */
    public final C1112H f25438d;

    /* JADX INFO: renamed from: e */
    public final C22850f f25439e;

    /* JADX INFO: renamed from: f */
    public C10371e f25440f;

    /* JADX INFO: renamed from: Wi.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements InterfaceC7507u.a {

        /* JADX INFO: renamed from: Wi.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26055a implements InterfaceC7507u.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7497k f25442a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C7497k f25443b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ a f25444c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C18167f f25445d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayList<InterfaceC1436b> f25446e;

            public C26055a(C7497k c7497k, a aVar, C18167f c18167f, ArrayList arrayList) {
                this.f25443b = c7497k;
                this.f25444c = aVar;
                this.f25445d = c18167f;
                this.f25446e = arrayList;
                this.f25442a = c7497k;
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: a */
            public final void mo9940a() {
                this.f25443b.mo9940a();
                C19221a c19221a = new C19221a((InterfaceC1436b) C10083v.m14470z0(this.f25446e));
                ((C7497k) this.f25444c).f25455b.put(this.f25445d, c19221a);
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: b */
            public final void mo9935b(C18167f c18167f, C19226f c19226f) {
                this.f25442a.mo9935b(c18167f, c19226f);
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: c */
            public final void mo9936c(C18167f c18167f, Object obj) {
                this.f25442a.mo9936c(c18167f, obj);
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: d */
            public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
                this.f25442a.mo9937d(c18167f, c18163b, c18167f2);
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: e */
            public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
                return this.f25442a.mo9938e(c18163b, c18167f);
            }

            @Override // p476Wi.InterfaceC7507u.a
            /* JADX INFO: renamed from: f */
            public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
                return this.f25442a.mo9939f(c18167f);
            }
        }

        /* JADX INFO: renamed from: Wi.j$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC7507u.b {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC19227g<?>> f25447a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C7496j f25448b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C18167f f25449c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f25450d;

            /* JADX INFO: renamed from: Wi.j$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26056a implements InterfaceC7507u.a {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C7497k f25451a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C7497k f25452b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ b f25453c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ ArrayList<InterfaceC1436b> f25454d;

                public C26056a(C7497k c7497k, b bVar, ArrayList arrayList) {
                    this.f25452b = c7497k;
                    this.f25453c = bVar;
                    this.f25454d = arrayList;
                    this.f25451a = c7497k;
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: a */
                public final void mo9940a() {
                    this.f25452b.mo9940a();
                    this.f25453c.f25447a.add(new C19221a((InterfaceC1436b) C10083v.m14470z0(this.f25454d)));
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: b */
                public final void mo9935b(C18167f c18167f, C19226f c19226f) {
                    this.f25451a.mo9935b(c18167f, c19226f);
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: c */
                public final void mo9936c(C18167f c18167f, Object obj) {
                    this.f25451a.mo9936c(c18167f, obj);
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: d */
                public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
                    this.f25451a.mo9937d(c18167f, c18163b, c18167f2);
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: e */
                public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
                    return this.f25451a.mo9938e(c18163b, c18167f);
                }

                @Override // p476Wi.InterfaceC7507u.a
                /* JADX INFO: renamed from: f */
                public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
                    return this.f25451a.mo9939f(c18167f);
                }
            }

            public b(C7496j c7496j, C18167f c18167f, a aVar) {
                this.f25448b = c7496j;
                this.f25449c = c18167f;
                this.f25450d = aVar;
            }

            @Override // p476Wi.InterfaceC7507u.b
            /* JADX INFO: renamed from: a */
            public final void mo9941a() {
                ArrayList<AbstractC19227g<?>> elements = this.f25447a;
                C7497k c7497k = (C7497k) this.f25450d;
                c7497k.getClass();
                C19981l.m26525g(elements, "elements");
                C18167f c18167f = this.f25449c;
                InterfaceC1157n0 interfaceC1157n0M5307l = C3408a.m5307l(c18167f, c7497k.f25457d);
                if (interfaceC1157n0M5307l != null) {
                    HashMap<C18167f, AbstractC19227g<?>> map = c7497k.f25455b;
                    List listM487h = C0236h.m487h(elements);
                    AbstractC23607z type = interfaceC1157n0M5307l.getType();
                    C19981l.m26524f(type, "getType(...)");
                    map.put(c18167f, new C19245y(listM487h, type));
                    return;
                }
                if (c7497k.f25456c.m9927o(c7497k.f25458e) && C19981l.m26521c(c18167f.m24185e(), "value")) {
                    ArrayList arrayList = new ArrayList();
                    for (AbstractC19227g<?> abstractC19227g : elements) {
                        if (abstractC19227g instanceof C19221a) {
                            arrayList.add(abstractC19227g);
                        }
                    }
                    List<InterfaceC1436b> list = c7497k.f25459f;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add((InterfaceC1436b) ((C19221a) it.next()).f61473a);
                    }
                }
            }

            @Override // p476Wi.InterfaceC7507u.b
            /* JADX INFO: renamed from: b */
            public final void mo9942b(C19226f c19226f) {
                this.f25447a.add(new C19240t(new C19240t.a.b(c19226f)));
            }

            @Override // p476Wi.InterfaceC7507u.b
            /* JADX INFO: renamed from: c */
            public final InterfaceC7507u.a mo9943c(C18163b c18163b) {
                ArrayList arrayList = new ArrayList();
                return new C26056a(this.f25448b.mo9928p(c18163b, InterfaceC1133b0.f3439a, arrayList), this, arrayList);
            }

            @Override // p476Wi.InterfaceC7507u.b
            /* JADX INFO: renamed from: d */
            public final void mo9944d(Object obj) {
                this.f25447a.add(C7496j.m9934t(this.f25448b, this.f25449c, obj));
            }

            @Override // p476Wi.InterfaceC7507u.b
            /* JADX INFO: renamed from: e */
            public final void mo9945e(C18163b c18163b, C18167f c18167f) {
                this.f25447a.add(new C19230j(c18163b, c18167f));
            }
        }

        public a() {
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: b */
        public final void mo9935b(C18167f c18167f, C19226f c19226f) {
            ((C7497k) this).f25455b.put(c18167f, new C19240t(new C19240t.a.b(c19226f)));
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: c */
        public final void mo9936c(C18167f c18167f, Object obj) {
            ((C7497k) this).f25455b.put(c18167f, C7496j.m9934t(C7496j.this, c18167f, obj));
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: d */
        public final void mo9937d(C18167f c18167f, C18163b c18163b, C18167f c18167f2) {
            ((C7497k) this).f25455b.put(c18167f, new C19230j(c18163b, c18167f2));
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: e */
        public final InterfaceC7507u.a mo9938e(C18163b c18163b, C18167f c18167f) {
            ArrayList arrayList = new ArrayList();
            return new C26055a(C7496j.this.mo9928p(c18163b, InterfaceC1133b0.f3439a, arrayList), this, c18167f, arrayList);
        }

        @Override // p476Wi.InterfaceC7507u.a
        /* JADX INFO: renamed from: f */
        public final InterfaceC7507u.b mo9939f(C18167f c18167f) {
            return new b(C7496j.this, c18167f, this);
        }
    }

    public C7496j(C1990N c1990n, C1112H c1112h, C23360c c23360c, C2935g c2935g) {
        super(c23360c, c2935g);
        this.f25437c = c1990n;
        this.f25438d = c1112h;
        this.f25439e = new C22850f(c1990n, c1112h);
        this.f25440f = C10371e.f37936g;
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC19227g m9934t(C7496j c7496j, C18167f c18167f, Object obj) {
        AbstractC19227g abstractC19227gM25602b = C19228h.f61474a.m25602b(c7496j.f25437c, obj);
        if (abstractC19227gM25602b != null) {
            return abstractC19227gM25602b;
        }
        String message = "Unsupported annotation argument: " + c18167f;
        C19981l.m26525g(message, "message");
        return new AbstractC19231k.a(message);
    }

    @Override // p476Wi.AbstractC7492f
    /* JADX INFO: renamed from: p */
    public final C7497k mo9928p(C18163b c18163b, InterfaceC1133b0 interfaceC1133b0, List result) {
        C19981l.m26525g(result, "result");
        return new C7497k(this, C1167u.m1966c(this.f25437c, c18163b, this.f25438d), c18163b, result, interfaceC1133b0);
    }
}
