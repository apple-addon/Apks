package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final p303od.g a(java.lang.Class r2, p303od.g r3) {
            r1 = this;
            java.lang.Class<?> r0 = r3.f67370b
            if (r0 != r2) goto L5
            return r3
        L5:
            qd.f r1 = r1.c()
            qd.a r1 = r1.f74283b
            Ad.n r1 = r1.f74271c
            od.g r1 = r1.g(r2, r3)
            return r1
    }

    public final Bd.h b(java.lang.Object r3) throws p303od.i {
            r2 = this;
            boolean r0 = r3 instanceof Bd.h
            if (r0 == 0) goto L7
            Bd.h r3 = (Bd.h) r3
            return r3
        L7:
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L53
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Class<Bd.h$a> r0 = Bd.h.a.class
            if (r3 == r0) goto L51
            boolean r0 = Bd.g.l(r3)
            if (r0 == 0) goto L18
            goto L51
        L18:
            java.lang.Class<Bd.h> r0 = Bd.h.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L34
            od.w r2 = (p303od.w) r2
            od.u r2 = r2.f67407a
            r2.e()
            od.n r0 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r2 = r2.g(r0)
            java.lang.Object r2 = Bd.g.e(r3, r2)
            Bd.h r2 = (Bd.h) r2
            return r2
        L34:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnnotationIntrospector returned Class "
            r0.<init>(r1)
            java.lang.String r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = "; expected Class<Converter>"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L51:
            r2 = 0
            return r2
        L53:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnnotationIntrospector returned Converter definition of type "
            r0.<init>(r1)
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = "; expected type Converter or Class<Converter> instead"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public abstract p342qd.f<?> c();
}
