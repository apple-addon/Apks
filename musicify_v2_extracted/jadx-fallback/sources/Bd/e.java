package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static java.lang.Object a(p303od.g r4) {
            java.lang.Class<?> r0 = r4.f67370b
            java.lang.Class r1 = Bd.g.p(r0)
            r2 = 0
            if (r1 == 0) goto L71
            java.lang.Class r4 = java.lang.Integer.TYPE
            r0 = 0
            if (r1 != r4) goto L14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
        L14:
            java.lang.Class r4 = java.lang.Long.TYPE
            if (r1 != r4) goto L1d
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            return r4
        L1d:
            java.lang.Class r4 = java.lang.Boolean.TYPE
            if (r1 != r4) goto L24
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L24:
            java.lang.Class r4 = java.lang.Double.TYPE
            if (r1 != r4) goto L2f
            r0 = 0
            java.lang.Double r4 = java.lang.Double.valueOf(r0)
            return r4
        L2f:
            java.lang.Class r4 = java.lang.Float.TYPE
            if (r1 != r4) goto L39
            r4 = 0
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        L39:
            java.lang.Class r4 = java.lang.Byte.TYPE
            if (r1 != r4) goto L42
            java.lang.Byte r4 = java.lang.Byte.valueOf(r0)
            return r4
        L42:
            java.lang.Class r4 = java.lang.Short.TYPE
            if (r1 != r4) goto L4b
            java.lang.Short r4 = java.lang.Short.valueOf(r0)
            return r4
        L4b:
            java.lang.Class r4 = java.lang.Character.TYPE
            if (r1 != r4) goto L54
            java.lang.Character r4 = java.lang.Character.valueOf(r0)
            return r4
        L54:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Class "
            r0.<init>(r2)
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = " is not a primitive type"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L71:
            boolean r1 = r4.x1()
            if (r1 != 0) goto Lae
            boolean r1 = r4.Y0()
            if (r1 == 0) goto L7e
            goto Lae
        L7e:
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            if (r0 != r1) goto L85
            java.lang.String r4 = ""
            return r4
        L85:
            java.lang.Class<?> r4 = r4.f67370b
            java.lang.Class<java.util.Date> r0 = java.util.Date.class
            if (r4 == r0) goto La8
            boolean r0 = r0.isAssignableFrom(r4)
            if (r0 == 0) goto L92
            goto La8
        L92:
            java.lang.Class<java.util.Calendar> r0 = java.util.Calendar.class
            if (r4 == r0) goto L9f
            boolean r4 = r0.isAssignableFrom(r4)
            if (r4 == 0) goto L9d
            goto L9f
        L9d:
            r4 = 0
            return r4
        L9f:
            java.util.GregorianCalendar r4 = new java.util.GregorianCalendar
            r4.<init>()
            r4.setTimeInMillis(r2)
            return r4
        La8:
            java.util.Date r4 = new java.util.Date
            r4.<init>(r2)
            return r4
        Lae:
            hd.p$a r4 = hd.p.a.NON_EMPTY
            return r4
    }

    public static java.lang.String b(int r4, java.lang.String r5) {
            int r0 = r5.length()
            if (r0 != r4) goto L8
            r4 = 0
            return r4
        L8:
            char r1 = r5.charAt(r4)
            char r2 = java.lang.Character.toLowerCase(r1)
            if (r1 != r2) goto L17
            java.lang.String r4 = r5.substring(r4)
            return r4
        L17:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r3 = r0 - r4
            r1.<init>(r3)
            r1.append(r2)
        L21:
            int r4 = r4 + 1
            if (r4 >= r0) goto L37
            char r2 = r5.charAt(r4)
            char r3 = java.lang.Character.toLowerCase(r2)
            if (r2 != r3) goto L33
            r1.append(r5, r4, r0)
            goto L37
        L33:
            r1.append(r3)
            goto L21
        L37:
            java.lang.String r4 = r1.toString()
            return r4
    }

    public static java.lang.String c(p422ud.h r1, java.lang.String r2, boolean r3) {
            java.lang.String r0 = "is"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L23
            java.lang.reflect.Method r1 = r1.f76772e
            java.lang.Class r1 = r1.getReturnType()
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            if (r1 == r0) goto L16
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r1 != r0) goto L23
        L16:
            r1 = 2
            if (r3 == 0) goto L1e
            java.lang.String r1 = e(r1, r2)
            return r1
        L1e:
            java.lang.String r1 = b(r1, r2)
            return r1
        L23:
            r1 = 0
            return r1
    }

    public static java.lang.String d(p422ud.h r2, java.lang.String r3, boolean r4) {
            java.lang.String r0 = "get"
            boolean r0 = r3.startsWith(r0)
            r1 = 0
            if (r0 == 0) goto L84
            java.lang.String r0 = "getCallbacks"
            boolean r0 = r0.equals(r3)
            java.lang.reflect.Method r2 = r2.f76772e
            if (r0 == 0) goto L52
            java.lang.Class r2 = r2.getReturnType()
            boolean r0 = r2.isArray()
            if (r0 == 0) goto L77
            java.lang.Class r2 = r2.getComponentType()
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Package r2 = r2.getPackage()
            if (r2 != 0) goto L2b
            r2 = r1
            goto L2f
        L2b:
            java.lang.String r2 = r2.getName()
        L2f:
            if (r2 == 0) goto L77
            java.lang.String r0 = ".cglib"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L77
            java.lang.String r0 = "net.sf.cglib"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L84
            java.lang.String r0 = "org.hibernate.repackage.cglib"
            boolean r0 = r2.startsWith(r0)
            if (r0 != 0) goto L84
            java.lang.String r0 = "org.springframework.cglib"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L77
            goto L84
        L52:
            java.lang.String r0 = "getMetaClass"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L77
            java.lang.Class r2 = r2.getReturnType()
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Package r2 = r2.getPackage()
            if (r2 != 0) goto L68
            r2 = r1
            goto L6c
        L68:
            java.lang.String r2 = r2.getName()
        L6c:
            if (r2 == 0) goto L77
            java.lang.String r0 = "groovy.lang"
            boolean r2 = r2.startsWith(r0)
            if (r2 == 0) goto L77
            goto L84
        L77:
            r2 = 3
            if (r4 == 0) goto L7f
            java.lang.String r2 = e(r2, r3)
            return r2
        L7f:
            java.lang.String r2 = b(r2, r3)
            return r2
        L84:
            return r1
    }

    public static java.lang.String e(int r4, java.lang.String r5) {
            int r0 = r5.length()
            if (r0 != r4) goto L8
            r4 = 0
            return r4
        L8:
            char r1 = r5.charAt(r4)
            char r2 = java.lang.Character.toLowerCase(r1)
            if (r1 != r2) goto L17
            java.lang.String r4 = r5.substring(r4)
            return r4
        L17:
            int r1 = r4 + 1
            if (r1 >= r0) goto L2a
            char r3 = r5.charAt(r1)
            boolean r3 = java.lang.Character.isUpperCase(r3)
            if (r3 == 0) goto L2a
            java.lang.String r4 = r5.substring(r4)
            return r4
        L2a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r4 = r0 - r4
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r5, r1, r0)
            java.lang.String r4 = r3.toString()
            return r4
    }
}
