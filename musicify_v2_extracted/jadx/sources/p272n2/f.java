package p272n2;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.util.List;
import p392t2.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {
    public static Font b(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : BR.sidePadding, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iD = d(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iD2 = d(fontStyle, font2.getStyle());
            if (iD2 < iD) {
                font = font2;
                iD = iD2;
            }
        }
        return font;
    }

    public static FontFamily c(m[] mVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (m mVar : mVarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(mVar.f75858a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(mVar.f75860c).setSlant(mVar.f75861d ? 1 : 0).setTtcIndex(mVar.f75859b).build();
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

    public static int d(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public final Typeface a(Context context, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyC = c((m[]) list.get(0), contentResolver);
            if (fontFamilyC == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyC);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyC2 = c((m[]) list.get(i11), contentResolver);
                if (fontFamilyC2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyC2);
                }
            }
            return customFallbackBuilder.setStyle(b(fontFamilyC, i10).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
