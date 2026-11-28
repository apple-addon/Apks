package com.apple.android.music.replayinapp;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48548a;

        public a(List<Error> list) {
            this.f48548a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f48548a, ((a) obj).f48548a);
        }

        public final int hashCode() {
            List<Error> list = this.f48548a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48548a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48549a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1112440339;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f48550a = new c();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public final int hashCode() {
            return -313867399;
        }

        public final String toString() {
            return "ShowUpsell";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<MediaEntity> f48551a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends MediaEntity> years) {
            kotlin.jvm.internal.l.g(years, "years");
            this.f48551a = years;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && kotlin.jvm.internal.l.c(this.f48551a, ((d) obj).f48551a);
        }

        public final int hashCode() {
            return this.f48551a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Success(years="), this.f48551a, ")");
        }
    }
}
