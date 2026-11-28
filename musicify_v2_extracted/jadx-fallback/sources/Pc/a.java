package Pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<Model> implements Oc.r<Model, java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.r<Oc.j, java.io.InputStream> f15370a;

    public a(Oc.r r1) {
            r0 = this;
            r0.<init>()
            r0.f15370a = r1
            return
    }

    @Override // Oc.r
    public final Oc.r.a<java.io.InputStream> b(Model r3, int r4, int r5, Ic.i r6) {
            r2 = this;
            java.lang.String r3 = r2.c(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            Oc.j r0 = new Oc.j
            Oc.m r1 = Oc.k.f14958a
            r0.<init>(r3, r1)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            Oc.r<Oc.j, java.io.InputStream> r2 = r2.f15370a
            Oc.r$a r2 = r2.b(r0, r4, r5, r6)
            if (r2 == 0) goto L50
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L24
            goto L50
        L24:
            Oc.r$a r4 = new Oc.r$a
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r3.size()
            r5.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L48
            java.lang.Object r6 = r3.next()
            java.lang.String r6 = (java.lang.String) r6
            Oc.j r0 = new Oc.j
            r0.<init>(r6)
            r5.add(r0)
            goto L33
        L48:
            com.bumptech.glide.load.data.d<Data> r3 = r2.f14975c
            Ic.f r2 = r2.f14973a
            r4.<init>(r2, r5, r3)
            return r4
        L50:
            return r2
    }

    public abstract java.lang.String c(java.lang.Object r1);
}
