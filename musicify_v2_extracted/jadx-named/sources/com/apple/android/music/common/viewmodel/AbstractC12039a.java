package com.apple.android.music.common.viewmodel;

import kotlin.jvm.internal.C19981l;
import p506Y8.C7948a;

/* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12039a {

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final C7948a f43341a;

        public a(C7948a c7948a) {
            this.f43341a = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && C19981l.m26521c(this.f43341a, ((a) obj).f43341a);
        }

        public final int hashCode() {
            C7948a c7948a = this.f43341a;
            if (c7948a == null) {
                return 0;
            }
            return c7948a.hashCode();
        }

        public final String toString() {
            return "AccountDisabledError(error=" + this.f43341a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final String f43342a;

        /* JADX INFO: renamed from: b */
        public final String f43343b;

        /* JADX INFO: renamed from: c */
        public final C7948a f43344c;

        public b(String str, String str2, C7948a c7948a) {
            this.f43342a = str;
            this.f43343b = str2;
            this.f43344c = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f43342a, bVar.f43342a) && C19981l.m26521c(this.f43343b, bVar.f43343b) && C19981l.m26521c(this.f43344c, bVar.f43344c);
        }

        public final int hashCode() {
            String str = this.f43342a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f43343b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            C7948a c7948a = this.f43344c;
            return iHashCode2 + (c7948a != null ? c7948a.hashCode() : 0);
        }

        public final String toString() {
            return "AlreadyFamilyMember(title=" + this.f43342a + ", message=" + this.f43343b + ", error=" + this.f43344c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC12039a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            return true;
        }

        public final int hashCode() {
            return 0;
        }

        public final String toString() {
            return "FailedToGetAuthTokenError(error=null)";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final C7948a f43345a;

        public d(C7948a c7948a) {
            this.f43345a = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && C19981l.m26521c(this.f43345a, ((d) obj).f43345a);
        }

        public final int hashCode() {
            C7948a c7948a = this.f43345a;
            if (c7948a == null) {
                return 0;
            }
            return c7948a.hashCode();
        }

        public final String toString() {
            return "Hsa1NotSupportedError(error=" + this.f43345a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final C7948a f43346a;

        public e(C7948a c7948a) {
            this.f43346a = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && C19981l.m26521c(this.f43346a, ((e) obj).f43346a);
        }

        public final int hashCode() {
            C7948a c7948a = this.f43346a;
            if (c7948a == null) {
                return 0;
            }
            return c7948a.hashCode();
        }

        public final String toString() {
            return "ICloudReauthFailedError(error=" + this.f43346a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final C7948a f43347a;

        public f(C7948a c7948a) {
            this.f43347a = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && C19981l.m26521c(this.f43347a, ((f) obj).f43347a);
        }

        public final int hashCode() {
            C7948a c7948a = this.f43347a;
            if (c7948a == null) {
                return 0;
            }
            return c7948a.hashCode();
        }

        public final String toString() {
            return "ITunesPaymentInfoError(error=" + this.f43347a + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final String f43348a;

        /* JADX INFO: renamed from: b */
        public final String f43349b;

        /* JADX INFO: renamed from: c */
        public final C7948a f43350c;

        public g(String str, String str2, C7948a c7948a) {
            this.f43348a = str;
            this.f43349b = str2;
            this.f43350c = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return C19981l.m26521c(this.f43348a, gVar.f43348a) && C19981l.m26521c(this.f43349b, gVar.f43349b) && C19981l.m26521c(this.f43350c, gVar.f43350c);
        }

        public final int hashCode() {
            String str = this.f43348a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f43349b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            C7948a c7948a = this.f43350c;
            return iHashCode2 + (c7948a != null ? c7948a.hashCode() : 0);
        }

        public final String toString() {
            return "ShowErrorDialog(title=" + this.f43348a + ", message=" + this.f43349b + ", error=" + this.f43350c + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC12039a {

        /* JADX INFO: renamed from: a */
        public final C7948a f43351a;

        public h(C7948a c7948a) {
            this.f43351a = c7948a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && C19981l.m26521c(this.f43351a, ((h) obj).f43351a);
        }

        public final int hashCode() {
            C7948a c7948a = this.f43351a;
            if (c7948a == null) {
                return 0;
            }
            return c7948a.hashCode();
        }

        public final String toString() {
            return "WrongCredentialsError(error=" + this.f43351a + ")";
        }
    }
}
