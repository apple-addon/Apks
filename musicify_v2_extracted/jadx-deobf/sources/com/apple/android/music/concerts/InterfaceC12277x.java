package com.apple.android.music.concerts;

import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.concerts.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12277x {

    /* JADX INFO: renamed from: com.apple.android.music.concerts.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC12277x {

        /* JADX INFO: renamed from: a */
        public final List<Error> f44100a;

        public a(List<Error> list) {
            this.f44100a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f44100a, ((a) obj).f44100a);
        }

        public final int hashCode() {
            List<Error> list = this.f44100a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f44100a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC12277x {

        /* JADX INFO: renamed from: a */
        public static final b f44101a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 471978793;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC12277x {

        /* JADX INFO: renamed from: a */
        public final ArrayList f44102a;

        public c(ArrayList arrayList) {
            this.f44102a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f44102a.equals(((c) obj).f44102a);
        }

        public final int hashCode() {
            return this.f44102a.hashCode();
        }

        public final String toString() {
            return "Success(containers=" + this.f44102a + ")";
        }
    }
}
