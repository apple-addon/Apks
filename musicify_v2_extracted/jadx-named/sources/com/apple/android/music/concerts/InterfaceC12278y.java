package com.apple.android.music.concerts;

import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.concerts.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC12278y {

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public static final a f44103a = new a();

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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public static final b f44104a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public final List<Error> f44105a;

        public c(List<Error> list) {
            this.f44105a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && C19981l.m26521c(this.f44105a, ((c) obj).f44105a);
        }

        public final int hashCode() {
            List<Error> list = this.f44105a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f44105a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public static final d f44106a = new d();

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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public static final e f44107a = new e();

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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.y$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC12278y {

        /* JADX INFO: renamed from: a */
        public final String f44108a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f44109b;

        public f(String key, ArrayList arrayList) {
            C19981l.m26525g(key, "key");
            this.f44108a = key;
            this.f44109b = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return C19981l.m26521c(this.f44108a, fVar.f44108a) && this.f44109b.equals(fVar.f44109b);
        }

        public final int hashCode() {
            return this.f44109b.hashCode() + (this.f44108a.hashCode() * 31);
        }

        public final String toString() {
            return "Success(key=" + this.f44108a + ", containers=" + this.f44109b + ")";
        }
    }
}
