package com.apple.android.music.room2;

import F9.i;
import G4.I;
import J3.C1340h;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Error> f48692a;

        public a(List<Error> list) {
            this.f48692a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && l.c(this.f48692a, ((a) obj).f48692a);
        }

        public final int hashCode() {
            List<Error> list = this.f48692a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return I.b(new StringBuilder("Error(errors="), this.f48692a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0566b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0566b f48693a = new C0566b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof C0566b);
        }

        public final int hashCode() {
            return 956853264;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f48695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f48696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<MediaEntity> f48697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f48698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f48699f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, String str3, List<? extends MediaEntity> entities, String str4, boolean z10) {
            l.g(entities, "entities");
            this.f48694a = str;
            this.f48695b = str2;
            this.f48696c = str3;
            this.f48697d = entities;
            this.f48698e = str4;
            this.f48699f = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f48694a, cVar.f48694a) && l.c(this.f48695b, cVar.f48695b) && l.c(this.f48696c, cVar.f48696c) && l.c(this.f48697d, cVar.f48697d) && l.c(this.f48698e, cVar.f48698e) && this.f48699f == cVar.f48699f;
        }

        public final int hashCode() {
            String str = this.f48694a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f48695b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f48696c;
            int iD = i.d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f48697d);
            String str4 = this.f48698e;
            return Boolean.hashCode(this.f48699f) + ((iD + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(actionbarTitle=");
            sb2.append(this.f48694a);
            sb2.append(", headerTitle=");
            sb2.append(this.f48695b);
            sb2.append(", headerSubtitle=");
            sb2.append(this.f48696c);
            sb2.append(", entities=");
            sb2.append(this.f48697d);
            sb2.append(", roomId=");
            sb2.append(this.f48698e);
            sb2.append(", isMixedContent=");
            return C1340h.b(sb2, this.f48699f, ")");
        }
    }
}
