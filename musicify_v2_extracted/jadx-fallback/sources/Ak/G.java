package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.reflect.Method, java.lang.Object> f626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.InterfaceC5166e.a f627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jk.u f628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<Ak.InterfaceC0954h.a> f629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<Ak.InterfaceC0951e.a> f630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.Executor f631f;

    public G(jk.InterfaceC5166e.a r2, jk.u r3, java.util.List r4, java.util.List r5, java.util.concurrent.Executor r6) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f626a = r0
            r1.f627b = r2
            r1.f628c = r3
            r1.f629d = r4
            r1.f630e = r5
            r1.f631f = r6
            return
    }

    public final Ak.InterfaceC0951e<?, ?> a(java.lang.reflect.Type r5, java.lang.annotation.Annotation[] r6) {
            r4 = this;
            java.lang.String r0 = "returnType == null"
            java.util.Objects.requireNonNull(r5, r0)
            java.lang.String r0 = "annotations == null"
            java.util.Objects.requireNonNull(r6, r0)
            r0 = 0
            java.util.List<Ak.e$a> r4 = r4.f630e
            int r0 = r4.indexOf(r0)
            int r0 = r0 + 1
            int r1 = r4.size()
            r2 = r0
        L18:
            if (r2 >= r1) goto L2a
            java.lang.Object r3 = r4.get(r2)
            Ak.e$a r3 = (Ak.InterfaceC0951e.a) r3
            Ak.e r3 = r3.a(r5, r6)
            if (r3 == 0) goto L27
            return r3
        L27:
            int r2 = r2 + 1
            goto L18
        L2a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not locate call adapter for "
            r6.<init>(r1)
            r6.append(r5)
            java.lang.String r5 = ".\n  Tried:"
            r6.append(r5)
            int r5 = r4.size()
        L3d:
            if (r0 >= r5) goto L58
            java.lang.String r1 = "\n   * "
            r6.append(r1)
            java.lang.Object r1 = r4.get(r0)
            Ak.e$a r1 = (Ak.InterfaceC0951e.a) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r6.append(r1)
            int r0 = r0 + 1
            goto L3d
        L58:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            throw r4
    }

    public final <T> Ak.InterfaceC0954h<T, jk.C> b(java.lang.reflect.Type r3, java.lang.annotation.Annotation[] r4, java.lang.annotation.Annotation[] r5) {
            r2 = this;
            java.lang.String r4 = "type == null"
            java.util.Objects.requireNonNull(r3, r4)
            java.lang.String r4 = "methodAnnotations == null"
            java.util.Objects.requireNonNull(r5, r4)
            r4 = 0
            java.util.List<Ak.h$a> r2 = r2.f629d
            int r4 = r2.indexOf(r4)
            int r4 = r4 + 1
            int r5 = r2.size()
            r0 = r4
        L18:
            if (r0 >= r5) goto L2a
            java.lang.Object r1 = r2.get(r0)
            Ak.h$a r1 = (Ak.InterfaceC0954h.a) r1
            Ak.h r1 = r1.a(r3)
            if (r1 == 0) goto L27
            return r1
        L27:
            int r0 = r0 + 1
            goto L18
        L2a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Could not locate RequestBody converter for "
            r5.<init>(r0)
            r5.append(r3)
            java.lang.String r3 = ".\n  Tried:"
            r5.append(r3)
            int r3 = r2.size()
        L3d:
            if (r4 >= r3) goto L58
            java.lang.String r0 = "\n   * "
            r5.append(r0)
            java.lang.Object r0 = r2.get(r4)
            Ak.h$a r0 = (Ak.InterfaceC0954h.a) r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r5.append(r0)
            int r4 = r4 + 1
            goto L3d
        L58:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r5.toString()
            r2.<init>(r3)
            throw r2
    }

    public final <T> Ak.InterfaceC0954h<jk.F, T> c(java.lang.reflect.Type r6, java.lang.annotation.Annotation[] r7) {
            r5 = this;
            java.lang.String r0 = "type == null"
            java.util.Objects.requireNonNull(r6, r0)
            java.lang.String r0 = "annotations == null"
            java.util.Objects.requireNonNull(r7, r0)
            r0 = 0
            java.util.List<Ak.h$a> r1 = r5.f629d
            int r0 = r1.indexOf(r0)
            int r0 = r0 + 1
            int r2 = r1.size()
            r3 = r0
        L18:
            if (r3 >= r2) goto L2a
            java.lang.Object r4 = r1.get(r3)
            Ak.h$a r4 = (Ak.InterfaceC0954h.a) r4
            Ak.h r4 = r4.b(r6, r7, r5)
            if (r4 == 0) goto L27
            return r4
        L27:
            int r3 = r3 + 1
            goto L18
        L2a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Could not locate ResponseBody converter for "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r6 = ".\n  Tried:"
            r5.append(r6)
            int r6 = r1.size()
        L3d:
            if (r0 >= r6) goto L58
            java.lang.String r7 = "\n   * "
            r5.append(r7)
            java.lang.Object r7 = r1.get(r0)
            Ak.h$a r7 = (Ak.InterfaceC0954h.a) r7
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            r5.append(r7)
            int r0 = r0 + 1
            goto L3d
        L58:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void d(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3) {
            r1 = this;
            java.lang.String r3 = "type == null"
            java.util.Objects.requireNonNull(r2, r3)
            java.util.List<Ak.h$a> r1 = r1.f629d
            int r2 = r1.size()
            r3 = 0
        Lc:
            if (r3 >= r2) goto L1a
            java.lang.Object r0 = r1.get(r3)
            Ak.h$a r0 = (Ak.InterfaceC0954h.a) r0
            r0.getClass()
            int r3 = r3 + 1
            goto Lc
        L1a:
            return
    }
}
