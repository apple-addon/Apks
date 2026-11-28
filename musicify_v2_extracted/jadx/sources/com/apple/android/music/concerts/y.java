package com.apple.android.music.concerts;

import G4.I;
import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface y {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f42895a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return 682164931;
        }

        public final String toString() {
            return "EmptyAfterFilterSet";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f42896a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return -115732698;
        }

        public final String toString() {
            return "EmptyAfterLocationSet";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f42897a;

        public c(List<Error> list) {
            this.f42897a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.l.c(this.f42897a, ((c) obj).f42897a);
        }

        public final int hashCode() {
            List<Error> list = this.f42897a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f42897a, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f42898a = new d();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public final int hashCode() {
            return 293876228;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f42899a = new e();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof e);
        }

        public final int hashCode() {
            return 80370382;
        }

        public final String toString() {
            return "NoLocation";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f42901b;

        public f(String key, ArrayList arrayList) {
            kotlin.jvm.internal.l.g(key, "key");
            this.f42900a = key;
            this.f42901b = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return kotlin.jvm.internal.l.c(this.f42900a, fVar.f42900a) && this.f42901b.equals(fVar.f42901b);
        }

        public final int hashCode() {
            return this.f42901b.hashCode() + (this.f42900a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(key=" + this.f42900a + ", containers=" + this.f42901b + ")";
        }
    }
}
