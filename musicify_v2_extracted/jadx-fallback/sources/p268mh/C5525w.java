package p268mh;

/* JADX INFO: renamed from: mh.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5525w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.q<p268mh.C5510g> f65610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f65611b;

    public C5525w() {
            r2 = this;
            float r0 = p268mh.C5512i.f65561a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            r2.<init>(r0)
            return
    }

    public C5525w(boolean r2) {
            r1 = this;
            r1.<init>()
            M0.q r0 = new M0.q
            r0.<init>()
            r1.f65610a = r0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r2 = C4.f.h(r2)
            r1.f65611b = r2
            return
    }
}
