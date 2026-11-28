package com.apple.android.music.settings2.model;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50002a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return -1678885984;
        }

        public final String toString() {
            return "Changed";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50003a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1675694426;
        }

        public final String toString() {
            return "Ended";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0603c implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f50004a;

        public C0603c(String partner) {
            l.g(partner, "partner");
            this.f50004a = partner;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0603c) && l.c(this.f50004a, ((C0603c) obj).f50004a);
        }

        public final int hashCode() {
            return this.f50004a.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("PartnerChanged(partner="), this.f50004a, ")");
        }
    }
}
