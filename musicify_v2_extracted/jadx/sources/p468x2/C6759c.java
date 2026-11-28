package p468x2;

import J3.B;
import J3.O;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: renamed from: x2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6759c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f82842a;

    /* JADX INFO: renamed from: x2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentInfo.Builder f82843a;

        public a(ClipData clipData, int i10) {
            this.f82843a = Q0.b.b(clipData, i10);
        }

        @Override // p468x2.C6759c.b
        public final void a(Bundle bundle) {
            this.f82843a.setExtras(bundle);
        }

        @Override // p468x2.C6759c.b
        public final void b(Uri uri) {
            this.f82843a.setLinkUri(uri);
        }

        @Override // p468x2.C6759c.b
        public final C6759c build() {
            return new C6759c(new d(this.f82843a.build()));
        }

        @Override // p468x2.C6759c.b
        public final void c(int i10) {
            this.f82843a.setFlags(i10);
        }
    }

    /* JADX INFO: renamed from: x2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(Bundle bundle);

        void b(Uri uri);

        C6759c build();

        void c(int i10);
    }

    /* JADX INFO: renamed from: x2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0883c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClipData f82844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f82845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f82846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f82847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f82848e;

        @Override // p468x2.C6759c.b
        public final void a(Bundle bundle) {
            this.f82848e = bundle;
        }

        @Override // p468x2.C6759c.b
        public final void b(Uri uri) {
            this.f82847d = uri;
        }

        @Override // p468x2.C6759c.b
        public final C6759c build() {
            return new C6759c(new f(this));
        }

        @Override // p468x2.C6759c.b
        public final void c(int i10) {
            this.f82846c = i10;
        }
    }

    /* JADX INFO: renamed from: x2.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentInfo f82849a;

        public d(ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f82849a = O.a(contentInfo);
        }

        @Override // p468x2.C6759c.e
        public final int D() {
            return this.f82849a.getFlags();
        }

        @Override // p468x2.C6759c.e
        public final ClipData a() {
            return this.f82849a.getClip();
        }

        @Override // p468x2.C6759c.e
        public final ContentInfo b() {
            return this.f82849a;
        }

        @Override // p468x2.C6759c.e
        public final int h() {
            return this.f82849a.getSource();
        }

        public final String toString() {
            return "ContentInfoCompat{" + this.f82849a + "}";
        }
    }

    /* JADX INFO: renamed from: x2.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        int D();

        ClipData a();

        ContentInfo b();

        int h();
    }

    /* JADX INFO: renamed from: x2.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ClipData f82850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f82851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f82853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f82854e;

        public f(C0883c c0883c) {
            ClipData clipData = c0883c.f82844a;
            clipData.getClass();
            this.f82850a = clipData;
            int i10 = c0883c.f82845b;
            if (i10 < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
            }
            if (i10 > 5) {
                Locale locale2 = Locale.US;
                throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
            }
            this.f82851b = i10;
            int i11 = c0883c.f82846c;
            if ((i11 & 1) == i11) {
                this.f82852c = i11;
                this.f82853d = c0883c.f82847d;
                this.f82854e = c0883c.f82848e;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }

        @Override // p468x2.C6759c.e
        public final int D() {
            return this.f82852c;
        }

        @Override // p468x2.C6759c.e
        public final ClipData a() {
            return this.f82850a;
        }

        @Override // p468x2.C6759c.e
        public final ContentInfo b() {
            return null;
        }

        @Override // p468x2.C6759c.e
        public final int h() {
            return this.f82851b;
        }

        public final String toString() {
            String strValueOf;
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f82850a.getDescription());
            sb2.append(", source=");
            int i10 = this.f82851b;
            if (i10 == 0) {
                strValueOf = "SOURCE_APP";
            } else if (i10 == 1) {
                strValueOf = "SOURCE_CLIPBOARD";
            } else if (i10 == 2) {
                strValueOf = "SOURCE_INPUT_METHOD";
            } else if (i10 == 3) {
                strValueOf = "SOURCE_DRAG_AND_DROP";
            } else if (i10 != 4) {
                strValueOf = i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
            } else {
                strValueOf = "SOURCE_AUTOFILL";
            }
            sb2.append(strValueOf);
            sb2.append(", flags=");
            int i11 = this.f82852c;
            sb2.append((i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11));
            Uri uri = this.f82853d;
            if (uri == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb2.append(str);
            return B.a(sb2, this.f82854e != null ? ", hasExtras" : "", "}");
        }
    }

    public C6759c(e eVar) {
        this.f82842a = eVar;
    }

    public final String toString() {
        return this.f82842a.toString();
    }
}
