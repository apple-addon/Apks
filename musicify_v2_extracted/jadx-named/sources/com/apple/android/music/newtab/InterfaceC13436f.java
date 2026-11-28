package com.apple.android.music.newtab;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.newtab.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC13436f {

    /* JADX INFO: renamed from: com.apple.android.music.newtab.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC13436f {

        /* JADX INFO: renamed from: a */
        public final List<Error> f46924a;

        public a(List<Error> list) {
            this.f46924a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f46924a, ((a) obj).f46924a);
        }

        public final int hashCode() {
            List<Error> list = this.f46924a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f46924a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC13436f {

        /* JADX INFO: renamed from: a */
        public static final b f46925a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.newtab.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC13436f {

        /* JADX INFO: renamed from: a */
        public final boolean f46926a;

        /* JADX INFO: renamed from: b */
        public final List<MediaEntity> f46927b;

        public c(List entities, boolean z10) {
            C19981l.m26525g(entities, "entities");
            this.f46926a = z10;
            this.f46927b = entities;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f46926a == cVar.f46926a && C19981l.m26521c(this.f46927b, cVar.f46927b);
        }

        public final int hashCode() {
            return this.f46927b.hashCode() + (Boolean.hashCode(this.f46926a) * 31);
        }

        public final String toString() {
            return "Success(hideUpsellBanner=" + this.f46926a + ", entities=" + this.f46927b + ")";
        }
    }
}
