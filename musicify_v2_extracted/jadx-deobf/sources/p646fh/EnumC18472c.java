package p646fh;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: fh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC18472c {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, C16311C.ISO88591_NAME),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, C16311C.UTF8_NAME),
    ASCII(new int[]{27, C13449BR.hideEllipse}, C16311C.ASCII_NAME),
    Big5(new int[]{28}, new String[0]),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");

    private final String[] otherEncodingNames;
    private final int[] values;
    private static final Map<Integer, EnumC18472c> VALUE_TO_ECI = new HashMap();
    private static final Map<String, EnumC18472c> NAME_TO_ECI = new HashMap();

    static {
        for (EnumC18472c enumC18472c : values()) {
            for (int i10 : enumC18472c.values) {
                VALUE_TO_ECI.put(Integer.valueOf(i10), enumC18472c);
            }
            NAME_TO_ECI.put(enumC18472c.name(), enumC18472c);
            for (String str : enumC18472c.otherEncodingNames) {
                NAME_TO_ECI.put(str, enumC18472c);
            }
        }
    }

    EnumC18472c() {
        throw null;
    }

    EnumC18472c(int i10, String... strArr) {
        this.values = new int[]{i10};
        this.otherEncodingNames = strArr;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC18472c m24624a(Charset charset) {
        return NAME_TO_ECI.get(charset.name());
    }

    /* JADX INFO: renamed from: e */
    public static EnumC18472c m24625e(String str) {
        return NAME_TO_ECI.get(str);
    }

    /* JADX INFO: renamed from: g */
    public final int m24626g() {
        return this.values[0];
    }

    EnumC18472c(int[] iArr, String... strArr) {
        this.values = iArr;
        this.otherEncodingNames = strArr;
    }
}
