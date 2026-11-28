package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14526s {

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14526s {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49906a;

        public a(List<Error> list) {
            this.f49906a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49906a, ((a) obj).f49906a);
        }

        public final int hashCode() {
            List<Error> list = this.f49906a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f49906a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14526s {

        /* JADX INFO: renamed from: a */
        public static final b f49907a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14526s {

        /* JADX INFO: renamed from: a */
        public static final c f49908a = new c();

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

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC14526s {

        /* JADX INFO: renamed from: a */
        public final List<MediaEntity> f49909a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends MediaEntity> years) {
            C19981l.m26525g(years, "years");
            this.f49909a = years;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C19981l.m26521c(this.f49909a, ((d) obj).f49909a);
        }

        public final int hashCode() {
            return this.f49909a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Success(years="), this.f49909a, ")");
        }
    }
}
