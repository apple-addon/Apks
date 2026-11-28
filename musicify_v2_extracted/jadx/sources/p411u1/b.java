package p411u1;

import J3.C1366x;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import p025b1.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<C0833b, WeakReference<a>> f76391a = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f76392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76393b;

        public a(d dVar, int i10) {
            this.f76392a = dVar;
            this.f76393b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f76392a, aVar.f76392a) && this.f76393b == aVar.f76393b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f76393b) + (this.f76392a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
            sb2.append(this.f76392a);
            sb2.append(", configFlags=");
            return C1366x.d(sb2, this.f76393b, ')');
        }
    }

    /* JADX INFO: renamed from: u1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0833b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources.Theme f76394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f76395b;

        public C0833b(Resources.Theme theme, int i10) {
            this.f76394a = theme;
            this.f76395b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0833b)) {
                return false;
            }
            C0833b c0833b = (C0833b) obj;
            return l.c(this.f76394a, c0833b.f76394a) && this.f76395b == c0833b.f76395b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f76395b) + (this.f76394a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Key(theme=");
            sb2.append(this.f76394a);
            sb2.append(", id=");
            return C1366x.d(sb2, this.f76395b, ')');
        }
    }
}
