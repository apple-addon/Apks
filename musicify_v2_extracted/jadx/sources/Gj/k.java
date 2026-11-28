package Gj;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import p042bi.AbstractC3137a;
import p042bi.AbstractC3139c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f5555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f5556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f5558d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3139c<String> {
        public a() {
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
            return k.this.f5555a.groupCount() + 1;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            String strGroup = k.this.f5555a.group(i10);
            return strGroup == null ? "" : strGroup;
        }

        @Override // p042bi.AbstractC3139c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // p042bi.AbstractC3139c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC3137a<h> implements i {
        public b() {
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof h) {
                return super.contains((h) obj);
            }
            return false;
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
            return k.this.f5555a.groupCount() + 1;
        }

        public final h e(int i10) {
            k kVar = k.this;
            Matcher matcher = kVar.f5555a;
            p425ui.f fVarN = p425ui.j.n(matcher.start(i10), matcher.end(i10));
            if (fVarN.f76976a < 0) {
                return null;
            }
            String strGroup = kVar.f5555a.group(i10);
            kotlin.jvm.internal.l.f(strGroup, "group(...)");
            return new h(strGroup, fVarN);
        }

        @Override // p042bi.AbstractC3137a, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<h> iterator() {
            return new Fj.x.a(Fj.t.H(p042bi.v.Q(p042bi.o.r(this)), new l(this, 0)));
        }

        @Override // Gj.i
        public final h v(String str) {
            p231ki.a aVar = p189ii.b.f59901a;
            Matcher matcher = k.this.f5555a;
            aVar.getClass();
            int iStart = matcher.start(str);
            p425ui.f fVar = new p425ui.f(iStart, matcher.end(str) - 1, 1);
            if (iStart < 0) {
                return null;
            }
            String strGroup = matcher.group(str);
            kotlin.jvm.internal.l.f(strGroup, "group(...)");
            return new h(strGroup, fVar);
        }
    }

    public k(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.l.g(input, "input");
        this.f5555a = matcher;
        this.f5556b = input;
        this.f5557c = new b();
    }

    @Override // Gj.j
    public final p425ui.f a() {
        Matcher matcher = this.f5555a;
        return p425ui.j.n(matcher.start(), matcher.end());
    }

    public final List<String> b() {
        if (this.f5558d == null) {
            this.f5558d = new a();
        }
        a aVar = this.f5558d;
        kotlin.jvm.internal.l.d(aVar);
        return aVar;
    }

    @Override // Gj.j
    public final String getValue() {
        String strGroup = this.f5555a.group();
        kotlin.jvm.internal.l.f(strGroup, "group(...)");
        return strGroup;
    }

    @Override // Gj.j
    public final k next() {
        Matcher matcher = this.f5555a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f5556b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.l.f(matcher2, "matcher(...)");
        return p.d(matcher2, iEnd, charSequence);
    }
}
