package p771n2;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.playback.C13449BR;
import java.io.IOException;
import java.util.List;
import p875t2.C23260m;

/* JADX INFO: renamed from: n2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20732f extends C20733g {
    /* JADX INFO: renamed from: b */
    public static Font m27306b(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : C13449BR.sidePadding, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM27308d = m27308d(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iM27308d2 = m27308d(fontStyle, font2.getStyle());
            if (iM27308d2 < iM27308d) {
                font = font2;
                iM27308d = iM27308d2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: c */
    public static FontFamily m27307c(C23260m[] c23260mArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (C23260m c23260m : c23260mArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c23260m.f77595a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c23260m.f77597c).setSlant(c23260m.f77598d ? 1 : 0).setTtcIndex(c23260m.f77596b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th2) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException unused) {
                continue;
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: d */
    public static int m27308d(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m27309a(Context context, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM27307c = m27307c((C23260m[]) list.get(0), contentResolver);
            if (fontFamilyM27307c == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM27307c);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyM27307c2 = m27307c((C23260m[]) list.get(i11), contentResolver);
                if (fontFamilyM27307c2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM27307c2);
                }
            }
            return customFallbackBuilder.setStyle(m27306b(fontFamilyM27307c, i10).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
