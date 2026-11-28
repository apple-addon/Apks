package p133G3;

import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0519d0;
import p118F9.C1365k;

/* JADX INFO: renamed from: G3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1504s extends C1493h {

    /* JADX INFO: renamed from: g */
    public static final Pattern f4651g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: h */
    public static final Pattern f4652h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: j */
    public static final Pattern f4653j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX WARN: Code duplicated, block: B:28:0x009d A[PHI: r2
      0x009d: PHI (r2v16 java.util.regex.Matcher) = (r2v10 java.util.regex.Matcher), (r2v8 java.util.regex.Matcher) binds: [B:26:0x0093, B:22:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX INFO: renamed from: e */
    public static C1504s m2593e(File file, long j10, long j11, C1495j c1495j) {
        File file2;
        long j12;
        String strGroup;
        File fileM2594g;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            String name2 = file.getName();
            Matcher matcher = f4652h.matcher(name2);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                strGroup.getClass();
                int i10 = C0519d0.f1713a;
                int length = strGroup.length();
                int iEnd = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    if (strGroup.charAt(i12) == '%') {
                        i11++;
                    }
                }
                if (i11 != 0) {
                    int i13 = length - (i11 * 2);
                    StringBuilder sb2 = new StringBuilder(i13);
                    Matcher matcher2 = C0519d0.f1721i.matcher(strGroup);
                    while (i11 > 0 && matcher2.find()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        char c10 = (char) Integer.parseInt(strGroup2, 16);
                        sb2.append((CharSequence) strGroup, iEnd, matcher2.start());
                        sb2.append(c10);
                        iEnd = matcher2.end();
                        i11--;
                    }
                    if (iEnd < length) {
                        sb2.append((CharSequence) strGroup, iEnd, length);
                    }
                    if (sb2.length() != i13) {
                        strGroup = null;
                    } else {
                        strGroup = sb2.toString();
                    }
                }
            } else {
                matcher = f4651g.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    strGroup.getClass();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup == null) {
                fileM2594g = null;
            } else {
                File parentFile = file.getParentFile();
                parentFile.getClass();
                C1494i c1494iM2568d = c1495j.m2568d(strGroup);
                String strGroup3 = matcher.group(2);
                strGroup3.getClass();
                long j13 = Long.parseLong(strGroup3);
                String strGroup4 = matcher.group(3);
                strGroup4.getClass();
                fileM2594g = m2594g(parentFile, c1494iM2568d.f4608a, j13, Long.parseLong(strGroup4));
                if (!file.renameTo(fileM2594g)) {
                    fileM2594g = null;
                }
            }
            if (fileM2594g == null) {
                return null;
            }
            file2 = fileM2594g;
            name = fileM2594g.getName();
        }
        Matcher matcher3 = f4653j.matcher(name);
        if (!matcher3.matches()) {
            return null;
        }
        String strGroup5 = matcher3.group(1);
        strGroup5.getClass();
        String str = c1495j.f4616b.get(Integer.parseInt(strGroup5));
        if (str == null) {
            return null;
        }
        long length2 = j10 == -1 ? file2.length() : j10;
        if (length2 == 0) {
            return null;
        }
        String strGroup6 = matcher3.group(2);
        strGroup6.getClass();
        long j14 = Long.parseLong(strGroup6);
        if (j11 == C16311C.TIME_UNSET) {
            String strGroup7 = matcher3.group(3);
            strGroup7.getClass();
            j12 = Long.parseLong(strGroup7);
        } else {
            j12 = j11;
        }
        return new C1504s(str, j14, length2, j12, file2);
    }

    /* JADX INFO: renamed from: g */
    public static File m2594g(File file, int i10, long j10, long j11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(".");
        sb2.append(j10);
        sb2.append(".");
        return new File(file, C1365k.m2298b(j11, ".v3.exo", sb2));
    }
}
