package Wi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: Wi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2673d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<Object, Object> f25085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap<x, List<Object>> f25086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f25087c;

    /* JADX INFO: renamed from: Wi.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends b {
        public a(x xVar) {
            super(xVar);
        }

        public final k c(int i10, p087dj.b bVar, Ji.b bVar2) {
            x xVar = new x(this.f25089a.f25152a + '@' + i10);
            C2673d c2673d = C2673d.this;
            List<Object> arrayList = c2673d.f25086b.get(xVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c2673d.f25086b.put(xVar, arrayList);
            }
            return c2673d.f25085a.q(bVar, bVar2, arrayList);
        }
    }

    /* JADX INFO: renamed from: Wi.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements u.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f25089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<Object> f25090b = new ArrayList<>();

        public b(x xVar) {
            this.f25089a = xVar;
        }

        @Override // Wi.u.c
        public final void a() {
            ArrayList<Object> arrayList = this.f25090b;
            if (arrayList.isEmpty()) {
                return;
            }
            C2673d.this.f25086b.put(this.f25089a, arrayList);
        }

        @Override // Wi.u.c
        public final u.a b(p087dj.b bVar, Ji.b bVar2) {
            return C2673d.this.f25085a.q(bVar, bVar2, this.f25090b);
        }
    }

    public C2673d(e eVar, HashMap map, u uVar, HashMap map2) {
        this.f25085a = eVar;
        this.f25086b = map;
        this.f25087c = uVar;
    }

    public final a a(p087dj.f name, String str) {
        kotlin.jvm.internal.l.g(name, "name");
        String strE = name.e();
        kotlin.jvm.internal.l.f(strE, "asString(...)");
        return new a(new x(strE.concat(str)));
    }
}
