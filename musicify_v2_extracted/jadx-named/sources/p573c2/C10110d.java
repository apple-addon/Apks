package p573c2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p439V1.C7025g;
import p593d2.C18040i;
import p593d2.C18046o;

/* JADX INFO: renamed from: c2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10110d {

    /* JADX INFO: renamed from: b */
    public int f36958b;

    /* JADX INFO: renamed from: c */
    public boolean f36959c;

    /* JADX INFO: renamed from: d */
    public final C10111e f36960d;

    /* JADX INFO: renamed from: e */
    public final a f36961e;

    /* JADX INFO: renamed from: f */
    public C10110d f36962f;

    /* JADX INFO: renamed from: i */
    public C7025g f36965i;

    /* JADX INFO: renamed from: a */
    public HashSet<C10110d> f36957a = null;

    /* JADX INFO: renamed from: g */
    public int f36963g = 0;

    /* JADX INFO: renamed from: h */
    public int f36964h = Integer.MIN_VALUE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: c2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BASELINE;
        public static final a BOTTOM;
        public static final a CENTER;
        public static final a CENTER_X;
        public static final a CENTER_Y;
        public static final a LEFT;
        public static final a NONE;
        public static final a RIGHT;
        public static final a TOP;

        static {
            a aVar = new a("NONE", 0);
            NONE = aVar;
            a aVar2 = new a("LEFT", 1);
            LEFT = aVar2;
            a aVar3 = new a("TOP", 2);
            TOP = aVar3;
            a aVar4 = new a("RIGHT", 3);
            RIGHT = aVar4;
            a aVar5 = new a("BOTTOM", 4);
            BOTTOM = aVar5;
            a aVar6 = new a("BASELINE", 5);
            BASELINE = aVar6;
            a aVar7 = new a("CENTER", 6);
            CENTER = aVar7;
            a aVar8 = new a("CENTER_X", 7);
            CENTER_X = aVar8;
            a aVar9 = new a("CENTER_Y", 8);
            CENTER_Y = aVar9;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C10110d(C10111e c10111e, a aVar) {
        this.f36960d = c10111e;
        this.f36961e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m14501a(C10110d c10110d, int i10) {
        m14502b(c10110d, i10, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14502b(C10110d c10110d, int i10, int i11, boolean z10) {
        if (c10110d == null) {
            m14510j();
            return true;
        }
        if (!z10 && !m14509i(c10110d)) {
            return false;
        }
        this.f36962f = c10110d;
        if (c10110d.f36957a == null) {
            c10110d.f36957a = new HashSet<>();
        }
        HashSet<C10110d> hashSet = this.f36962f.f36957a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f36963g = i10;
        this.f36964h = i11;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m14503c(int i10, C18046o c18046o, ArrayList arrayList) {
        HashSet<C10110d> hashSet = this.f36957a;
        if (hashSet != null) {
            Iterator<C10110d> it = hashSet.iterator();
            while (it.hasNext()) {
                C18040i.m24047a(it.next().f36960d, i10, arrayList, c18046o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m14504d() {
        if (this.f36959c) {
            return this.f36958b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m14505e() {
        C10110d c10110d;
        if (this.f36960d.f37011j0 == 8) {
            return 0;
        }
        int i10 = this.f36964h;
        return (i10 == Integer.MIN_VALUE || (c10110d = this.f36962f) == null || c10110d.f36960d.f37011j0 != 8) ? this.f36963g : i10;
    }

    /* JADX INFO: renamed from: f */
    public final C10110d m14506f() {
        a aVar = this.f36961e;
        int iOrdinal = aVar.ordinal();
        C10111e c10111e = this.f36960d;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c10111e.f36978M;
            case 2:
                return c10111e.f36979N;
            case 3:
                return c10111e.f36976K;
            case 4:
                return c10111e.f36977L;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m14507g() {
        HashSet<C10110d> hashSet = this.f36957a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C10110d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m14506f().m14508h()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14508h() {
        return this.f36962f != null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14509i(C10110d c10110d) {
        if (c10110d == null) {
            return false;
        }
        a aVar = this.f36961e;
        C10111e c10111e = c10110d.f36960d;
        a aVar2 = c10110d.f36961e;
        if (aVar2 == aVar) {
            return aVar != a.BASELINE || (c10111e.f36971F && this.f36960d.f36971F);
        }
        switch (aVar.ordinal()) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z10 = aVar2 == a.LEFT || aVar2 == a.RIGHT;
                if (c10111e instanceof C10114h) {
                    return z10 || aVar2 == a.CENTER_X;
                }
                return z10;
            case 2:
            case 4:
                boolean z11 = aVar2 == a.TOP || aVar2 == a.BOTTOM;
                if (c10111e instanceof C10114h) {
                    return z11 || aVar2 == a.CENTER_Y;
                }
                return z11;
            case 5:
                return (aVar2 == a.LEFT || aVar2 == a.RIGHT) ? false : true;
            case 6:
                return (aVar2 == a.BASELINE || aVar2 == a.CENTER_X || aVar2 == a.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m14510j() {
        HashSet<C10110d> hashSet;
        C10110d c10110d = this.f36962f;
        if (c10110d != null && (hashSet = c10110d.f36957a) != null) {
            hashSet.remove(this);
            if (this.f36962f.f36957a.size() == 0) {
                this.f36962f.f36957a = null;
            }
        }
        this.f36957a = null;
        this.f36962f = null;
        this.f36963g = 0;
        this.f36964h = Integer.MIN_VALUE;
        this.f36959c = false;
        this.f36958b = 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m14511k() {
        C7025g c7025g = this.f36965i;
        if (c7025g == null) {
            this.f36965i = new C7025g(C7025g.a.UNRESTRICTED);
        } else {
            c7025g.m9524g();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m14512l(int i10) {
        this.f36958b = i10;
        this.f36959c = true;
    }

    public final String toString() {
        return this.f36960d.f37015l0 + ":" + this.f36961e.toString();
    }
}
