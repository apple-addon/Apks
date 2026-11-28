package p256M3;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p987z3.C25708I;
import p987z3.C25737p;
import p987z3.C25739r;

/* JADX INFO: renamed from: M3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3604f extends AbstractC3605g {

    /* JADX INFO: renamed from: p */
    public static final C3604f f12247p;

    /* JADX INFO: renamed from: d */
    public final List<Uri> f12248d;

    /* JADX INFO: renamed from: e */
    public final List<c> f12249e;

    /* JADX INFO: renamed from: f */
    public final List<a> f12250f;

    /* JADX INFO: renamed from: g */
    public final List<a> f12251g;

    /* JADX INFO: renamed from: h */
    public final List<a> f12252h;

    /* JADX INFO: renamed from: i */
    public final List<a> f12253i;

    /* JADX INFO: renamed from: j */
    public final C25739r f12254j;

    /* JADX INFO: renamed from: k */
    public final List<C25739r> f12255k;

    /* JADX INFO: renamed from: l */
    public final Map<String, String> f12256l;

    /* JADX INFO: renamed from: m */
    public final List<C25737p> f12257m;

    /* JADX INFO: renamed from: n */
    public final List<b> f12258n;

    /* JADX INFO: renamed from: o */
    public final long f12259o;

    /* JADX INFO: renamed from: M3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Uri f12260a;

        /* JADX INFO: renamed from: b */
        public final C25739r f12261b;

        /* JADX INFO: renamed from: c */
        public final String f12262c;

        /* JADX INFO: renamed from: d */
        public final String f12263d;

        public a(Uri uri, C25739r c25739r, String str, String str2) {
            this.f12260a = uri;
            this.f12261b = c25739r;
            this.f12262c = str;
            this.f12263d = str2;
        }
    }

    /* JADX INFO: renamed from: M3.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f12264a;

        /* JADX INFO: renamed from: b */
        public final String f12265b;

        /* JADX INFO: renamed from: c */
        public final String f12266c;

        /* JADX INFO: renamed from: d */
        public final String f12267d;

        public b(String str, String str2, String str3, String str4) {
            this.f12264a = str;
            this.f12265b = str2;
            this.f12266c = str3;
            this.f12267d = str4;
        }
    }

    /* JADX INFO: renamed from: M3.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Uri f12268a;

        /* JADX INFO: renamed from: b */
        public final C25739r f12269b;

        /* JADX INFO: renamed from: c */
        public final String f12270c;

        /* JADX INFO: renamed from: d */
        public final String f12271d;

        /* JADX INFO: renamed from: e */
        public final String f12272e;

        /* JADX INFO: renamed from: f */
        public final String f12273f;

        /* JADX INFO: renamed from: g */
        public final String f12274g;

        /* JADX INFO: renamed from: h */
        public final String f12275h;

        /* JADX INFO: renamed from: i */
        public final String f12276i;

        public c(Uri uri, C25739r c25739r, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f12268a = uri;
            this.f12269b = c25739r;
            this.f12270c = str;
            this.f12271d = str2;
            this.f12272e = str3;
            this.f12273f = str4;
            this.f12274g = str5;
            this.f12275h = str6;
            this.f12276i = str7;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        f12247p = new C3604f(list, list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3604f(List list, List list2) {
        List list3 = Collections.EMPTY_LIST;
        this("", list3, list, list3, list3, list3, list3, null, list2, false, Collections.EMPTY_MAP, list3, list3, C16311C.TIME_UNSET);
    }

    /* JADX INFO: renamed from: a */
    public static void m5602a(ArrayList arrayList, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f12260a;
            if (uri != null && !arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m5603b(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                C25708I c25708i = (C25708I) list2.get(i12);
                if (c25708i.f88406b == i10 && c25708i.f88407c == i11) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // p339Q3.InterfaceC4725a
    public final AbstractC3605g copy(List list) {
        ArrayList arrayListM5603b = m5603b(this.f12249e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new C3604f(this.f12277a, this.f12278b, arrayListM5603b, list2, m5603b(this.f12251g, 1, list), m5603b(this.f12252h, 2, list), list2, this.f12254j, this.f12255k, this.f12279c, this.f12256l, this.f12257m, this.f12258n, this.f12259o);
    }

    public C3604f(String str, List<String> list, List<c> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, C25739r c25739r, List<C25739r> list7, boolean z10, Map<String, String> map, List<C25737p> list8, List<b> list9, long j10) {
        super(str, list, z10);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Uri uri = list2.get(i10).f12268a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m5602a(arrayList, list3);
        m5602a(arrayList, list4);
        m5602a(arrayList, list5);
        m5602a(arrayList, list6);
        this.f12248d = Collections.unmodifiableList(arrayList);
        this.f12249e = Collections.unmodifiableList(list2);
        this.f12250f = Collections.unmodifiableList(list3);
        this.f12251g = Collections.unmodifiableList(list4);
        this.f12252h = Collections.unmodifiableList(list5);
        this.f12253i = Collections.unmodifiableList(list6);
        this.f12254j = c25739r;
        this.f12255k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f12256l = Collections.unmodifiableMap(map);
        this.f12257m = Collections.unmodifiableList(list8);
        this.f12258n = Collections.unmodifiableList(list9);
        this.f12259o = j10;
    }
}
