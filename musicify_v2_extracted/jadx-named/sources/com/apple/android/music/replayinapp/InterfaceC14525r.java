package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.Error;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p930wa.InterfaceC24556B0;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14525r {

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14525r {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49903a;

        public a(List<Error> list) {
            this.f49903a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49903a, ((a) obj).f49903a);
        }

        public final int hashCode() {
            List<Error> list = this.f49903a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f49903a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14525r {

        /* JADX INFO: renamed from: a */
        public static final b f49904a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -1347070165;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14525r {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC24556B0> f49905a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends InterfaceC24556B0> tabs) {
            C19981l.m26525g(tabs, "tabs");
            this.f49905a = tabs;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f49905a, ((c) obj).f49905a);
        }

        public final int hashCode() {
            return this.f49905a.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Success(tabs="), this.f49905a, ")");
        }
    }
}
