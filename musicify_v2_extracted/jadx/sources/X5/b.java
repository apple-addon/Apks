package X5;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<p074d6.i> f25789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Pair<p117f6.d<? extends Object, ? extends Object>, Class<? extends Object>>> f25790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Pair<p096e6.b<? extends Object>, Class<? extends Object>>> f25791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Pair<c6.h.a<? extends Object>, Class<? extends Object>>> f25792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Z5.i.a> f25793e;

    /* JADX WARN: Multi-variable type inference failed */
    public b(List<? extends p074d6.i> list, List<? extends Pair<? extends p117f6.d<? extends Object, ? extends Object>, ? extends Class<? extends Object>>> list2, List<? extends Pair<? extends p096e6.b<? extends Object>, ? extends Class<? extends Object>>> list3, List<? extends Pair<? extends c6.h.a<? extends Object>, ? extends Class<? extends Object>>> list4, List<? extends Z5.i.a> list5) {
        this.f25789a = list;
        this.f25790b = list2;
        this.f25791c = list3;
        this.f25792d = list4;
        this.f25793e = list5;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f25794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f25795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f25796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f25797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f25798e;

        public a() {
            this.f25794a = new ArrayList();
            this.f25795b = new ArrayList();
            this.f25796c = new ArrayList();
            this.f25797d = new ArrayList();
            this.f25798e = new ArrayList();
        }

        public final void a(c6.h.a aVar, Class cls) {
            this.f25797d.add(new Pair(aVar, cls));
        }

        public final void b(p117f6.d dVar, Class cls) {
            this.f25795b.add(new Pair(dVar, cls));
        }

        public final b c() {
            return new b(p276n6.b.a(this.f25794a), p276n6.b.a(this.f25795b), p276n6.b.a(this.f25796c), p276n6.b.a(this.f25797d), p276n6.b.a(this.f25798e));
        }

        public a(b bVar) {
            this.f25794a = v.O0(bVar.f25789a);
            this.f25795b = v.O0(bVar.f25790b);
            this.f25796c = v.O0(bVar.f25791c);
            this.f25797d = v.O0(bVar.f25792d);
            this.f25798e = v.O0(bVar.f25793e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        x xVar = x.f36258a;
        this(xVar, xVar, xVar, xVar, xVar);
    }
}
