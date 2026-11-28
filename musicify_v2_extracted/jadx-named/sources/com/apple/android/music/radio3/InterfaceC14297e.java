package com.apple.android.music.radio3;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.radio3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14297e {

    /* JADX INFO: renamed from: com.apple.android.music.radio3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14297e {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49615a;

        public a(List<Error> list) {
            this.f49615a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49615a, ((a) obj).f49615a);
        }

        public final int hashCode() {
            List<Error> list = this.f49615a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f49615a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14297e {

        /* JADX INFO: renamed from: a */
        public static final b f49616a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.radio3.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14297e {

        /* JADX INFO: renamed from: a */
        public final MediaEntity f49617a;

        /* JADX INFO: renamed from: b */
        public final List<MediaEntity> f49618b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(MediaEntity parentEntity, List<? extends MediaEntity> list) {
            C19981l.m26525g(parentEntity, "parentEntity");
            this.f49617a = parentEntity;
            this.f49618b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f49617a, cVar.f49617a) && C19981l.m26521c(this.f49618b, cVar.f49618b);
        }

        public final int hashCode() {
            return this.f49618b.hashCode() + (this.f49617a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(parentEntity=" + this.f49617a + ", upcomingShows=" + this.f49618b + ")";
        }
    }
}
