package com.apple.android.music.mli;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45519a = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f45520a = new b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f45521a;

        public c(String sessionId) {
            kotlin.jvm.internal.l.g(sessionId, "sessionId");
            this.f45521a = sessionId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f45521a, ((c) obj).f45521a);
        }

        public final int hashCode() {
            return this.f45521a.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("ShowProgressBanner(sessionId="), this.f45521a, ")");
        }
    }
}
