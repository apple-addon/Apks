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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Formatter f51148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static StringBuilder f51149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f51150c = Pattern.compile("<(\"[^\"]*\"|'[^']*'|[^'\">])*>");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f51151d = Pattern.compile("&\\w*;");

    public static boolean a(String str) {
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

    public static String b(Context context, int i10) {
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

    public static boolean c(String str) {
        Matcher matcher = f51150c.matcher(str);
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
        if (f51151d.matcher(str).find()) {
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

    public static String d(Date date, Date date2, boolean z10, int... iArr) {
        if (f51148a == null) {
            f51149b = new StringBuilder(50);
            f51148a = new Formatter(f51149b, Locale.getDefault());
        }
        f51149b.setLength(0);
        int i10 = 9;
        if (iArr.length > 0) {
            for (int i11 : iArr) {
                i10 |= i11;
            }
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = DateUtils.formatDateRange(AppleMusicApplication.a.a(), f51148a, date.getTime(), date2.getTime(), i10).toString();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTime(date2);
        return (z10 && gregorianCalendar.get(7) == gregorianCalendar2.get(7)) ? string.replaceAll("\\s", "") : string;
    }
}
