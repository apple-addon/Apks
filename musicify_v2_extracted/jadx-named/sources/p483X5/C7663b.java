package p483X5;

import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p523Z5.InterfaceC8222i;
import p577c6.InterfaceC10142h;
import p597d6.InterfaceC18060i;
import p616e6.InterfaceC18243b;
import p635f6.InterfaceC18410d;
import p775n6.C20753b;

/* JADX INFO: renamed from: X5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7663b {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC18060i> f26138a;

    /* JADX INFO: renamed from: b */
    public final List<Pair<InterfaceC18410d<? extends Object, ? extends Object>, Class<? extends Object>>> f26139b;

    /* JADX INFO: renamed from: c */
    public final List<Pair<InterfaceC18243b<? extends Object>, Class<? extends Object>>> f26140c;

    /* JADX INFO: renamed from: d */
    public final List<Pair<InterfaceC10142h.a<? extends Object>, Class<? extends Object>>> f26141d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC8222i.a> f26142e;

    /* JADX WARN: Multi-variable type inference failed */
    public C7663b(List<? extends InterfaceC18060i> list, List<? extends Pair<? extends InterfaceC18410d<? extends Object, ? extends Object>, ? extends Class<? extends Object>>> list2, List<? extends Pair<? extends InterfaceC18243b<? extends Object>, ? extends Class<? extends Object>>> list3, List<? extends Pair<? extends InterfaceC10142h.a<? extends Object>, ? extends Class<? extends Object>>> list4, List<? extends InterfaceC8222i.a> list5) {
        this.f26138a = list;
        this.f26139b = list2;
        this.f26140c = list3;
        this.f26141d = list4;
        this.f26142e = list5;
    }

    /* JADX INFO: renamed from: X5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f26143a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f26144b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f26145c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f26146d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f26147e;

        public a() {
            this.f26143a = new ArrayList();
            this.f26144b = new ArrayList();
            this.f26145c = new ArrayList();
            this.f26146d = new ArrayList();
            this.f26147e = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public final void m10201a(InterfaceC10142h.a aVar, Class cls) {
            this.f26146d.add(new Pair(aVar, cls));
        }

        /* JADX INFO: renamed from: b */
        public final void m10202b(InterfaceC18410d interfaceC18410d, Class cls) {
            this.f26144b.add(new Pair(interfaceC18410d, cls));
        }

        /* JADX INFO: renamed from: c */
        public final C7663b m10203c() {
            return new C7663b(C20753b.m27344a(this.f26143a), C20753b.m27344a(this.f26144b), C20753b.m27344a(this.f26145c), C20753b.m27344a(this.f26146d), C20753b.m27344a(this.f26147e));
        }

        public a(C7663b c7663b) {
            this.f26143a = C10083v.m14428O0(c7663b.f26138a);
            this.f26144b = C10083v.m14428O0(c7663b.f26139b);
            this.f26145c = C10083v.m14428O0(c7663b.f26140c);
            this.f26146d = C10083v.m14428O0(c7663b.f26141d);
            this.f26147e = C10083v.m14428O0(c7663b.f26142e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7663b() {
        C10085x c10085x = C10085x.f36819a;
        this(c10085x, c10085x, c10085x, c10085x, c10085x);
    }
}
