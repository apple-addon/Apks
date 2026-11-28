package com.apple.android.music.profiles2;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.C14085d0;
import com.apple.android.music.profiles.C14107o0;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1365k;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.profiles2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC14154d {

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC14154d {

        /* JADX INFO: renamed from: a */
        public static final b f49242a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1518411722;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC14154d {

        /* JADX INFO: renamed from: a */
        public final String f49244a;

        /* JADX INFO: renamed from: b */
        public final String f49245b;

        /* JADX INFO: renamed from: c */
        public final C14085d0 f49246c;

        /* JADX INFO: renamed from: d */
        public final List<C14107o0> f49247d;

        /* JADX INFO: renamed from: e */
        public final MediaEntity f49248e;

        /* JADX INFO: renamed from: f */
        public final long f49249f;

        public d(String str, String str2, C14085d0 headerData, List<C14107o0> shelves, MediaEntity mediaEntity, long j10) {
            C19981l.m26525g(headerData, "headerData");
            C19981l.m26525g(shelves, "shelves");
            this.f49244a = str;
            this.f49245b = str2;
            this.f49246c = headerData;
            this.f49247d = shelves;
            this.f49248e = mediaEntity;
            this.f49249f = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f49244a, dVar.f49244a) && C19981l.m26521c(this.f49245b, dVar.f49245b) && C19981l.m26521c(this.f49246c, dVar.f49246c) && C19981l.m26521c(this.f49247d, dVar.f49247d) && C19981l.m26521c(this.f49248e, dVar.f49248e) && this.f49249f == dVar.f49249f;
        }

        public final int hashCode() {
            String str = this.f49244a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f49245b;
            return Long.hashCode(this.f49249f) + ((this.f49248e.hashCode() + C1363i.m2293d((this.f49246c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.f49247d)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(id=");
            sb2.append(this.f49244a);
            sb2.append(", title=");
            sb2.append(this.f49245b);
            sb2.append(", headerData=");
            sb2.append(this.f49246c);
            sb2.append(", shelves=");
            sb2.append(this.f49247d);
            sb2.append(", entity=");
            sb2.append(this.f49248e);
            sb2.append(", revision=");
            return C1365k.m2298b(this.f49249f, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC14154d {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49241a;

        public a(List<Error> list) {
            this.f49241a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49241a, ((a) obj).f49241a);
        }

        public final int hashCode() {
            List<Error> list = this.f49241a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("GenericError(errors="), this.f49241a, ")");
        }

        public a() {
            this(null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC14154d {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49243a;

        public c(List<Error> list) {
            this.f49243a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f49243a, ((c) obj).f49243a);
        }

        public final int hashCode() {
            List<Error> list = this.f49243a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("NetworkError(errors="), this.f49243a, ")");
        }

        public c() {
            this(null);
        }
    }
}
