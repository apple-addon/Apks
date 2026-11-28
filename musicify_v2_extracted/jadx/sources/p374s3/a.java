package p374s3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f75176a = new LinkedHashMap();

    /* JADX INFO: renamed from: s3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0822a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0822a f75177b = new C0822a();

        @Override // p374s3.a
        public final <T> T a(b<T> bVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
    }

    public abstract <T> T a(b<T> bVar);

    public final boolean equals(Object obj) {
        return (obj instanceof a) && l.c(this.f75176a, ((a) obj).f75176a);
    }

    public final int hashCode() {
        return this.f75176a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f75176a + ')';
    }
}
