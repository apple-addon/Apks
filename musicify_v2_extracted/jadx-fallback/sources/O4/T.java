package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"TypeParameterUnusedInFormals"})
public final class T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.LinkedHashMap f14696b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f14697a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.lang.String a(java.lang.Class r3) {
                java.util.LinkedHashMap r0 = O4.T.f14696b
                java.lang.Object r1 = r0.get(r3)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto L3a
                java.lang.Class<O4.S$b> r1 = O4.S.b.class
                java.lang.annotation.Annotation r1 = r3.getAnnotation(r1)
                O4.S$b r1 = (O4.S.b) r1
                if (r1 == 0) goto L19
                java.lang.String r1 = r1.value()
                goto L1a
            L19:
                r1 = 0
            L1a:
                if (r1 == 0) goto L26
                int r2 = r1.length()
                if (r2 <= 0) goto L26
                r0.put(r3, r1)
                goto L3a
            L26:
                java.lang.String r3 = r3.getSimpleName()
                java.lang.String r0 = "No @Navigator.Name annotation found for "
                java.lang.String r3 = r0.concat(r3)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r3 = r3.toString()
                r0.<init>(r3)
                throw r0
            L3a:
                kotlin.jvm.internal.l.d(r1)
                return r1
        }
    }

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            O4.T.f14696b = r0
            return
    }

    public T() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f14697a = r0
            return
    }

    public final void a(O4.S r6) {
            r5 = this;
            java.lang.Class r0 = r6.getClass()
            java.lang.String r0 = O4.T.a.a(r0)
            int r1 = r0.length()
            if (r1 <= 0) goto L6e
            java.util.LinkedHashMap r5 = r5.f14697a
            java.lang.Object r1 = r5.get(r0)
            O4.S r1 = (O4.S) r1
            boolean r2 = kotlin.jvm.internal.l.c(r1, r6)
            if (r2 == 0) goto L1d
            return
        L1d:
            r2 = 0
            if (r1 == 0) goto L26
            boolean r3 = r1.f14695b
            r4 = 1
            if (r3 != r4) goto L26
            r2 = r4
        L26:
            java.lang.String r3 = "Navigator "
            if (r2 != 0) goto L50
            boolean r1 = r6.f14695b
            if (r1 != 0) goto L35
            java.lang.Object r5 = r5.put(r0, r6)
            O4.S r5 = (O4.S) r5
            return
        L35:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            r5.append(r6)
            java.lang.String r6 = " is already attached to another NavController"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L50:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            r5.append(r6)
            java.lang.String r6 = " is replacing an already attached "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L6e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "navigator name cannot be an empty string"
            r5.<init>(r6)
            throw r5
    }

    public final <T extends O4.S<?>> T b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.length()
            if (r0 <= 0) goto L24
            java.util.LinkedHashMap r2 = r2.f14697a
            java.lang.Object r2 = r2.get(r3)
            O4.S r2 = (O4.S) r2
            if (r2 == 0) goto L16
            return r2
        L16:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not find Navigator with name \""
            java.lang.String r1 = "\". You must call NavController.addNavigator() for each navigation type."
            java.lang.String r3 = F9.j.c(r0, r3, r1)
            r2.<init>(r3)
            throw r2
        L24:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "navigator name cannot be an empty string"
            r2.<init>(r3)
            throw r2
    }
}
