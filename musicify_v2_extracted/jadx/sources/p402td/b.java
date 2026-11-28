package p402td;

import java.beans.ConstructorProperties;
import java.beans.Transient;
import java.nio.file.Path;
import p082de.AbstractC4927f;
import p303od.r;
import p422ud.g;
import p422ud.k;
import p422ud.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    @Override // p402td.a
    public final r a(k kVar) {
        ConstructorProperties constructorPropertiesP0;
        l lVar = kVar.f76783d;
        if (lVar == null || (constructorPropertiesP0 = lVar.P0(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] strArrValue = constructorPropertiesP0.value();
        int length = strArrValue.length;
        int i10 = kVar.f76785f;
        if (i10 < length) {
            return r.a(strArrValue[i10]);
        }
        return null;
    }

    @Override // p402td.a
    public final Boolean b(g gVar) {
        Transient transientP0 = gVar.P0(Transient.class);
        if (transientP0 != null) {
            return Boolean.valueOf(transientP0.value());
        }
        return null;
    }

    @Override // p402td.a
    public final c c(Class cls) {
        if (Path.class.isAssignableFrom(cls)) {
            return new c(Path.class);
        }
        return null;
    }

    @Override // p402td.a
    public final Boolean d(AbstractC4927f abstractC4927f) {
        if (abstractC4927f.P0(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }
}
