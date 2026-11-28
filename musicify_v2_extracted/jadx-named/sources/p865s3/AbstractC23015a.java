package p865s3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: s3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23015a {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f76902a = new LinkedHashMap();

    /* JADX INFO: renamed from: s3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC23015a {

        /* JADX INFO: renamed from: b */
        public static final a f76903b = new a();

        @Override // p865s3.AbstractC23015a
        /* JADX INFO: renamed from: a */
        public final <T> T mo29348a(b<T> bVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
    }

    /* JADX INFO: renamed from: a */
    public abstract <T> T mo29348a(b<T> bVar);

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC23015a) && C19981l.m26521c(this.f76902a, ((AbstractC23015a) obj).f76902a);
    }

    public final int hashCode() {
        return this.f76902a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f76902a + ')';
    }
}
