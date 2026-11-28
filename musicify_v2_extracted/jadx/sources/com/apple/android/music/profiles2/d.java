package com.apple.android.music.profiles2;

import F9.i;
import F9.k;
import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.d0;
import com.apple.android.music.profiles.o0;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f47952a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0559d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f47955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d0 f47956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<o0> f47957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaEntity f47958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f47959f;

        public C0559d(String str, String str2, d0 headerData, List<o0> shelves, MediaEntity mediaEntity, long j10) {
            l.g(headerData, "headerData");
            l.g(shelves, "shelves");
            this.f47954a = str;
            this.f47955b = str2;
            this.f47956c = headerData;
            this.f47957d = shelves;
            this.f47958e = mediaEntity;
            this.f47959f = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0559d)) {
                return false;
            }
            C0559d c0559d = (C0559d) obj;
            return l.c(this.f47954a, c0559d.f47954a) && l.c(this.f47955b, c0559d.f47955b) && l.c(this.f47956c, c0559d.f47956c) && l.c(this.f47957d, c0559d.f47957d) && l.c(this.f47958e, c0559d.f47958e) && this.f47959f == c0559d.f47959f;
        }

        public final int hashCode() {
            String str = this.f47954a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f47955b;
            return Long.hashCode(this.f47959f) + ((this.f47958e.hashCode() + i.d((this.f47956c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31, 31, this.f47957d)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(id=");
            sb2.append(this.f47954a);
            sb2.append(", title=");
            sb2.append(this.f47955b);
            sb2.append(", headerData=");
            sb2.append(this.f47956c);
            sb2.append(", shelves=");
            sb2.append(this.f47957d);
            sb2.append(", entity=");
            sb2.append(this.f47958e);
            sb2.append(", revision=");
            return k.b(this.f47959f, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f47951a;

        public a(List<Error> list) {
            this.f47951a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f47951a, ((a) obj).f47951a);
        }

        public final int hashCode() {
            List<Error> list = this.f47951a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("GenericError(errors="), this.f47951a, ")");
        }

        public a() {
            this(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f47953a;

        public c(List<Error> list) {
            this.f47953a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && l.c(this.f47953a, ((c) obj).f47953a);
        }

        public final int hashCode() {
            List<Error> list = this.f47953a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("NetworkError(errors="), this.f47953a, ")");
        }

        public c() {
            this(null);
        }
    }
}
