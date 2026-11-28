package p013ab;

import F9.i;
import G8.m;
import J3.C;
import J3.C1340h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<MediaEntity> f28951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f28952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f28953d = true;

        public a(String str, String str2, List list) {
            this.f28950a = str;
            this.f28951b = list;
            this.f28952c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f28950a, aVar.f28950a) && l.c(this.f28951b, aVar.f28951b) && l.c(this.f28952c, aVar.f28952c) && this.f28953d == aVar.f28953d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f28953d) + C.a(i.d(this.f28950a.hashCode() * 31, 31, this.f28951b), 31, this.f28952c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ContentModule(title=");
            sb2.append(this.f28950a);
            sb2.append(", entities=");
            sb2.append(this.f28951b);
            sb2.append(", moduleType=");
            sb2.append(this.f28952c);
            sb2.append(", showSeeAll=");
            return C1340h.b(sb2, this.f28953d, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28954a = new b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p013ab.c f28955a;

        public c(p013ab.c cVar) {
            this.f28955a = cVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && l.c(this.f28955a, ((c) obj).f28955a);
        }

        public final int hashCode() {
            return this.f28955a.hashCode();
        }

        public final String toString() {
            return "Header(data=" + this.f28955a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28956a;

        public d(int i10) {
            this.f28956a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f28956a == ((d) obj).f28956a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f28956a);
        }

        public final String toString() {
            return m.b(this.f28956a, ")", new StringBuilder("PendingFollowRequests(count="));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<MediaEntity> f28958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f28959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f28960d = true;

        public e(String str, String str2, List list) {
            this.f28957a = str;
            this.f28958b = list;
            this.f28959c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return l.c(this.f28957a, eVar.f28957a) && l.c(this.f28958b, eVar.f28958b) && l.c(this.f28959c, eVar.f28959c) && this.f28960d == eVar.f28960d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f28960d) + C.a(i.d(this.f28957a.hashCode() * 31, 31, this.f28958b), 31, this.f28959c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PeopleModule(title=");
            sb2.append(this.f28957a);
            sb2.append(", entities=");
            sb2.append(this.f28958b);
            sb2.append(", moduleType=");
            sb2.append(this.f28959c);
            sb2.append(", showSeeAll=");
            return C1340h.b(sb2, this.f28960d, ")");
        }
    }

    /* JADX INFO: renamed from: ab.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0334f extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0334f f28961a = new C0334f();
    }
}
