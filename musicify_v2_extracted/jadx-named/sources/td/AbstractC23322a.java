package td;

import de.AbstractC18125f;
import java.util.logging.Logger;
import p035Bd.C0358g;
import p798od.C21200r;
import p898ud.AbstractC23492g;
import p898ud.C23496k;

/* JADX INFO: renamed from: td.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23322a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC23322a f77988a;

    static {
        AbstractC23322a abstractC23322a;
        try {
            abstractC23322a = (AbstractC23322a) C0358g.m581e(C23323b.class, false);
        } catch (Throwable unused) {
            Logger.getLogger(AbstractC23322a.class.getName()).warning("Unable to load JDK7 types (annotations, java.nio.file.Path): no Java7 support added");
            abstractC23322a = null;
        }
        f77988a = abstractC23322a;
    }

    /* JADX INFO: renamed from: a */
    public abstract C21200r mo29629a(C23496k c23496k);

    /* JADX INFO: renamed from: b */
    public abstract Boolean mo29630b(AbstractC23492g abstractC23492g);

    /* JADX INFO: renamed from: c */
    public abstract C23324c mo29631c(Class cls);

    /* JADX INFO: renamed from: d */
    public abstract Boolean mo29632d(AbstractC18125f abstractC18125f);
}
