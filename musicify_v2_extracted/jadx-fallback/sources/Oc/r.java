package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r<Model, Data> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.f f14973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<Ic.f> f14974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f14975c;

        public a(Ic.f r2, com.bumptech.glide.load.data.d<Data> r3) {
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.<init>(r2, r0, r3)
                return
        }

        public a(Ic.f r2, java.util.List<Ic.f> r3, com.bumptech.glide.load.data.d<Data> r4) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = "Argument must not be null"
                P0.o.h(r2, r0)
                r1.f14973a = r2
                P0.o.h(r3, r0)
                java.util.List r3 = (java.util.List) r3
                r1.f14974b = r3
                P0.o.h(r4, r0)
                r1.f14975c = r4
                return
        }
    }

    boolean a(Model r1);

    Oc.r.a<Data> b(Model r1, int r2, int r3, Ic.i r4);
}
