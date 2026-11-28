package p402td;

import Bd.g;
import java.util.logging.Logger;
import p082de.AbstractC4927f;
import p303od.r;
import p422ud.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f76243a;

    static {
        a aVar;
        try {
            aVar = (a) g.e(b.class, false);
        } catch (Throwable unused) {
            Logger.getLogger(a.class.getName()).warning("Unable to load JDK7 types (annotations, java.nio.file.Path): no Java7 support added");
            aVar = null;
        }
        f76243a = aVar;
    }

    public abstract r a(k kVar);

    public abstract Boolean b(p422ud.g gVar);

    public abstract c c(Class cls);

    public abstract Boolean d(AbstractC4927f abstractC4927f);
}
