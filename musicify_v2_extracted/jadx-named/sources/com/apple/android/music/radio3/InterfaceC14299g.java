package com.apple.android.music.radio3;

import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;

/* JADX INFO: renamed from: com.apple.android.music.radio3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14299g {

    /* JADX INFO: renamed from: com.apple.android.music.radio3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14299g {

        /* JADX INFO: renamed from: a */
        public final List<Error> f49629a;

        public a(List<Error> list) {
            this.f49629a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f49629a, ((a) obj).f49629a);
        }

        public final int hashCode() {
            List<Error> list = this.f49629a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f49629a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14299g {

        /* JADX INFO: renamed from: a */
        public static final b f49630a = new b();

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

    /* JADX INFO: renamed from: com.apple.android.music.radio3.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14299g {

        /* JADX INFO: renamed from: a */
        public final boolean f49631a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f49632b;

        public c(ArrayList arrayList, boolean z10) {
            this.f49631a = z10;
            this.f49632b = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f49631a == cVar.f49631a && this.f49632b.equals(cVar.f49632b);
        }

        public final int hashCode() {
            return this.f49632b.hashCode() + (Boolean.hashCode(this.f49631a) * 31);
        }

        public final String toString() {
            return "Success(hideUpsellBanner=" + this.f49631a + ", entities=" + this.f49632b + ")";
        }
    }
}
