package com.apple.android.music.newtab;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f45675a;

        public a(List<Error> list) {
            this.f45675a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f45675a, ((a) obj).f45675a);
        }

        public final int hashCode() {
            List<Error> list = this.f45675a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f45675a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f45676a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1427162234;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f45677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<MediaEntity> f45678b;

        public c(List entities, boolean z10) {
            l.g(entities, "entities");
            this.f45677a = z10;
            this.f45678b = entities;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f45677a == cVar.f45677a && l.c(this.f45678b, cVar.f45678b);
        }

        public final int hashCode() {
            return this.f45678b.hashCode() + (Boolean.hashCode(this.f45677a) * 31);
        }

        public final String toString() {
            return "Success(hideUpsellBanner=" + this.f45677a + ", entities=" + this.f45678b + ")";
        }
    }
}
