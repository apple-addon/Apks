package p149Gj;

import bi.AbstractC10062a;
import bi.AbstractC10064c;
import bi.C10076o;
import bi.C10083v;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import ki.C19951a;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p128Fj.C1475x;
import p698ii.C19217b;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: Gj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1720k implements InterfaceC1719j {

    /* JADX INFO: renamed from: a */
    public final Matcher f5601a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f5602b;

    /* JADX INFO: renamed from: c */
    public final b f5603c;

    /* JADX INFO: renamed from: d */
    public a f5604d;

    /* JADX INFO: renamed from: Gj.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10064c<String> {
        public a() {
        }

        @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // bi.AbstractC10062a
        /* JADX INFO: renamed from: d */
        public final int mo822d() {
            return C1720k.this.f5601a.groupCount() + 1;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            String strGroup = C1720k.this.f5601a.group(i10);
            return strGroup == null ? "" : strGroup;
        }

        @Override // bi.AbstractC10064c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // bi.AbstractC10064c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: Gj.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC10062a<C1717h> implements InterfaceC1718i {
        public b() {
        }

        @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof C1717h) {
                return super.contains((C1717h) obj);
            }
            return false;
        }

        @Override // bi.AbstractC10062a
        /* JADX INFO: renamed from: d */
        public final int mo822d() {
            return C1720k.this.f5601a.groupCount() + 1;
        }

        /* JADX INFO: renamed from: e */
        public final C1717h m2933e(int i10) {
            C1720k c1720k = C1720k.this;
            Matcher matcher = c1720k.f5601a;
            C23535f c23535fM29866n = C23539j.m29866n(matcher.start(i10), matcher.end(i10));
            if (c23535fM29866n.f78732a < 0) {
                return null;
            }
            String strGroup = c1720k.f5601a.group(i10);
            C19981l.m26524f(strGroup, "group(...)");
            return new C1717h(strGroup, c23535fM29866n);
        }

        @Override // bi.AbstractC10062a, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<C1717h> iterator() {
            return new C1475x.a(C1471t.m2516H(C10083v.m14430Q(C10076o.m14388r(this)), new C1721l(this, 0)));
        }

        @Override // p149Gj.InterfaceC1718i
        /* JADX INFO: renamed from: v */
        public final C1717h mo2930v(String str) {
            C19951a c19951a = C19217b.f61469a;
            Matcher matcher = C1720k.this.f5601a;
            c19951a.getClass();
            int iStart = matcher.start(str);
            C23535f c23535f = new C23535f(iStart, matcher.end(str) - 1, 1);
            if (iStart < 0) {
                return null;
            }
            String strGroup = matcher.group(str);
            C19981l.m26524f(strGroup, "group(...)");
            return new C1717h(strGroup, c23535f);
        }
    }

    public C1720k(Matcher matcher, CharSequence input) {
        C19981l.m26525g(input, "input");
        this.f5601a = matcher;
        this.f5602b = input;
        this.f5603c = new b();
    }

    @Override // p149Gj.InterfaceC1719j
    /* JADX INFO: renamed from: a */
    public final C23535f mo2931a() {
        Matcher matcher = this.f5601a;
        return C23539j.m29866n(matcher.start(), matcher.end());
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m2932b() {
        if (this.f5604d == null) {
            this.f5604d = new a();
        }
        a aVar = this.f5604d;
        C19981l.m26522d(aVar);
        return aVar;
    }

    @Override // p149Gj.InterfaceC1719j
    public final String getValue() {
        String strGroup = this.f5601a.group();
        C19981l.m26524f(strGroup, "group(...)");
        return strGroup;
    }

    @Override // p149Gj.InterfaceC1719j
    public final C1720k next() {
        Matcher matcher = this.f5601a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f5602b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        C19981l.m26524f(matcher2, "matcher(...)");
        return C1725p.m2944d(matcher2, iEnd, charSequence);
    }
}
