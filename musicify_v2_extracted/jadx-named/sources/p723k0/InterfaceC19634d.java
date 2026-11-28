package p723k0;

import com.google.android.exoplayer2.util.Log;
import p195J3.C2533x;

/* JADX INFO: renamed from: k0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19634d {

    /* JADX INFO: renamed from: a */
    public static final a f63344a = a.f63345a;

    /* JADX INFO: renamed from: k0.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f63345a = new a();

        /* JADX INFO: renamed from: b */
        public static final b f63346b = new b(0);
    }

    /* JADX INFO: renamed from: k0.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC19634d {

        /* JADX INFO: renamed from: b */
        public final int f63347b;

        /* JADX INFO: renamed from: c */
        public final int f63348c;

        public b() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f63347b == bVar.f63347b && this.f63348c == bVar.f63348c;
        }

        public final int hashCode() {
            return (this.f63347b * 31) + this.f63348c;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MultiLine(minHeightInLines=");
            sb2.append(this.f63347b);
            sb2.append(", maxHeightInLines=");
            return C2533x.m4043d(sb2, this.f63348c, ')');
        }

        public b(int i10) {
            this.f63347b = 1;
            this.f63348c = Log.LOG_LEVEL_OFF;
        }
    }

    /* JADX INFO: renamed from: k0.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC19634d {

        /* JADX INFO: renamed from: b */
        public static final c f63349b = new c();

        public final String toString() {
            return "TextFieldLineLimits.SingleLine";
        }
    }
}
