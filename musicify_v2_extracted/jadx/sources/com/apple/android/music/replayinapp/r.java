package com.apple.android.music.replayinapp;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import java.util.List;
import p456wa.B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface r {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48545a;

        public a(List<Error> list) {
            this.f48545a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f48545a, ((a) obj).f48545a);
        }

        public final int hashCode() {
            List<Error> list = this.f48545a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48545a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48546a = new b();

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

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<B0> f48547a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends B0> tabs) {
            kotlin.jvm.internal.l.g(tabs, "tabs");
            this.f48547a = tabs;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f48547a, ((c) obj).f48547a);
        }

        public final int hashCode() {
            return this.f48547a.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Success(tabs="), this.f48547a, ")");
        }
    }
}
