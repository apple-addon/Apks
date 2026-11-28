package com.apple.android.music.radio3;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48314a;

        public a(List<Error> list) {
            this.f48314a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f48314a, ((a) obj).f48314a);
        }

        public final int hashCode() {
            List<Error> list = this.f48314a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48314a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48315a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -228113370;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaEntity f48316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<MediaEntity> f48317b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(MediaEntity parentEntity, List<? extends MediaEntity> list) {
            l.g(parentEntity, "parentEntity");
            this.f48316a = parentEntity;
            this.f48317b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f48316a, cVar.f48316a) && l.c(this.f48317b, cVar.f48317b);
        }

        public final int hashCode() {
            return this.f48317b.hashCode() + (this.f48316a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(parentEntity=" + this.f48316a + ", upcomingShows=" + this.f48317b + ")";
        }
    }
}
