package p550ab;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p138G8.C1592m;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: ab.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8472f {

    /* JADX INFO: renamed from: ab.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public final String f29361a;

        /* JADX INFO: renamed from: b */
        public final List<MediaEntity> f29362b;

        /* JADX INFO: renamed from: c */
        public final String f29363c;

        /* JADX INFO: renamed from: d */
        public final boolean f29364d = true;

        public a(String str, String str2, List list) {
            this.f29361a = str;
            this.f29362b = list;
            this.f29363c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f29361a, aVar.f29361a) && C19981l.m26521c(this.f29362b, aVar.f29362b) && C19981l.m26521c(this.f29363c, aVar.f29363c) && this.f29364d == aVar.f29364d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f29364d) + C2448C.m3853a(C1363i.m2293d(this.f29361a.hashCode() * 31, 31, this.f29362b), 31, this.f29363c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ContentModule(title=");
            sb2.append(this.f29361a);
            sb2.append(", entities=");
            sb2.append(this.f29362b);
            sb2.append(", moduleType=");
            sb2.append(this.f29363c);
            sb2.append(", showSeeAll=");
            return C2501h.m3991b(sb2, this.f29364d, ")");
        }
    }

    /* JADX INFO: renamed from: ab.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public static final b f29365a = new b();
    }

    /* JADX INFO: renamed from: ab.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public final C8469c f29366a;

        public c(C8469c c8469c) {
            this.f29366a = c8469c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f29366a, ((c) obj).f29366a);
        }

        public final int hashCode() {
            return this.f29366a.hashCode();
        }

        public final String toString() {
            return "Header(data=" + this.f29366a + ")";
        }
    }

    /* JADX INFO: renamed from: ab.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public final int f29367a;

        public d(int i10) {
            this.f29367a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f29367a == ((d) obj).f29367a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f29367a);
        }

        public final String toString() {
            return C1592m.m2677b(this.f29367a, ")", new StringBuilder("PendingFollowRequests(count="));
        }
    }

    /* JADX INFO: renamed from: ab.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public final String f29368a;

        /* JADX INFO: renamed from: b */
        public final List<MediaEntity> f29369b;

        /* JADX INFO: renamed from: c */
        public final String f29370c;

        /* JADX INFO: renamed from: d */
        public final boolean f29371d = true;

        public e(String str, String str2, List list) {
            this.f29368a = str;
            this.f29369b = list;
            this.f29370c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C19981l.m26521c(this.f29368a, eVar.f29368a) && C19981l.m26521c(this.f29369b, eVar.f29369b) && C19981l.m26521c(this.f29370c, eVar.f29370c) && this.f29371d == eVar.f29371d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f29371d) + C2448C.m3853a(C1363i.m2293d(this.f29368a.hashCode() * 31, 31, this.f29369b), 31, this.f29370c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PeopleModule(title=");
            sb2.append(this.f29368a);
            sb2.append(", entities=");
            sb2.append(this.f29369b);
            sb2.append(", moduleType=");
            sb2.append(this.f29370c);
            sb2.append(", showSeeAll=");
            return C2501h.m3991b(sb2, this.f29371d, ")");
        }
    }

    /* JADX INFO: renamed from: ab.f$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC8472f {

        /* JADX INFO: renamed from: a */
        public static final f f29372a = new f();
    }
}
