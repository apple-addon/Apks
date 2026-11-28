package com.apple.android.music.icloud2.model;

import J3.C;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0525a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0525a f43577a = new C0525a();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof C0525a);
        }

        public final int hashCode() {
            return -14235720;
        }

        public final String toString() {
            return "AddMember";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f43578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f43579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f43580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f43581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f43582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ICloudFamilyMember f43583f;

        public b(long j10, String displayName, String subtitle, String initials, String str, ICloudFamilyMember iCloudFamilyMember) {
            l.g(displayName, "displayName");
            l.g(subtitle, "subtitle");
            l.g(initials, "initials");
            this.f43578a = j10;
            this.f43579b = displayName;
            this.f43580c = subtitle;
            this.f43581d = initials;
            this.f43582e = str;
            this.f43583f = iCloudFamilyMember;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f43578a == bVar.f43578a && l.c(this.f43579b, bVar.f43579b) && l.c(this.f43580c, bVar.f43580c) && l.c(this.f43581d, bVar.f43581d) && l.c(this.f43582e, bVar.f43582e) && l.c(this.f43583f, bVar.f43583f);
        }

        public final int hashCode() {
            int iA = C.a(C.a(C.a(Long.hashCode(this.f43578a) * 31, 31, this.f43579b), 31, this.f43580c), 31, this.f43581d);
            String str = this.f43582e;
            return this.f43583f.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return "Member(dsid=" + this.f43578a + ", displayName=" + this.f43579b + ", subtitle=" + this.f43580c + ", initials=" + this.f43581d + ", profileImageUrl=" + this.f43582e + ", member=" + this.f43583f + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f43584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f43585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f43586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final InvitationsFromFamily f43587d;

        public c(String str, String str2, String initials, InvitationsFromFamily invitationsFromFamily) {
            l.g(initials, "initials");
            this.f43584a = str;
            this.f43585b = str2;
            this.f43586c = initials;
            this.f43587d = invitationsFromFamily;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f43584a, cVar.f43584a) && l.c(this.f43585b, cVar.f43585b) && l.c(this.f43586c, cVar.f43586c) && l.c(this.f43587d, cVar.f43587d);
        }

        public final int hashCode() {
            return this.f43587d.hashCode() + C.a(C.a(this.f43584a.hashCode() * 31, 31, this.f43585b), 31, this.f43586c);
        }

        public final String toString() {
            return "PendingInvite(email=" + this.f43584a + ", statusText=" + this.f43585b + ", initials=" + this.f43586c + ", invitation=" + this.f43587d + ")";
        }
    }
}
