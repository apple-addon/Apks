package p888u1;

import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p559b1.C9743d;

/* JADX INFO: renamed from: u1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23397b {

    /* JADX INFO: renamed from: a */
    public final HashMap<b, WeakReference<a>> f78137a = new HashMap<>();

    /* JADX INFO: renamed from: u1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C9743d f78138a;

        /* JADX INFO: renamed from: b */
        public final int f78139b;

        public a(C9743d c9743d, int i10) {
            this.f78138a = c9743d;
            this.f78139b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f78138a, aVar.f78138a) && this.f78139b == aVar.f78139b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f78139b) + (this.f78138a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
            sb2.append(this.f78138a);
            sb2.append(", configFlags=");
            return C2533x.m4043d(sb2, this.f78139b, ')');
        }
    }

    /* JADX INFO: renamed from: u1.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Resources.Theme f78140a;

        /* JADX INFO: renamed from: b */
        public final int f78141b;

        public b(Resources.Theme theme, int i10) {
            this.f78140a = theme;
            this.f78141b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f78140a, bVar.f78140a) && this.f78141b == bVar.f78141b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f78141b) + (this.f78140a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Key(theme=");
            sb2.append(this.f78140a);
            sb2.append(", id=");
            return C2533x.m4043d(sb2, this.f78141b, ')');
        }
    }
}
