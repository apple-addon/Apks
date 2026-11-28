package com.apple.android.music.utils;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Date;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.apple.android.music.utils.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C15506L0 {

    /* JADX INFO: renamed from: a */
    public static Formatter f52528a;

    /* JADX INFO: renamed from: b */
    public static StringBuilder f52529b;

    /* JADX INFO: renamed from: c */
    public static final Pattern f52530c = Pattern.compile("<(\"[^\"]*\"|'[^']*'|[^'\">])*>");

    /* JADX INFO: renamed from: d */
    public static final Pattern f52531d = Pattern.compile("&\\w*;");

    /* JADX INFO: renamed from: a */
    public static boolean m19366a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.isLetter(str.codePointAt(i10))) {
                char cCharAt = str.charAt(i10);
                return cCharAt >= 1424 && cCharAt <= 1791;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m19367b(Context context, int i10) {
        int i11;
        if (i10 == 2) {
            i11 = R.string.video;
        } else if (i10 == 3) {
            i11 = R.string.album;
        } else if (i10 != 4) {
            i11 = i10 != 6 ? R.string.song : R.string.artists;
        } else {
            i11 = R.string.playlist;
        }
        return context.getString(i11);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19368c(String str) {
        Matcher matcher = f52530c.matcher(str);
        Stack stack = new Stack();
        boolean z10 = false;
        while (matcher.find()) {
            String lowerCase = matcher.group().replaceAll("<|>", "").toLowerCase();
            if (lowerCase.charAt(lowerCase.length() - 1) != '/') {
                if (lowerCase.charAt(0) != '/') {
                    stack.push(lowerCase);
                } else {
                    if (stack.isEmpty()) {
                        return false;
                    }
                    if (!((String) stack.pop()).split(" ")[0].equals(lowerCase.replaceAll("/", ""))) {
                        return false;
                    }
                }
            }
            z10 = true;
        }
        if (f52531d.matcher(str).find()) {
            return true;
        }
        if (!z10) {
            return false;
        }
        int size = stack.size();
        while (!stack.isEmpty()) {
            String str2 = (String) stack.pop();
            if (str2 != null && str2.equals(TtmlNode.TAG_BR)) {
                size--;
            }
        }
        return size == 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m19369d(Date date, Date date2, boolean z10, int... iArr) {
        if (f52528a == null) {
            f52529b = new StringBuilder(50);
            f52528a = new Formatter(f52529b, Locale.getDefault());
        }
        f52529b.setLength(0);
        int i10 = 9;
        if (iArr.length > 0) {
            for (int i11 : iArr) {
                i10 |= i11;
            }
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = DateUtils.formatDateRange(AppleMusicApplication.C10541a.m15193a(), f52528a, date.getTime(), date2.getTime(), i10).toString();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTime(date2);
        return (z10 && gregorianCalendar.get(7) == gregorianCalendar2.get(7)) ? string.replaceAll("\\s", "") : string;
    }
}
