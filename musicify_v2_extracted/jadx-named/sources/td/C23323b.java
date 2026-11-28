package td;

import de.AbstractC18125f;
import java.beans.ConstructorProperties;
import java.beans.Transient;
import java.nio.file.Path;
import p798od.C21200r;
import p898ud.AbstractC23492g;
import p898ud.AbstractC23497l;
import p898ud.C23496k;

/* JADX INFO: renamed from: td.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23323b extends AbstractC23322a {
    @Override // td.AbstractC23322a
    /* JADX INFO: renamed from: a */
    public final C21200r mo29629a(C23496k c23496k) {
        ConstructorProperties constructorPropertiesMo24110P0;
        AbstractC23497l abstractC23497l = c23496k.f78535d;
        if (abstractC23497l == null || (constructorPropertiesMo24110P0 = abstractC23497l.mo24110P0(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesMo24110P0.value();
        int length = strArrValue.length;
        int i10 = c23496k.f78537f;
        if (i10 < length) {
            return C21200r.m27953a(strArrValue[i10]);
        }
        return null;
    }

    @Override // td.AbstractC23322a
    /* JADX INFO: renamed from: b */
    public final Boolean mo29630b(AbstractC23492g abstractC23492g) {
        Transient transientMo24110P0 = abstractC23492g.mo24110P0(Transient.class);
        if (transientMo24110P0 != null) {
            return Boolean.valueOf(transientMo24110P0.value());
        }
        return null;
    }

    @Override // td.AbstractC23322a
    /* JADX INFO: renamed from: c */
    public final C23324c mo29631c(Class cls) {
        if (Path.class.isAssignableFrom(cls)) {
            return new C23324c(Path.class);
        }
        return null;
    }

    @Override // td.AbstractC23322a
    /* JADX INFO: renamed from: d */
    public final Boolean mo29632d(AbstractC18125f abstractC18125f) {
        if (abstractC18125f.mo24110P0(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
