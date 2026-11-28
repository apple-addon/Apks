package p152h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f58951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f58952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashMap f58953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f58954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.util.LinkedHashMap f58955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap f58956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f58957g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p152h.b<O> f58958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p171i.a<?, O> f58959b;

        public a(p171i.a r2, p152h.b r3) {
                r1 = this;
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "contract"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f58958a = r3
                r1.f58959b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.AbstractC2922u f58960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f58961b;

        public b(androidx.lifecycle.AbstractC2922u r1) {
                r0 = this;
                r0.<init>()
                r0.f58960a = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f58961b = r1
                return
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58951a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58952b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58953c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f58954d = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58955e = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58956f = r0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f58957g = r0
            return
    }

    public final boolean a(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f58951a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r3 = 0
            return r3
        L10:
            java.util.LinkedHashMap r0 = r3.f58955e
            java.lang.Object r0 = r0.get(r4)
            h.e$a r0 = (h.e.a) r0
            if (r0 == 0) goto L1d
            h.b<O> r1 = r0.f58958a
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 == 0) goto L37
            java.util.ArrayList r1 = r3.f58954d
            boolean r2 = r1.contains(r4)
            if (r2 == 0) goto L37
            h.b<O> r3 = r0.f58958a
            i.a<?, O> r0 = r0.f58959b
            java.lang.Object r5 = r0.c(r5, r6)
            r3.c(r5)
            r1.remove(r4)
            goto L46
        L37:
            java.util.LinkedHashMap r0 = r3.f58956f
            r0.remove(r4)
            h.a r0 = new h.a
            r0.<init>(r5, r6)
            android.os.Bundle r3 = r3.f58957g
            r3.putParcelable(r4, r0)
        L46:
            r3 = 1
            return r3
    }

    public abstract void b(int r1, p171i.a r2, java.lang.Object r3, k2.d.a r4);

    public final p152h.g c(java.lang.String r4, androidx.lifecycle.C r5, p171i.a r6, p152h.b r7) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "contract"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r7, r0)
            androidx.lifecycle.u r0 = r5.getLifecycle()
            androidx.lifecycle.u$b r1 = r0.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r1 = r1.a(r2)
            if (r1 != 0) goto L49
            r3.e(r4)
            java.util.LinkedHashMap r5 = r3.f58953c
            java.lang.Object r1 = r5.get(r4)
            h.e$b r1 = (h.e.b) r1
            if (r1 != 0) goto L31
            h.e$b r1 = new h.e$b
            r1.<init>(r0)
        L31:
            h.d r0 = new h.d
            r0.<init>(r3, r4, r7, r6)
            androidx.lifecycle.u r7 = r1.f58960a
            r7.a(r0)
            java.util.ArrayList r7 = r1.f58961b
            r7.add(r0)
            r5.put(r4, r1)
            h.g r5 = new h.g
            r5.<init>(r3, r4, r6)
            return r5
        L49:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "LifecycleOwner "
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r4 = " is attempting to register while current state is "
            r3.append(r4)
            androidx.lifecycle.u$b r4 = r0.b()
            r3.append(r4)
            java.lang.String r4 = ". LifecycleOwners must call register before they are STARTED."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final p152h.h d(java.lang.String r3, p171i.a r4, p152h.b r5) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.e(r3)
            java.util.LinkedHashMap r0 = r2.f58955e
            h.e$a r1 = new h.e$a
            r1.<init>(r4, r5)
            r0.put(r3, r1)
            java.util.LinkedHashMap r0 = r2.f58956f
            boolean r1 = r0.containsKey(r3)
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.get(r3)
            r0.remove(r3)
            r5.c(r1)
        L24:
            android.os.Bundle r0 = r2.f58957g
            java.lang.Class<h.a> r1 = p152h.a.class
            java.lang.Object r1 = p352r2.b.a(r0, r3, r1)
            h.a r1 = (p152h.a) r1
            if (r1 == 0) goto L3e
            r0.remove(r3)
            int r0 = r1.f58945a
            android.content.Intent r1 = r1.f58946b
            java.lang.Object r0 = r4.c(r0, r1)
            r5.c(r0)
        L3e:
            h.h r5 = new h.h
            r5.<init>(r2, r3, r4)
            return r5
    }

    public final void e(java.lang.String r6) {
            r5 = this;
            java.util.LinkedHashMap r0 = r5.f58952b
            java.lang.Object r1 = r0.get(r6)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Lb
            return
        Lb:
            h.f r1 = p152h.f.f58962a
            Fj.i r1 = Fj.p.w(r1)
            Fj.a r1 = (Fj.a) r1
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L46
            java.lang.Object r2 = r1.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r3 = r2.intValue()
            java.util.LinkedHashMap r4 = r5.f58951a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r4.containsKey(r3)
            if (r3 != 0) goto L17
            int r5 = r2.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r4.put(r1, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.put(r6, r5)
            return
        L46:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Sequence contains no element matching the predicate."
            r5.<init>(r6)
            throw r5
    }

    public final void f(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.ArrayList r0 = r5.f58954d
            boolean r0 = r0.contains(r6)
            if (r0 != 0) goto L1c
            java.util.LinkedHashMap r0 = r5.f58952b
            java.lang.Object r0 = r0.remove(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1c
            java.util.LinkedHashMap r1 = r5.f58951a
            r1.remove(r0)
        L1c:
            java.util.LinkedHashMap r0 = r5.f58955e
            r0.remove(r6)
            java.util.LinkedHashMap r0 = r5.f58956f
            boolean r1 = r0.containsKey(r6)
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.get(r6)
            java.util.Objects.toString(r1)
            r0.remove(r6)
        L33:
            android.os.Bundle r0 = r5.f58957g
            boolean r1 = r0.containsKey(r6)
            if (r1 == 0) goto L49
            java.lang.Class<h.a> r1 = p152h.a.class
            java.lang.Object r1 = p352r2.b.a(r0, r6, r1)
            h.a r1 = (p152h.a) r1
            java.util.Objects.toString(r1)
            r0.remove(r6)
        L49:
            java.util.LinkedHashMap r5 = r5.f58953c
            java.lang.Object r0 = r5.get(r6)
            h.e$b r0 = (h.e.b) r0
            if (r0 == 0) goto L71
            java.util.ArrayList r1 = r0.f58961b
            java.util.Iterator r2 = r1.iterator()
        L59:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r2.next()
            androidx.lifecycle.A r3 = (androidx.lifecycle.A) r3
            androidx.lifecycle.u r4 = r0.f58960a
            r4.d(r3)
            goto L59
        L6b:
            r1.clear()
            r5.remove(r6)
        L71:
            return
    }
}
