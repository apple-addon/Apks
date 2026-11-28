package p434v6;

import M6.d;
import com.apple.android.music.model.ArtworkVariantType;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<d, Vector<C0853a>> f77394a = new HashMap<>();

    /* JADX INFO: renamed from: v6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0853a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f77395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f77396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArtworkVariantType f77397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f77398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f77399e;

        public C0853a(String str, String str2, ArtworkVariantType artworkVariantType, long j10) {
            this.f77395a = str;
            this.f77396b = str2;
            this.f77398d = j10;
            this.f77397c = artworkVariantType;
        }
    }

    public final Vector<C0853a> a(d dVar) {
        return this.f77394a.get(dVar);
    }
}
