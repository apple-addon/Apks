package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements Jd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f7612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f7613b;

    public l(Jd.c r1, Id.j r2) {
            r0 = this;
            r0.<init>()
            r0.f7612a = r1
            r0.f7613b = r2
            return
    }

    public l(android.widget.EditText r2) {
            r1 = this;
            r1.<init>()
            r1.f7612a = r2
            T2.a r0 = new T2.a
            r0.<init>(r2)
            r1.f7613b = r0
            return
    }

    public android.text.method.KeyListener a(android.text.method.KeyListener r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.text.method.NumberKeyListener
            if (r0 != 0) goto L21
            java.lang.Object r1 = r1.f7613b
            T2.a r1 = (T2.a) r1
            T2.a$a r1 = r1.f20789a
            r1.getClass()
            boolean r1 = r2 instanceof T2.e
            if (r1 == 0) goto L12
            return r2
        L12:
            if (r2 != 0) goto L16
            r1 = 0
            return r1
        L16:
            boolean r1 = r2 instanceof android.text.method.NumberKeyListener
            if (r1 == 0) goto L1b
            return r2
        L1b:
            T2.e r1 = new T2.e
            r1.<init>(r2)
            return r1
        L21:
            return r2
    }

    public void b(android.util.AttributeSet r4, int r5) {
            r3 = this;
            java.lang.Object r0 = r3.f7612a
            android.widget.EditText r0 = (android.widget.EditText) r0
            android.content.Context r0 = r0.getContext()
            int[] r1 = p191j.a.f59952i
            r2 = 0
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1, r5, r2)
            r5 = 14
            boolean r0 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L1d
            r1 = 1
            if (r0 == 0) goto L1f
            boolean r1 = r4.getBoolean(r5, r1)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L26
        L1f:
            r4.recycle()
            r3.d(r1)
            return
        L26:
            r4.recycle()
            throw r3
    }

    public T2.c c(android.view.inputmethod.InputConnection r2, android.view.inputmethod.EditorInfo r3) {
            r1 = this;
            java.lang.Object r1 = r1.f7613b
            T2.a r1 = (T2.a) r1
            if (r2 != 0) goto Lb
            r1.getClass()
            r2 = 0
            goto L1d
        Lb:
            T2.a$a r1 = r1.f20789a
            r1.getClass()
            boolean r0 = r2 instanceof T2.c
            if (r0 == 0) goto L15
            goto L1d
        L15:
            T2.c r0 = new T2.c
            android.widget.EditText r1 = r1.f20790a
            r0.<init>(r1, r2, r3)
            r2 = r0
        L1d:
            T2.c r2 = (T2.c) r2
            return r2
    }

    public void d(boolean r5) {
            r4 = this;
            java.lang.Object r4 = r4.f7613b
            T2.a r4 = (T2.a) r4
            T2.a$a r4 = r4.f20789a
            T2.g r4 = r4.f20791b
            boolean r0 = r4.f20810c
            if (r0 == r5) goto L4e
            T2.g$a r0 = r4.f20809b
            if (r0 == 0) goto L3d
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            T2.g$a r1 = r4.f20809b
            r0.getClass()
            java.lang.String r2 = "initCallback cannot be null"
            p133g1.c.f(r1, r2)
            java.util.concurrent.locks.ReentrantReadWriteLock r2 = r0.f30820a
            java.util.concurrent.locks.Lock r3 = r2.writeLock()
            r3.lock()
            F.b r0 = r0.f30821b     // Catch: java.lang.Throwable -> L34
            r0.remove(r1)     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.locks.Lock r0 = r2.writeLock()
            r0.unlock()
            goto L3d
        L34:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = r2.writeLock()
            r5.unlock()
            throw r4
        L3d:
            r4.f20810c = r5
            if (r5 == 0) goto L4e
            androidx.emoji2.text.c r5 = androidx.emoji2.text.c.a()
            int r5 = r5.c()
            android.widget.EditText r4 = r4.f20808a
            T2.g.a(r4, r5)
        L4e:
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r2 = this;
            java.lang.Object r0 = r2.f7612a
            Jd.c r0 = (Jd.c) r0
            java.lang.Object r0 = r0.f9321a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r2 = r2.f7613b
            Id.j r2 = (Id.j) r2
            java.lang.Object r2 = r2.get()
            Id.k r1 = new Id.k
            Id.i r2 = (Id.i) r2
            r1.<init>(r0, r2)
            return r1
    }
}
