package p500Y2;

import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Y2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7898c {

    /* JADX INFO: renamed from: Y2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final String f26961a;

        public a(String str) {
            this.f26961a = str;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f26961a, ((a) obj).f26961a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f26961a.hashCode();
        }

        public final String toString() {
            return this.f26961a;
        }
    }

    /* JADX INFO: renamed from: Y2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {
        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            bVar.getClass();
            bVar.getClass();
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Map<a<? extends Object>, Object> mo10367a();
}
