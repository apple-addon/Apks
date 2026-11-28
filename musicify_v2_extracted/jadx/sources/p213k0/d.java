package p213k0;

import J3.C1366x;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f61742a = a.f61743a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f61743a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f61744b = new b(0);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61746c;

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
            return this.f61745b == bVar.f61745b && this.f61746c == bVar.f61746c;
        }

        public final int hashCode() {
            return (this.f61745b * 31) + this.f61746c;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MultiLine(minHeightInLines=");
            sb2.append(this.f61745b);
            sb2.append(", maxHeightInLines=");
            return C1366x.d(sb2, this.f61746c, ')');
        }

        public b(int i10) {
            this.f61745b = 1;
            this.f61746c = Log.LOG_LEVEL_OFF;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f61747b = new c();

        public final String toString() {
            return "TextFieldLineLimits.SingleLine";
        }
    }
}
