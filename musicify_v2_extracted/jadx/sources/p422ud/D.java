package p422ud;

import Ad.m;
import Ad.n;
import java.lang.reflect.Type;
import p303od.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface D {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f76723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f76724b;

        public a(n nVar, m mVar) {
            this.f76723a = nVar;
            this.f76724b = mVar;
        }

        @Override // p422ud.D
        public final g J(Type type) {
            return this.f76723a.b(null, type, this.f76724b);
        }
    }

    g J(Type type);
}
