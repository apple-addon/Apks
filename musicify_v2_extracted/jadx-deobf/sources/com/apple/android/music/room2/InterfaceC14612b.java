package com.apple.android.music.room2;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p134G4.C1513I;
import p195J3.C2501h;

/* JADX INFO: renamed from: com.apple.android.music.room2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14612b {

    /* JADX INFO: renamed from: com.apple.android.music.room2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC14612b {

        /* JADX INFO: renamed from: a */
        public final List<Error> f50053a;

        public a(List<Error> list) {
            this.f50053a = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f50053a, ((a) obj).f50053a);
        }

        public final int hashCode() {
            List<Error> list = this.f50053a;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return C1513I.m2608b(new StringBuilder("Error(errors="), this.f50053a, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC14612b {

        /* JADX INFO: renamed from: a */
        public static final b f50054a = new b();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public final int hashCode() {
            return 956853264;
        }

        public final String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC14612b {

        /* JADX INFO: renamed from: a */
        public final String f50055a;

        /* JADX INFO: renamed from: b */
        public final String f50056b;

        /* JADX INFO: renamed from: c */
        public final String f50057c;

        /* JADX INFO: renamed from: d */
        public final List<MediaEntity> f50058d;

        /* JADX INFO: renamed from: e */
        public final String f50059e;

        /* JADX INFO: renamed from: f */
        public final boolean f50060f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, String str3, List<? extends MediaEntity> entities, String str4, boolean z10) {
            C19981l.m26525g(entities, "entities");
            this.f50055a = str;
            this.f50056b = str2;
            this.f50057c = str3;
            this.f50058d = entities;
            this.f50059e = str4;
            this.f50060f = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f50055a, cVar.f50055a) && C19981l.m26521c(this.f50056b, cVar.f50056b) && C19981l.m26521c(this.f50057c, cVar.f50057c) && C19981l.m26521c(this.f50058d, cVar.f50058d) && C19981l.m26521c(this.f50059e, cVar.f50059e) && this.f50060f == cVar.f50060f;
        }

        public final int hashCode() {
            String str = this.f50055a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f50056b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f50057c;
            int iM2293d = C1363i.m2293d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f50058d);
            String str4 = this.f50059e;
            return Boolean.hashCode(this.f50060f) + ((iM2293d + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Success(actionbarTitle=");
            sb2.append(this.f50055a);
            sb2.append(", headerTitle=");
            sb2.append(this.f50056b);
            sb2.append(", headerSubtitle=");
            sb2.append(this.f50057c);
            sb2.append(", entities=");
            sb2.append(this.f50058d);
            sb2.append(", roomId=");
            sb2.append(this.f50059e);
            sb2.append(", isMixedContent=");
            return C2501h.m3991b(sb2, this.f50060f, ")");
        }
    }
}
