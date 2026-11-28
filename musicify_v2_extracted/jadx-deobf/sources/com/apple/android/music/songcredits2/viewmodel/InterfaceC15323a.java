package com.apple.android.music.songcredits2.viewmodel;

import com.apple.android.music.mediaapi.models.Error;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p134G4.C1513I;
import p195J3.C2446B;
import p693ib.C19136d;

/* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15323a {

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC15323a {

        /* JADX INFO: renamed from: a */
        public final List<Error> f51919a;

        public a(List<Error> list) {
            this.f51919a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f51919a, ((a) obj).f51919a);
        }

        public final int hashCode() {
            List<Error> list = this.f51919a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f51919a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC15323a {

        /* JADX INFO: renamed from: a */
        public static final b f51920a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 1133094344;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.songcredits2.viewmodel.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC15323a {

        /* JADX INFO: renamed from: a */
        public final C19136d f51921a;

        /* JADX INFO: renamed from: b */
        public final boolean f51922b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f51923c;

        /* JADX INFO: renamed from: d */
        public final String f51924d;

        public c(C19136d c19136d, boolean z10, ArrayList arrayList, String str) {
            this.f51921a = c19136d;
            this.f51922b = z10;
            this.f51923c = arrayList;
            this.f51924d = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f51921a.equals(cVar.f51921a) && this.f51922b == cVar.f51922b && this.f51923c.equals(cVar.f51923c) && this.f51924d.equals(cVar.f51924d);
        }

        public final int hashCode() {
            return this.f51924d.hashCode() + ((this.f51923c.hashCode() + C1364j.m2296b(this.f51921a.hashCode() * 31, 31, this.f51922b)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(headerData=");
            sb2.append(this.f51921a);
            sb2.append(", hasLyrics=");
            sb2.append(this.f51922b);
            sb2.append(", creditSections=");
            sb2.append(this.f51923c);
            sb2.append(", songId=");
            return C2446B.m3847a(sb2, this.f51924d, ")");
        }
    }
}
