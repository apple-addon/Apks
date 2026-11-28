package p911v6;

import com.apple.android.music.model.ArtworkVariantType;
import java.util.HashMap;
import java.util.Vector;
import p259M6.C3651d;

/* JADX INFO: renamed from: v6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23670a {

    /* JADX INFO: renamed from: a */
    public final HashMap<C3651d, Vector<a>> f79151a = new HashMap<>();

    /* JADX INFO: renamed from: v6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f79152a;

        /* JADX INFO: renamed from: b */
        public String f79153b;

        /* JADX INFO: renamed from: c */
        public final ArtworkVariantType f79154c;

        /* JADX INFO: renamed from: d */
        public long f79155d;

        /* JADX INFO: renamed from: e */
        public long f79156e;

        public a(String str, String str2, ArtworkVariantType artworkVariantType, long j10) {
            this.f79152a = str;
            this.f79153b = str2;
            this.f79155d = j10;
            this.f79154c = artworkVariantType;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Vector<a> m30043a(C3651d c3651d) {
        return this.f79151a.get(c3651d);
    }
}
