package p402td;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends p402td.a {
    public b() {
            r0 = this;
            r0.<init>()
            java.lang.Class<java.beans.Transient> r0 = java.beans.Transient.class
            java.lang.Class<java.beans.ConstructorProperties> r0 = java.beans.ConstructorProperties.class
            return
    }

    @Override // p402td.a
    public final p303od.r a(p422ud.k r2) {
            r1 = this;
            ud.l r1 = r2.f76783d
            if (r1 == 0) goto L1e
            java.lang.Class<java.beans.ConstructorProperties> r0 = java.beans.ConstructorProperties.class
            java.lang.annotation.Annotation r1 = r1.P0(r0)
            java.beans.ConstructorProperties r1 = (java.beans.ConstructorProperties) r1
            if (r1 == 0) goto L1e
            java.lang.String[] r1 = r1.value()
            int r0 = r1.length
            int r2 = r2.f76785f
            if (r2 >= r0) goto L1e
            r1 = r1[r2]
            od.r r1 = p303od.r.a(r1)
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // p402td.a
    public final java.lang.Boolean b(p422ud.g r1) {
            r0 = this;
            java.lang.Class<java.beans.Transient> r0 = java.beans.Transient.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            java.beans.Transient r0 = (java.beans.Transient) r0
            if (r0 == 0) goto L13
            boolean r0 = r0.value()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p402td.a
    public final p402td.c c(java.lang.Class r1) {
            r0 = this;
            java.lang.Class<java.nio.file.Path> r0 = java.nio.file.Path.class
            boolean r0 = r0.isAssignableFrom(r1)
            if (r0 == 0) goto L10
            td.c r0 = new td.c
            java.lang.Class<java.nio.file.Path> r1 = java.nio.file.Path.class
            r0.<init>(r1)
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p402td.a
    public final java.lang.Boolean d(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<java.beans.ConstructorProperties> r0 = java.beans.ConstructorProperties.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            java.beans.ConstructorProperties r0 = (java.beans.ConstructorProperties) r0
            if (r0 == 0) goto Ld
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Ld:
            r0 = 0
            return r0
    }
}
