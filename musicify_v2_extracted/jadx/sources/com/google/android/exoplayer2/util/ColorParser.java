package com.google.android.exoplayer2.util;

import F9.k;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ColorParser {
    private static final Map<String, Integer> COLOR_MAP;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    static {
        HashMap map = new HashMap();
        COLOR_MAP = map;
        k.d(-984833, map, "aliceblue", -332841, "antiquewhite");
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        k.d(-983041, map, "azure", -657956, "beige");
        k.d(-6972, map, "bisque", -16777216, "black");
        k.d(-5171, map, "blanchedalmond", -16776961, "blue");
        k.d(-7722014, map, "blueviolet", -5952982, "brown");
        k.d(-2180985, map, "burlywood", -10510688, "cadetblue");
        k.d(-8388864, map, "chartreuse", -2987746, "chocolate");
        k.d(-32944, map, "coral", -10185235, "cornflowerblue");
        k.d(-1828, map, "cornsilk", -2354116, "crimson");
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        k.d(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        k.d(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        k.d(-29696, map, "darkorange", -6737204, "darkorchid");
        k.d(-7667712, map, "darkred", -1468806, "darksalmon");
        k.d(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        k.d(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        k.d(-1296, map, "floralwhite", -14513374, "forestgreen");
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        k.d(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        k.d(-16744448, map, "green", -5374161, "greenyellow");
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        k.d(-38476, map, "hotpink", -3318692, "indianred");
        k.d(-11861886, map, "indigo", -16, "ivory");
        k.d(-989556, map, "khaki", -1644806, "lavender");
        k.d(-3851, map, "lavenderblush", -8586240, "lawngreen");
        k.d(-1331, map, "lemonchiffon", -5383962, "lightblue");
        k.d(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        k.d(-18751, map, "lightpink", -24454, "lightsalmon");
        k.d(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        k.d(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        k.d(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        k.d(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        k.d(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        k.d(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        k.d(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        k.d(-15132304, map, "midnightblue", -655366, "mintcream");
        k.d(-6943, map, "mistyrose", -6987, "moccasin");
        k.d(-8531, map, "navajowhite", -16777088, "navy");
        k.d(-133658, map, "oldlace", -8355840, "olive");
        k.d(-9728477, map, "olivedrab", -23296, "orange");
        k.d(-47872, map, "orangered", -2461482, "orchid");
        k.d(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        k.d(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        k.d(-4139, map, "papayawhip", -9543, "peachpuff");
        k.d(-3308225, map, "peru", -16181, "pink");
        k.d(-2252579, map, "plum", -5185306, "powderblue");
        k.d(-8388480, map, "purple", -10079335, "rebeccapurple");
        k.d(-65536, map, "red", -4419697, "rosybrown");
        k.d(-12490271, map, "royalblue", -7650029, "saddlebrown");
        k.d(-360334, map, "salmon", -744352, "sandybrown");
        k.d(-13726889, map, "seagreen", -2578, "seashell");
        k.d(-6270419, map, "sienna", -4144960, "silver");
        k.d(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        k.d(-12156236, map, "steelblue", -2968436, "tan");
        k.d(-16744320, map, "teal", -2572328, "thistle");
        k.d(-40121, map, "tomato", 0, "transparent");
        k.d(-12525360, map, "turquoise", -1146130, "violet");
        k.d(-663885, map, "wheat", -1, "white");
        k.d(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    private ColorParser() {
    }

    private static int argb(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int parseColorInternal(String str, boolean z10) {
        Assertions.checkArgument(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i10 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i10;
            }
            if (strReplace.length() == 9) {
                return ((i10 & 255) << 24) | (i10 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith(RGBA)) {
            Matcher matcher = (z10 ? RGBA_PATTERN_FLOAT_ALPHA : RGBA_PATTERN_INT_ALPHA).matcher(strReplace);
            if (matcher.matches()) {
                return argb(z10 ? (int) (Float.parseFloat(matcher.group(4)) * 255.0f) : Integer.parseInt(matcher.group(4), 10), Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (strReplace.startsWith(RGB)) {
            Matcher matcher2 = RGB_PATTERN.matcher(strReplace);
            if (matcher2.matches()) {
                return rgb(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = COLOR_MAP.get(Util.toLowerInvariant(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    public static int parseCssColor(String str) {
        return parseColorInternal(str, true);
    }

    public static int parseTtmlColor(String str) {
        return parseColorInternal(str, false);
    }

    private static int rgb(int i10, int i11, int i12) {
        return argb(255, i10, i11, i12);
    }
}
