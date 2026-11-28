package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends p113f2.d>> f57522b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<java.lang.Integer, java.util.ArrayList<p113f2.d>> f57523a;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p113f2.g.f57522b = r0
            java.lang.String r1 = "KeyAttribute"
            java.lang.Class<f2.e> r2 = p113f2.e.class
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L49
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.String r1 = "KeyPosition"
            java.lang.Class<f2.h> r2 = p113f2.h.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L49
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.String r1 = "KeyCycle"
            java.lang.Class<f2.f> r2 = p113f2.f.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L49
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.String r1 = "KeyTimeCycle"
            java.lang.Class<f2.j> r2 = p113f2.j.class
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.reflect.Constructor r2 = r2.getConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L49
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.String r1 = "KeyTrigger"
            java.lang.Class<f2.k> r2 = p113f2.k.class
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L49
            java.lang.reflect.Constructor r2 = r2.getConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L49
            r0.put(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L49
        L49:
            return
    }

    public g() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f57523a = r0
            return
    }

    public g(android.content.Context r6, android.content.res.XmlResourceParser r7) {
            r5 = this;
            r5.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.f57523a = r0
            int r0 = r7.getEventType()     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            r1 = 0
        Lf:
            r2 = 1
            if (r0 == r2) goto L9f
            r2 = 2
            if (r0 == r2) goto L28
            r2 = 3
            if (r0 == r2) goto L1a
            goto L90
        L1a:
            java.lang.String r0 = "KeyFrameSet"
            java.lang.String r2 = r7.getName()     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r0 == 0) goto L90
            goto L9f
        L28:
            java.lang.String r0 = r7.getName()     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            java.util.HashMap<java.lang.String, java.lang.reflect.Constructor<? extends f2.d>> r2 = p113f2.g.f57522b     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            boolean r3 = r2.containsKey(r0)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r3 == 0) goto L6d
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Exception -> L90
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2     // Catch: java.lang.Exception -> L90
            if (r2 == 0) goto L51
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L90
            java.lang.Object r0 = r2.newInstance(r0)     // Catch: java.lang.Exception -> L90
            f2.d r0 = (p113f2.d) r0     // Catch: java.lang.Exception -> L90
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r7)     // Catch: java.lang.Exception -> L4f
            r0.e(r6, r1)     // Catch: java.lang.Exception -> L4f
            r5.b(r0)     // Catch: java.lang.Exception -> L4f
        L4f:
            r1 = r0
            goto L90
        L51:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> L90
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L90
            r3.<init>()     // Catch: java.lang.Exception -> L90
            java.lang.String r4 = "Keymaker for "
            r3.append(r4)     // Catch: java.lang.Exception -> L90
            r3.append(r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = " not found"
            r3.append(r0)     // Catch: java.lang.Exception -> L90
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L90
            r2.<init>(r0)     // Catch: java.lang.Exception -> L90
            throw r2     // Catch: java.lang.Exception -> L90
        L6d:
            java.lang.String r2 = "CustomAttribute"
            boolean r2 = r0.equalsIgnoreCase(r2)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r2 == 0) goto L7f
            if (r1 == 0) goto L90
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r1.f57488d     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r0 == 0) goto L90
            androidx.constraintlayout.widget.a.d(r6, r7, r0)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            goto L90
        L7f:
            java.lang.String r2 = "CustomMethod"
            boolean r0 = r0.equalsIgnoreCase(r2)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r0 == 0) goto L90
            if (r1 == 0) goto L90
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r1.f57488d     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            if (r0 == 0) goto L90
            androidx.constraintlayout.widget.a.d(r6, r7, r0)     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
        L90:
            int r0 = r7.next()     // Catch: java.io.IOException -> L96 org.xmlpull.v1.XmlPullParserException -> L9b
            goto Lf
        L96:
            r5 = move-exception
            r5.printStackTrace()
            goto L9f
        L9b:
            r5 = move-exception
            r5.printStackTrace()
        L9f:
            return
    }

    public final void a(p113f2.n r4) {
            r3 = this;
            int r0 = r4.f57597c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<f2.d>> r3 = r3.f57523a
            java.lang.Object r0 = r3.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L15
            java.util.ArrayList<f2.d> r1 = r4.w
            r1.addAll(r0)
        L15:
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r3.get(r0)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto L51
            java.util.Iterator r3 = r3.iterator()
        L26:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.next()
            f2.d r0 = (p113f2.d) r0
            android.view.View r1 = r4.f57596b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            java.lang.String r1 = r1.f30220Y
            java.lang.String r2 = r0.f57487c
            if (r2 == 0) goto L48
            if (r1 != 0) goto L43
            goto L48
        L43:
            boolean r1 = r1.matches(r2)
            goto L49
        L48:
            r1 = 0
        L49:
            if (r1 == 0) goto L26
            java.util.ArrayList<f2.d> r1 = r4.w
            r1.add(r0)
            goto L26
        L51:
            return
    }

    public final void b(p113f2.d r3) {
            r2 = this;
            int r0 = r3.f57486b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.HashMap<java.lang.Integer, java.util.ArrayList<f2.d>> r2 = r2.f57523a
            boolean r0 = r2.containsKey(r0)
            if (r0 != 0) goto L1c
            int r0 = r3.f57486b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.put(r0, r1)
        L1c:
            int r0 = r3.f57486b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r2.get(r0)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L2d
            r2.add(r3)
        L2d:
            return
    }
}
