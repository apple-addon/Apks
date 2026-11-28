package com.apple.android.music.settings2.model;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: com.apple.android.music.settings2.model.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15101c {

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC15101c {

        /* JADX INFO: renamed from: a */
        public static final a f51373a = new a();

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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC15101c {

        /* JADX INFO: renamed from: a */
        public static final b f51374a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC15101c {

        /* JADX INFO: renamed from: a */
        public final String f51375a;

        public c(String partner) {
            C19981l.m26525g(partner, "partner");
            this.f51375a = partner;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f51375a, ((c) obj).f51375a);
        }

        public final int hashCode() {
            return this.f51375a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("PartnerChanged(partner="), this.f51375a, ")");
        }
    }
}
