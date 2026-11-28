package com.apple.android.music.icloud2.model;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12559a {

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC12559a {

        /* JADX INFO: renamed from: a */
        public static final a f44795a = new a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public final int hashCode() {
            return -14235720;
        }

        public final String toString() {
            return "AddMember";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC12559a {

        /* JADX INFO: renamed from: a */
        public final long f44796a;

        /* JADX INFO: renamed from: b */
        public final String f44797b;

        /* JADX INFO: renamed from: c */
        public final String f44798c;

        /* JADX INFO: renamed from: d */
        public final String f44799d;

        /* JADX INFO: renamed from: e */
        public final String f44800e;

        /* JADX INFO: renamed from: f */
        public final ICloudFamilyMember f44801f;

        public b(long j10, String displayName, String subtitle, String initials, String str, ICloudFamilyMember iCloudFamilyMember) {
            C19981l.m26525g(displayName, "displayName");
            C19981l.m26525g(subtitle, "subtitle");
            C19981l.m26525g(initials, "initials");
            this.f44796a = j10;
            this.f44797b = displayName;
            this.f44798c = subtitle;
            this.f44799d = initials;
            this.f44800e = str;
            this.f44801f = iCloudFamilyMember;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f44796a == bVar.f44796a && C19981l.m26521c(this.f44797b, bVar.f44797b) && C19981l.m26521c(this.f44798c, bVar.f44798c) && C19981l.m26521c(this.f44799d, bVar.f44799d) && C19981l.m26521c(this.f44800e, bVar.f44800e) && C19981l.m26521c(this.f44801f, bVar.f44801f);
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(Long.hashCode(this.f44796a) * 31, 31, this.f44797b), 31, this.f44798c), 31, this.f44799d);
            String str = this.f44800e;
            return this.f44801f.hashCode() + ((iM3853a + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "Member(dsid=" + this.f44796a + ", displayName=" + this.f44797b + ", subtitle=" + this.f44798c + ", initials=" + this.f44799d + ", profileImageUrl=" + this.f44800e + ", member=" + this.f44801f + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC12559a {

        /* JADX INFO: renamed from: a */
        public final String f44802a;

        /* JADX INFO: renamed from: b */
        public final String f44803b;

        /* JADX INFO: renamed from: c */
        public final String f44804c;

        /* JADX INFO: renamed from: d */
        public final InvitationsFromFamily f44805d;

        public c(String str, String str2, String initials, InvitationsFromFamily invitationsFromFamily) {
            C19981l.m26525g(initials, "initials");
            this.f44802a = str;
            this.f44803b = str2;
            this.f44804c = initials;
            this.f44805d = invitationsFromFamily;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f44802a, cVar.f44802a) && C19981l.m26521c(this.f44803b, cVar.f44803b) && C19981l.m26521c(this.f44804c, cVar.f44804c) && C19981l.m26521c(this.f44805d, cVar.f44805d);
        }

        public final int hashCode() {
            return this.f44805d.hashCode() + C2448C.m3853a(C2448C.m3853a(this.f44802a.hashCode() * 31, 31, this.f44803b), 31, this.f44804c);
        }

        public final String toString() {
            return "PendingInvite(email=" + this.f44802a + ", statusText=" + this.f44803b + ", initials=" + this.f44804c + ", invitation=" + this.f44805d + ")";
        }
    }
}
