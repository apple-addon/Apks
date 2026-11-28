package p330q;

/* JADX INFO: renamed from: q.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5733l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.TextView f68853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.f f68854b;

    public C5733l(android.widget.TextView r2) {
            r1 = this;
            r1.<init>()
            r1.f68853a = r2
            T2.f r0 = new T2.f
            r0.<init>(r2)
            r1.f68854b = r0
            return
    }

    public final android.text.InputFilter[] a(android.text.InputFilter[] r1) {
            r0 = this;
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            android.text.InputFilter[] r0 = r0.a(r1)
            return r0
    }

    public final void b(android.util.AttributeSet r4, int r5) {
            r3 = this;
            android.widget.TextView r0 = r3.f68853a
            android.content.Context r0 = r0.getContext()
            int[] r1 = p191j.a.f59952i
            r2 = 0
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1, r5, r2)
            r5 = 14
            boolean r0 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L1b
            r1 = 1
            if (r0 == 0) goto L1d
            boolean r1 = r4.getBoolean(r5, r1)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r3 = move-exception
            goto L24
        L1d:
            r4.recycle()
            r3.d(r1)
            return
        L24:
            r4.recycle()
            throw r3
    }

    public final void c(boolean r1) {
            r0 = this;
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            r0.c(r1)
            return
    }

    public final void d(boolean r1) {
            r0 = this;
            T2.f r0 = r0.f68854b
            T2.f$b r0 = r0.f20803a
            r0.d(r1)
            return
    }
}
