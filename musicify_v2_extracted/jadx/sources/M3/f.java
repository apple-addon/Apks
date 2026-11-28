package M3;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p509z3.C7053p;
import p509z3.I;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f12099p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Uri> f12100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<c> f12101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a> f12102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<a> f12103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<a> f12104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<a> f12105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f12106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<r> f12107k;
    public final Map<String, String> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<C7053p> f12108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<b> f12109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f12110o;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f12111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f12112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12114d;

        public a(Uri uri, r rVar, String str, String str2) {
            this.f12111a = uri;
            this.f12112b = rVar;
            this.f12113c = str;
            this.f12114d = str2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12118d;

        public b(String str, String str2, String str3, String str4) {
            this.f12115a = str;
            this.f12116b = str2;
            this.f12117c = str3;
            this.f12118d = str4;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f12119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f12120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f12123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f12124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f12125g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f12126h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f12127i;

        public c(Uri uri, r rVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f12119a = uri;
            this.f12120b = rVar;
            this.f12121c = str;
            this.f12122d = str2;
            this.f12123e = str3;
            this.f12124f = str4;
            this.f12125g = str5;
            this.f12126h = str6;
            this.f12127i = str7;
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        f12099p = new f(list, list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(List list, List list2) {
        List list3 = Collections.EMPTY_LIST;
        this("", list3, list, list3, list3, list3, list3, null, list2, false, Collections.EMPTY_MAP, list3, list3, C.TIME_UNSET);
    }

    public static void a(ArrayList arrayList, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f12111a;
            if (uri != null && !arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList b(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                I i13 = (I) list2.get(i12);
                if (i13.f86487b == i10 && i13.f86488c == i11) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // Q3.a
    public final g copy(List list) {
        ArrayList arrayListB = b(this.f12101e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new f(this.f12128a, this.f12129b, arrayListB, list2, b(this.f12103g, 1, list), b(this.f12104h, 2, list), list2, this.f12106j, this.f12107k, this.f12130c, this.l, this.f12108m, this.f12109n, this.f12110o);
    }

    public f(String str, List<String> list, List<c> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, r rVar, List<r> list7, boolean z10, Map<String, String> map, List<C7053p> list8, List<b> list9, long j10) {
        super(str, list, z10);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Uri uri = list2.get(i10).f12119a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        a(arrayList, list3);
        a(arrayList, list4);
        a(arrayList, list5);
        a(arrayList, list6);
        this.f12100d = Collections.unmodifiableList(arrayList);
        this.f12101e = Collections.unmodifiableList(list2);
        this.f12102f = Collections.unmodifiableList(list3);
        this.f12103g = Collections.unmodifiableList(list4);
        this.f12104h = Collections.unmodifiableList(list5);
        this.f12105i = Collections.unmodifiableList(list6);
        this.f12106j = rVar;
        this.f12107k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.l = Collections.unmodifiableMap(map);
        this.f12108m = Collections.unmodifiableList(list8);
        this.f12109n = Collections.unmodifiableList(list9);
        this.f12110o = j10;
    }
}
