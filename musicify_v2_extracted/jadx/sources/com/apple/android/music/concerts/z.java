package com.apple.android.music.concerts;

import Sb.B3;
import p200j8.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface z {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f42902a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 309462407;
        }

        public final String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements z {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            ((b) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "Error(errors=null)";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final B3<C> f42903a;

        public c(B3<C> b10) {
            this.f42903a = b10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f42903a, ((c) obj).f42903a);
        }

        public final int hashCode() {
            return this.f42903a.hashCode();
        }

        public final String toString() {
            return "Success(locationOptions=" + this.f42903a + ")";
        }
    }
}
