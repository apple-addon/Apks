package Lg;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f11751c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Jg.b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final g f11752d = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f11753a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f11754b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g f11755c = f11752d;

        @Override // Jg.b
        public final Jg.b a(Class cls, Ig.d dVar) {
            this.f11753a.put(cls, dVar);
            this.f11754b.remove(cls);
            return this;
        }
    }

    public h(HashMap map, HashMap map2, g gVar) {
        this.f11749a = map;
        this.f11750b = map2;
        this.f11751c = gVar;
    }

    public final void a(Object obj, OutputStream outputStream) throws IOException {
        HashMap map = this.f11750b;
        HashMap map2 = this.f11749a;
        f fVar = new f(outputStream, map2, map, this.f11751c);
        if (obj == null) {
            return;
        }
        Ig.d dVar = (Ig.d) map2.get(obj.getClass());
        if (dVar != null) {
            dVar.encode(obj, fVar);
        } else {
            throw new Ig.b("No encoder for " + obj.getClass());
        }
    }
}
