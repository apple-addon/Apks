package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class W {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f47678a = new b();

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f47681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d0 f47682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<o0> f47683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaEntity f47684e;

        public d(String str, String str2, d0 headerData, List<o0> shelves, MediaEntity mediaEntity) {
            kotlin.jvm.internal.l.g(headerData, "headerData");
            kotlin.jvm.internal.l.g(shelves, "shelves");
            this.f47680a = str;
            this.f47681b = str2;
            this.f47682c = headerData;
            this.f47683d = shelves;
            this.f47684e = mediaEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.l.c(this.f47680a, dVar.f47680a) && kotlin.jvm.internal.l.c(this.f47681b, dVar.f47681b) && kotlin.jvm.internal.l.c(this.f47682c, dVar.f47682c) && kotlin.jvm.internal.l.c(this.f47683d, dVar.f47683d) && kotlin.jvm.internal.l.c(this.f47684e, dVar.f47684e);
        }

        public final int hashCode() {
            String str = this.f47680a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f47681b;
            return this.f47684e.hashCode() + F9.i.d((this.f47682c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.f47683d);
        }

        public final String toString() {
            return "Success(id=" + this.f47680a + ", title=" + this.f47681b + ", headerData=" + this.f47682c + ", shelves=" + this.f47683d + ", entity=" + this.f47684e + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f47677a;

        public a(List<Error> list) {
            this.f47677a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f47677a, ((a) obj).f47677a);
        }

        public final int hashCode() {
            List<Error> list = this.f47677a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return G4.I.b(new StringBuilder("GenericError(errors="), this.f47677a, ")");
        }

        public a() {
            this(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f47679a;

        public c(List<Error> list) {
            this.f47679a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f47679a, ((c) obj).f47679a);
        }

        public final int hashCode() {
            List<Error> list = this.f47679a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return G4.I.b(new StringBuilder("NetworkError(errors="), this.f47679a, ")");
        }

        public c() {
            this(null);
        }
    }
}
