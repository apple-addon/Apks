package p149Gj;

import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p133G3.C1491f;
import p134G4.C1505A;

/* JADX INFO: renamed from: Gj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1714e {

    /* JADX INFO: renamed from: d */
    public static final C1714e f5578d;

    /* JADX INFO: renamed from: a */
    public final boolean f5579a;

    /* JADX INFO: renamed from: b */
    public final a f5580b;

    /* JADX INFO: renamed from: c */
    public final b f5581c;

    /* JADX INFO: renamed from: Gj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: i */
        public static final a f5582i = new a(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF, "  ", "", "", "");

        /* JADX INFO: renamed from: a */
        public final int f5583a;

        /* JADX INFO: renamed from: b */
        public final int f5584b;

        /* JADX INFO: renamed from: c */
        public final String f5585c;

        /* JADX INFO: renamed from: d */
        public final String f5586d;

        /* JADX INFO: renamed from: e */
        public final String f5587e;

        /* JADX INFO: renamed from: f */
        public final String f5588f;

        /* JADX INFO: renamed from: g */
        public final boolean f5589g;

        /* JADX INFO: renamed from: h */
        public final boolean f5590h;

        public a(int i10, int i11, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
            C19981l.m26525g(groupSeparator, "groupSeparator");
            C19981l.m26525g(byteSeparator, "byteSeparator");
            C19981l.m26525g(bytePrefix, "bytePrefix");
            C19981l.m26525g(byteSuffix, "byteSuffix");
            this.f5583a = i10;
            this.f5584b = i11;
            this.f5585c = groupSeparator;
            this.f5586d = byteSeparator;
            this.f5587e = bytePrefix;
            this.f5588f = byteSuffix;
            boolean z10 = false;
            this.f5589g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            if (bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1) {
                z10 = true;
            }
            this.f5590h = z10;
            if (C1715f.m2918d(groupSeparator) || C1715f.m2918d(byteSeparator) || C1715f.m2918d(bytePrefix)) {
                return;
            }
            C1715f.m2918d(byteSuffix);
        }

        /* JADX INFO: renamed from: a */
        public final void m2916a(String str, StringBuilder sb2) {
            sb2.append(str);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f5583a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f5584b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f5585c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f5586d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f5587e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(str);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f5588f);
            sb2.append("\"");
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(\n");
            m2916a("    ", sb2);
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Gj.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public static final b f5591b = new b();

        /* JADX INFO: renamed from: a */
        public final boolean f5592a = true;

        public b() {
            if (C1715f.m2918d("")) {
                return;
            }
            C1715f.m2918d("");
        }

        /* JADX INFO: renamed from: a */
        public final void m2917a(String str, StringBuilder sb2) {
            C1505A.m2596c(sb2, str, "prefix = \"", "", "\",");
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
            m2917a("    ", sb2);
            sb2.append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a aVar = a.f5582i;
        b bVar = b.f5591b;
        f5578d = new C1714e(false, aVar, bVar);
        new C1714e(true, aVar, bVar);
    }

    public C1714e(boolean z10, a bytes, b number) {
        C19981l.m26525g(bytes, "bytes");
        C19981l.m26525g(number, "number");
        this.f5579a = z10;
        this.f5580b = bytes;
        this.f5581c = number;
    }

    public final String toString() {
        StringBuilder sbM2562c = C1491f.m2562c("HexFormat(\n    upperCase = ");
        sbM2562c.append(this.f5579a);
        sbM2562c.append(",\n    bytes = BytesHexFormat(\n");
        this.f5580b.m2916a("        ", sbM2562c);
        sbM2562c.append('\n');
        sbM2562c.append("    ),");
        sbM2562c.append('\n');
        sbM2562c.append("    number = NumberHexFormat(");
        sbM2562c.append('\n');
        this.f5581c.m2917a("        ", sbM2562c);
        sbM2562c.append('\n');
        sbM2562c.append("    )");
        sbM2562c.append('\n');
        sbM2562c.append(")");
        return sbM2562c.toString();
    }
}
