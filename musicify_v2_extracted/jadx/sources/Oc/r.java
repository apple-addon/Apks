package Oc;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r<Model, Data> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ic.f f14973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<Ic.f> f14974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f14975c;

        public a(Ic.f fVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(Ic.f fVar, List<Ic.f> list, com.bumptech.glide.load.data.d<Data> dVar) {
            P0.o.h(fVar, "Argument must not be null");
            this.f14973a = fVar;
            P0.o.h(list, "Argument must not be null");
            this.f14974b = list;
            P0.o.h(dVar, "Argument must not be null");
            this.f14975c = dVar;
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i10, int i11, Ic.i iVar);
}
