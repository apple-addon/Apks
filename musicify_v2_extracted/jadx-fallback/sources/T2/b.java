package T2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.text.Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f20792a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile T2.b f20793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.Class<?> f20794c;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            T2.b.f20792a = r0
            return
    }

    @Override // android.text.Editable.Factory
    public final android.text.Editable newEditable(java.lang.CharSequence r2) {
            r1 = this;
            java.lang.Class<?> r0 = T2.b.f20794c
            if (r0 == 0) goto La
            R2.m r1 = new R2.m
            r1.<init>(r0, r2)
            return r1
        La:
            android.text.Editable r1 = super.newEditable(r2)
            return r1
    }
}
