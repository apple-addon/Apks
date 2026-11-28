package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.profiles.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC14074W {

    /* JADX INFO: renamed from: com.apple.android.music.profiles.W$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC14074W {

        /* JADX INFO: renamed from: a */
        public static final b f48966a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1854336222;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.W$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC14074W {

        /* JADX INFO: renamed from: a */
        public final String f48968a;

        /* JADX INFO: renamed from: b */
        public final String f48969b;

        /* JADX INFO: renamed from: c */
        public final C14085d0 f48970c;

        /* JADX INFO: renamed from: d */
        public final List<C14107o0> f48971d;

        /* JADX INFO: renamed from: e */
        public final MediaEntity f48972e;

        public d(String str, String str2, C14085d0 headerData, List<C14107o0> shelves, MediaEntity mediaEntity) {
            C19981l.m26525g(headerData, "headerData");
            C19981l.m26525g(shelves, "shelves");
            this.f48968a = str;
            this.f48969b = str2;
            this.f48970c = headerData;
            this.f48971d = shelves;
            this.f48972e = mediaEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C19981l.m26521c(this.f48968a, dVar.f48968a) && C19981l.m26521c(this.f48969b, dVar.f48969b) && C19981l.m26521c(this.f48970c, dVar.f48970c) && C19981l.m26521c(this.f48971d, dVar.f48971d) && C19981l.m26521c(this.f48972e, dVar.f48972e);
        }

        public final int hashCode() {
            String str = this.f48968a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f48969b;
            return this.f48972e.hashCode() + C1363i.m2293d((this.f48970c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.f48971d);
        }

        public final String toString() {
            return "Success(id=" + this.f48968a + ", title=" + this.f48969b + ", headerData=" + this.f48970c + ", shelves=" + this.f48971d + ", entity=" + this.f48972e + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC14074W {

        /* JADX INFO: renamed from: a */
        public final List<Error> f48965a;

        public a(List<Error> list) {
            this.f48965a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f48965a, ((a) obj).f48965a);
        }

        public final int hashCode() {
            List<Error> list = this.f48965a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("GenericError(errors="), this.f48965a, ")");
        }

        public a() {
            this(null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.W$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC14074W {

        /* JADX INFO: renamed from: a */
        public final List<Error> f48967a;

        public c(List<Error> list) {
            this.f48967a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f48967a, ((c) obj).f48967a);
        }

        public final int hashCode() {
            List<Error> list = this.f48967a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("NetworkError(errors="), this.f48967a, ")");
        }

        public c() {
            this(null);
        }
    }
}
