package p943x2;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;
import p195J3.C2446B;
import p195J3.C2472O;
import p336Q0.C4714b;

/* JADX INFO: renamed from: x2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24881c {

    /* JADX INFO: renamed from: a */
    public final e f84691a;

    /* JADX INFO: renamed from: x2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a */
        public final ContentInfo.Builder f84692a;

        public a(ClipData clipData, int i10) {
            this.f84692a = C4714b.m7000b(clipData, i10);
        }

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: a */
        public final void mo31029a(Bundle bundle) {
            this.f84692a.setExtras(bundle);
        }

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: b */
        public final void mo31030b(Uri uri) {
            this.f84692a.setLinkUri(uri);
        }

        @Override // p943x2.C24881c.b
        public final C24881c build() {
            return new C24881c(new d(this.f84692a.build()));
        }

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: c */
        public final void mo31031c(int i10) {
            this.f84692a.setFlags(i10);
        }
    }

    /* JADX INFO: renamed from: x2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo31029a(Bundle bundle);

        /* JADX INFO: renamed from: b */
        void mo31030b(Uri uri);

        C24881c build();

        /* JADX INFO: renamed from: c */
        void mo31031c(int i10);
    }

    /* JADX INFO: renamed from: x2.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        public ClipData f84693a;

        /* JADX INFO: renamed from: b */
        public int f84694b;

        /* JADX INFO: renamed from: c */
        public int f84695c;

        /* JADX INFO: renamed from: d */
        public Uri f84696d;

        /* JADX INFO: renamed from: e */
        public Bundle f84697e;

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: a */
        public final void mo31029a(Bundle bundle) {
            this.f84697e = bundle;
        }

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: b */
        public final void mo31030b(Uri uri) {
            this.f84696d = uri;
        }

        @Override // p943x2.C24881c.b
        public final C24881c build() {
            return new C24881c(new f(this));
        }

        @Override // p943x2.C24881c.b
        /* JADX INFO: renamed from: c */
        public final void mo31031c(int i10) {
            this.f84695c = i10;
        }
    }

    /* JADX INFO: renamed from: x2.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements e {

        /* JADX INFO: renamed from: a */
        public final ContentInfo f84698a;

        public d(ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f84698a = C2472O.m3932a(contentInfo);
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: D */
        public final int mo31032D() {
            return this.f84698a.getFlags();
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: a */
        public final ClipData mo31033a() {
            return this.f84698a.getClip();
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: b */
        public final ContentInfo mo31034b() {
            return this.f84698a;
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: h */
        public final int mo31035h() {
            return this.f84698a.getSource();
        }

        public final String toString() {
            return "ContentInfoCompat{" + this.f84698a + "}";
        }
    }

    /* JADX INFO: renamed from: x2.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: D */
        int mo31032D();

        /* JADX INFO: renamed from: a */
        ClipData mo31033a();

        /* JADX INFO: renamed from: b */
        ContentInfo mo31034b();

        /* JADX INFO: renamed from: h */
        int mo31035h();
    }

    /* JADX INFO: renamed from: x2.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements e {

        /* JADX INFO: renamed from: a */
        public final ClipData f84699a;

        /* JADX INFO: renamed from: b */
        public final int f84700b;

        /* JADX INFO: renamed from: c */
        public final int f84701c;

        /* JADX INFO: renamed from: d */
        public final Uri f84702d;

        /* JADX INFO: renamed from: e */
        public final Bundle f84703e;

        public f(c cVar) {
            ClipData clipData = cVar.f84693a;
            clipData.getClass();
            this.f84699a = clipData;
            int i10 = cVar.f84694b;
            if (i10 < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
            }
            if (i10 > 5) {
                Locale locale2 = Locale.US;
                throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
            }
            this.f84700b = i10;
            int i11 = cVar.f84695c;
            if ((i11 & 1) == i11) {
                this.f84701c = i11;
                this.f84702d = cVar.f84696d;
                this.f84703e = cVar.f84697e;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: D */
        public final int mo31032D() {
            return this.f84701c;
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: a */
        public final ClipData mo31033a() {
            return this.f84699a;
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: b */
        public final ContentInfo mo31034b() {
            return null;
        }

        @Override // p943x2.C24881c.e
        /* JADX INFO: renamed from: h */
        public final int mo31035h() {
            return this.f84700b;
        }

        public final String toString() {
            String strValueOf;
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f84699a.getDescription());
            sb2.append(", source=");
            int i10 = this.f84700b;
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
            int i11 = this.f84701c;
            sb2.append((i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11));
            Uri uri = this.f84702d;
            if (uri == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb2.append(str);
            return C2446B.m3847a(sb2, this.f84703e != null ? ", hasExtras" : "", "}");
        }
    }

    public C24881c(e eVar) {
        this.f84691a = eVar;
    }

    public final String toString() {
        return this.f84691a.toString();
    }
}
