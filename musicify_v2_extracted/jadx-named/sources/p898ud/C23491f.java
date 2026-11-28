package p898ud;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;

/* JADX INFO: renamed from: ud.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23491f extends C23502q {

    /* JADX INFO: renamed from: d */
    public final C0128n f78517d;

    /* JADX INFO: renamed from: e */
    public final AbstractC22801f f78518e;

    /* JADX INFO: renamed from: ud.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC23483D f78519a;

        /* JADX INFO: renamed from: b */
        public final Field f78520b;

        /* JADX INFO: renamed from: c */
        public AbstractC23498m f78521c = AbstractC23498m.a.f78540b;

        public a(InterfaceC23483D interfaceC23483D, Field field) {
            this.f78519a = interfaceC23483D;
            this.f78520b = field;
        }
    }

    public C23491f(AbstractC21183a abstractC21183a, C0128n c0128n, AbstractC22801f abstractC22801f) {
        super(abstractC21183a);
        this.f78517d = c0128n;
        this.f78518e = abstractC21183a == null ? null : abstractC22801f;
    }

    /* JADX INFO: renamed from: e */
    public final Map m29768e(InterfaceC23483D interfaceC23483D, AbstractC21189g abstractC21189g) {
        AbstractC21189g abstractC21189gMo282r1 = abstractC21189g.mo282r1();
        if (abstractC21189gMo282r1 == null) {
            return null;
        }
        Map mapM29768e = m29768e(new InterfaceC23483D.a(this.f78517d, abstractC21189gMo282r1.mo281k1()), abstractC21189gMo282r1);
        Annotation[] annotationArr = C0358g.f1227a;
        for (Field field : abstractC21189g.f69047b.getDeclaredFields()) {
            if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
                if (mapM29768e == null) {
                    mapM29768e = new LinkedHashMap();
                }
                a aVar = new a(interfaceC23483D, field);
                if (this.f78567a != null) {
                    aVar.f78521c = m29791a(AbstractC23498m.a.f78540b, field.getDeclaredAnnotations());
                }
                mapM29768e.put(field.getName(), aVar);
            }
        }
        AbstractC22801f abstractC22801f = this.f78518e;
        if (abstractC22801f != null) {
            ((AbstractC22802g) abstractC22801f).f75999d.getClass();
        }
        return mapM29768e;
    }
}
