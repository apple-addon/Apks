package p171i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p171i.a<p152h.k, android.net.Uri> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.lang.String a(i.c.f r2) {
                boolean r0 = r2 instanceof i.c.d
                if (r0 == 0) goto L7
                java.lang.String r2 = "image/*"
                return r2
            L7:
                boolean r0 = r2 instanceof i.c.e
                r1 = 0
                if (r0 == 0) goto Ld
                return r1
            Ld:
                boolean r2 = r2 instanceof p171i.c.C0702c
                if (r2 == 0) goto L12
                return r1
            L12:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends i.c.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final i.c.b.a f59383a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f59384b = 0;

            static {
                    i.c$b$a r0 = new i.c$b$a
                    r0.<init>()
                    i.c.b.a.f59383a = r0
                    r0 = 1
                    i.c.b.a.f59384b = r0
                    return
            }

            @Override // i.c.b
            public final int a() {
                    r0 = this;
                    int r0 = i.c.b.a.f59384b
                    return r0
            }
        }

        public abstract int a();
    }

    /* JADX INFO: renamed from: i.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0702c implements i.c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p171i.c.C0702c f59385a = null;

        static {
                i.c$c r0 = new i.c$c
                r0.<init>()
                p171i.c.C0702c.f59385a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements i.c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i.c.d f59386a = null;

        static {
                i.c$d r0 = new i.c$d
                r0.<init>()
                i.c.d.f59386a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements i.c.f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
    }

    @Override // p171i.a
    public final android.content.Intent a(android.content.Context r4, p152h.k r5) {
            r3 = this;
            h.k r5 = (p152h.k) r5
            java.lang.String r3 = "input"
            kotlin.jvm.internal.l.g(r5, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r3 < r0) goto Le
            goto L17
        Le:
            r3 = 30
            int r3 = android.os.ext.SdkExtensions.getExtensionVersion(r3)
            r0 = 2
            if (r3 < r0) goto L33
        L17:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "android.provider.action.PICK_IMAGES"
            r3.<init>(r4)
            i.c$f r4 = r5.f58973a
            java.lang.String r4 = i.c.a.a(r4)
            r3.setType(r4)
            i.c$b r4 = r5.f58974b
            int r4 = r4.a()
            java.lang.String r5 = "android.provider.extra.PICK_IMAGES_LAUNCH_TAB"
            r3.putExtra(r5, r4)
            return r3
        L33:
            android.content.pm.PackageManager r3 = r4.getPackageManager()
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "androidx.activity.result.contract.action.PICK_IMAGES"
            r0.<init>(r1)
            r2 = 1114112(0x110000, float:1.561203E-39)
            android.content.pm.ResolveInfo r3 = r3.resolveActivity(r0, r2)
            if (r3 == 0) goto L82
            android.content.pm.PackageManager r3 = r4.getPackageManager()
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r1)
            android.content.pm.ResolveInfo r3 = r3.resolveActivity(r4, r2)
            if (r3 == 0) goto L7a
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r1)
            android.content.pm.ApplicationInfo r0 = r3.applicationInfo
            java.lang.String r0 = r0.packageName
            java.lang.String r3 = r3.name
            r4.setClassName(r0, r3)
            i.c$f r3 = r5.f58973a
            java.lang.String r3 = i.c.a.a(r3)
            r4.setType(r3)
            i.c$b r3 = r5.f58974b
            int r3 = r3.a()
            java.lang.String r5 = "androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB"
            r4.putExtra(r5, r3)
            return r4
        L7a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Required value was null."
            r3.<init>(r4)
            throw r3
        L82:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "android.intent.action.OPEN_DOCUMENT"
            r3.<init>(r4)
            i.c$f r4 = r5.f58973a
            java.lang.String r4 = i.c.a.a(r4)
            r3.setType(r4)
            java.lang.String r4 = r3.getType()
            if (r4 != 0) goto Laa
            java.lang.String r4 = "*/*"
            r3.setType(r4)
            java.lang.String r4 = "image/*"
            java.lang.String r5 = "video/*"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5}
            java.lang.String r5 = "android.intent.extra.MIME_TYPES"
            r3.putExtra(r5, r4)
        Laa:
            return r3
    }

    @Override // p171i.a
    public final p171i.a.C0701a<android.net.Uri> b(android.content.Context r1, p152h.k r2) {
            r0 = this;
            h.k r2 = (p152h.k) r2
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }

    @Override // p171i.a
    public final android.net.Uri c(int r3, android.content.Intent r4) {
            r2 = this;
            r2 = -1
            r0 = 0
            if (r3 != r2) goto L5
            goto L6
        L5:
            r4 = r0
        L6:
            if (r4 == 0) goto L51
            android.net.Uri r2 = r4.getData()
            if (r2 != 0) goto L50
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            android.net.Uri r3 = r4.getData()
            if (r3 == 0) goto L1c
            r2.add(r3)
        L1c:
            android.content.ClipData r3 = r4.getClipData()
            if (r3 != 0) goto L2b
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L2b
            bi.x r2 = p042bi.x.f36258a
            goto L4a
        L2b:
            if (r3 == 0) goto L44
            int r4 = r3.getItemCount()
            r0 = 0
        L32:
            if (r0 >= r4) goto L44
            android.content.ClipData$Item r1 = r3.getItemAt(r0)
            android.net.Uri r1 = r1.getUri()
            if (r1 == 0) goto L41
            r2.add(r1)
        L41:
            int r0 = r0 + 1
            goto L32
        L44:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r2 = r3
        L4a:
            java.lang.Object r2 = p042bi.v.d0(r2)
            android.net.Uri r2 = (android.net.Uri) r2
        L50:
            return r2
        L51:
            return r0
    }
}
