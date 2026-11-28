package com.apple.android.music.concerts;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.concerts.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12256c {

    /* JADX INFO: renamed from: com.apple.android.music.concerts.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC12256c {

        /* JADX INFO: renamed from: a */
        public final List<Error> f44082a;

        public a(List<Error> list) {
            this.f44082a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f44082a, ((a) obj).f44082a);
        }

        public final int hashCode() {
            List<Error> list = this.f44082a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f44082a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC12256c {

        /* JADX INFO: renamed from: a */
        public final String f44083a;

        public b(String str) {
            this.f44083a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f44083a, ((b) obj).f44083a);
        }

        public final int hashCode() {
            String str = this.f44083a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("Loading(artistId="), this.f44083a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC12256c {

        /* JADX INFO: renamed from: a */
        public final MediaEntity f44084a;

        public c(MediaEntity mediaEntity) {
            this.f44084a = mediaEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f44084a, ((c) obj).f44084a);
        }

        public final int hashCode() {
            return this.f44084a.hashCode();
        }

        public final String toString() {
            return "Success(artist=" + this.f44084a + ")";
        }
    }
}
