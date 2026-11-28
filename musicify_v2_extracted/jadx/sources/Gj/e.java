package Gj;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f5532d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5535c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f5536i = new a(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f5541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f5542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f5543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f5544h;

        public a(int i10, int i11, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
            kotlin.jvm.internal.l.g(groupSeparator, "groupSeparator");
            kotlin.jvm.internal.l.g(byteSeparator, "byteSeparator");
            kotlin.jvm.internal.l.g(bytePrefix, "bytePrefix");
            kotlin.jvm.internal.l.g(byteSuffix, "byteSuffix");
            this.f5537a = i10;
            this.f5538b = i11;
            this.f5539c = groupSeparator;
            this.f5540d = byteSeparator;
            this.f5541e = bytePrefix;
            this.f5542f = byteSuffix;
            boolean z10 = false;
            this.f5543g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            if (bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1) {
                z10 = true;
            }
            this.f5544h = z10;
            if (f.d(groupSeparator) || f.d(byteSeparator) || f.d(bytePrefix)) {
                return;
            }
            f.d(byteSuffix);
        }

        public final void a(String str, StringBuilder sb2) {
            sb2.append(str);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f5537a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f5538b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f5539c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f5540d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f5541e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f5542f);
            sb2.append("\"");
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(\n");
            a("    ", sb2);
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5545b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5546a = true;

        public b() {
            if (f.d("")) {
                return;
            }
            f.d("");
        }

        public final void a(String str, StringBuilder sb2) {
            G4.A.c(sb2, str, "prefix = \"", "", "\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("suffix = \"");
            sb2.append("");
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("removeLeadingZeros = ");
            sb2.append(false);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(str);
            sb2.append("minLength = ");
            sb2.append(1);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(\n");
            a("    ", sb2);
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a aVar = a.f5536i;
        b bVar = b.f5545b;
        f5532d = new e(false, aVar, bVar);
        new e(true, aVar, bVar);
    }

    public e(boolean z10, a bytes, b number) {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        kotlin.jvm.internal.l.g(number, "number");
        this.f5533a = z10;
        this.f5534b = bytes;
        this.f5535c = number;
    }

    public final String toString() {
        StringBuilder sbC = G3.f.c("HexFormat(\n    upperCase = ");
        sbC.append(this.f5533a);
        sbC.append(",\n    bytes = BytesHexFormat(\n");
        this.f5534b.a("        ", sbC);
        sbC.append('\n');
        sbC.append("    ),");
        sbC.append('\n');
        sbC.append("    number = NumberHexFormat(");
        sbC.append('\n');
        this.f5535c.a("        ", sbC);
        sbC.append('\n');
        sbC.append("    )");
        sbC.append('\n');
        sbC.append(")");
        return sbC.toString();
    }
}
