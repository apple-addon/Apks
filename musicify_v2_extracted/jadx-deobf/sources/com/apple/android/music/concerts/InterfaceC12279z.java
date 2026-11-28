package com.apple.android.music.concerts;

import kotlin.jvm.internal.C19981l;
import p389Sb.C5833B3;
import p710j8.C19329C;

/* JADX INFO: renamed from: com.apple.android.music.concerts.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12279z {

    /* JADX INFO: renamed from: com.apple.android.music.concerts.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC12279z {

        /* JADX INFO: renamed from: a */
        public static final a f44110a = new a();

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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC12279z {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC12279z {

        /* JADX INFO: renamed from: a */
        public final C5833B3<C19329C> f44111a;

        public c(C5833B3<C19329C> c5833b3) {
            this.f44111a = c5833b3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f44111a, ((c) obj).f44111a);
        }

        public final int hashCode() {
            return this.f44111a.hashCode();
        }

        public final String toString() {
            return "Success(locationOptions=" + this.f44111a + ")";
        }
    }
}
