package G3;

import C3.d0;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f4630g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f4631h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f4632j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX WARN: Code duplicated, block: B:28:0x009d A[PHI: r2
      0x009d: PHI (r2v16 java.util.regex.Matcher) = (r2v10 java.util.regex.Matcher), (r2v8 java.util.regex.Matcher) binds: [B:26:0x0093, B:22:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    public static s e(File file, long j10, long j11, j jVar) {
        File file2;
        long j12;
        String strGroup;
        File fileG;
        String name = file.getName();
        if (name.endsWith(".v3.exo")) {
            file2 = file;
        } else {
            String name2 = file.getName();
            Matcher matcher = f4631h.matcher(name2);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                strGroup.getClass();
                int i10 = d0.f1720a;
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
                    Matcher matcher2 = d0.f1728i.matcher(strGroup);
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
                matcher = f4630g.matcher(name2);
                if (matcher.matches()) {
                    strGroup = matcher.group(1);
                    strGroup.getClass();
                } else {
                    strGroup = null;
                }
            }
            if (strGroup == null) {
                fileG = null;
            } else {
                File parentFile = file.getParentFile();
                parentFile.getClass();
                i iVarD = jVar.d(strGroup);
                String strGroup3 = matcher.group(2);
                strGroup3.getClass();
                long j13 = Long.parseLong(strGroup3);
                String strGroup4 = matcher.group(3);
                strGroup4.getClass();
                fileG = g(parentFile, iVarD.f4587a, j13, Long.parseLong(strGroup4));
                if (!file.renameTo(fileG)) {
                    fileG = null;
                }
            }
            if (fileG == null) {
                return null;
            }
            file2 = fileG;
            name = fileG.getName();
        }
        Matcher matcher3 = f4632j.matcher(name);
        if (!matcher3.matches()) {
            return null;
        }
        String strGroup5 = matcher3.group(1);
        strGroup5.getClass();
        String str = jVar.f4595b.get(Integer.parseInt(strGroup5));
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
        if (j11 == C.TIME_UNSET) {
            String strGroup7 = matcher3.group(3);
            strGroup7.getClass();
            j12 = Long.parseLong(strGroup7);
        } else {
            j12 = j11;
        }
        return new s(str, j14, length2, j12, file2);
    }

    public static File g(File file, int i10, long j10, long j11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(".");
        sb2.append(j10);
        sb2.append(".");
        return new File(file, F9.k.b(j11, ".v3.exo", sb2));
    }
}
