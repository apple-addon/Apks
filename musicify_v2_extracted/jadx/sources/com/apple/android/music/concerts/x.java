package com.apple.android.music.concerts;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface x {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f42892a;

        public a(List<Error> list) {
            this.f42892a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f42892a, ((a) obj).f42892a);
        }

        public final int hashCode() {
            List<Error> list = this.f42892a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f42892a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f42893a = new b();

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f42894a;

        public c(ArrayList arrayList) {
            this.f42894a = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f42894a.equals(((c) obj).f42894a);
        }

        public final int hashCode() {
            return this.f42894a.hashCode();
        }

        public final String toString() {
            return "Success(containers=" + this.f42894a + ")";
        }
    }
}
