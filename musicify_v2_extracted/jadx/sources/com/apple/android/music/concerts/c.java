package com.apple.android.music.concerts;

import G4.I;
import J3.B;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f42875a;

        public a(List<Error> list) {
            this.f42875a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f42875a, ((a) obj).f42875a);
        }

        public final int hashCode() {
            List<Error> list = this.f42875a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f42875a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42876a;

        public b(String str) {
            this.f42876a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f42876a, ((b) obj).f42876a);
        }

        public final int hashCode() {
            String str = this.f42876a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("Loading(artistId="), this.f42876a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0512c implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaEntity f42877a;

        public C0512c(MediaEntity mediaEntity) {
            this.f42877a = mediaEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0512c) && kotlin.jvm.internal.l.c(this.f42877a, ((C0512c) obj).f42877a);
        }

        public final int hashCode() {
            return this.f42877a.hashCode();
        }

        public final String toString() {
            return "Success(artist=" + this.f42877a + ")";
        }
    }
}
