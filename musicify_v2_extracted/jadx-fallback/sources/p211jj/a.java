package p211jj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements java.lang.Comparable<p211jj.a> {
    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p211jj.b a();

    @Override // java.lang.Comparable
    public final int compareTo(p211jj.a r2) {
            r1 = this;
            jj.a r2 = (p211jj.a) r2
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            jj.b r1 = r1.a()
            jj.b r2 = r2.a()
            int r1 = r1.compareTo(r2)
            return r1
    }
}
