package com.apple.android.music.radio3;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48328a;

        public a(List<Error> list) {
            this.f48328a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f48328a, ((a) obj).f48328a);
        }

        public final int hashCode() {
            List<Error> list = this.f48328a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48328a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f48329a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1559024061;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f48330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f48331b;

        public c(ArrayList arrayList, boolean z10) {
            this.f48330a = z10;
            this.f48331b = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f48330a == cVar.f48330a && this.f48331b.equals(cVar.f48331b);
        }

        public final int hashCode() {
            return this.f48331b.hashCode() + (Boolean.hashCode(this.f48330a) * 31);
        }

        public final String toString() {
            return "Success(hideUpsellBanner=" + this.f48330a + ", entities=" + this.f48331b + ")";
        }
    }
}
