package com.apple.android.music.common.viewmodel;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.apple.android.music.common.viewmodel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0508a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42145a;

        public C0508a(Y8.a aVar) {
            this.f42145a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0508a) && l.c(this.f42145a, ((C0508a) obj).f42145a);
        }

        public final int hashCode() {
            Y8.a aVar = this.f42145a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "AccountDisabledError(error=" + this.f42145a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f42147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Y8.a f42148c;

        public b(String str, String str2, Y8.a aVar) {
            this.f42146a = str;
            this.f42147b = str2;
            this.f42148c = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f42146a, bVar.f42146a) && l.c(this.f42147b, bVar.f42147b) && l.c(this.f42148c, bVar.f42148c);
        }

        public final int hashCode() {
            String str = this.f42146a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f42147b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Y8.a aVar = this.f42148c;
            return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        }

        public final String toString() {
            return "AlreadyFamilyMember(title=" + this.f42146a + ", message=" + this.f42147b + ", error=" + this.f42148c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42149a;

        public d(Y8.a aVar) {
            this.f42149a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && l.c(this.f42149a, ((d) obj).f42149a);
        }

        public final int hashCode() {
            Y8.a aVar = this.f42149a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "Hsa1NotSupportedError(error=" + this.f42149a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42150a;

        public e(Y8.a aVar) {
            this.f42150a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && l.c(this.f42150a, ((e) obj).f42150a);
        }

        public final int hashCode() {
            Y8.a aVar = this.f42150a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "ICloudReauthFailedError(error=" + this.f42150a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42151a;

        public f(Y8.a aVar) {
            this.f42151a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && l.c(this.f42151a, ((f) obj).f42151a);
        }

        public final int hashCode() {
            Y8.a aVar = this.f42151a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "ITunesPaymentInfoError(error=" + this.f42151a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f42153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Y8.a f42154c;

        public g(String str, String str2, Y8.a aVar) {
            this.f42152a = str;
            this.f42153b = str2;
            this.f42154c = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return l.c(this.f42152a, gVar.f42152a) && l.c(this.f42153b, gVar.f42153b) && l.c(this.f42154c, gVar.f42154c);
        }

        public final int hashCode() {
            String str = this.f42152a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f42153b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Y8.a aVar = this.f42154c;
            return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        }

        public final String toString() {
            return "ShowErrorDialog(title=" + this.f42152a + ", message=" + this.f42153b + ", error=" + this.f42154c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y8.a f42155a;

        public h(Y8.a aVar) {
            this.f42155a = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && l.c(this.f42155a, ((h) obj).f42155a);
        }

        public final int hashCode() {
            Y8.a aVar = this.f42155a;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public final String toString() {
            return "WrongCredentialsError(error=" + this.f42155a + ")";
        }
    }
}
