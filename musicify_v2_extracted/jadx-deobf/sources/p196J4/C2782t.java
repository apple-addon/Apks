package p196J4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p047C3.C0519d0;
import p047C3.C0550x;
import p118F9.C1357c;
import p217K4.C3204C;
import p217K4.C3205D;
import p217K4.C3211d;
import p217K4.C3232y;
import p217K4.C3233z;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25706G;
import p987z3.C25702C;
import p987z3.C25703D;
import p987z3.C25707H;
import p987z3.C25709J;
import p987z3.C25741t;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: J4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2782t {

    /* JADX INFO: renamed from: a */
    public static final AbstractC6772L<String> f9111a = AbstractC6772L.m9150B("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");

    /* JADX INFO: renamed from: J4.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    /* JADX INFO: renamed from: a */
    public static C3211d.h m4618a(C25744w c25744w, Bitmap bitmap) {
        C3232y c3232yM4626i = m4626i(c25744w, bitmap);
        C25746y c25746y = c25744w.f88928d;
        Boolean bool = c25746y.f89127r;
        int i10 = (bool == null || !bool.booleanValue()) ? 0 : 1;
        Boolean bool2 = c25746y.f89128s;
        if (bool2 != null && bool2.booleanValue()) {
            i10 |= 2;
        }
        return new C3211d.h(c3232yM4626i, i10);
    }

    /* JADX INFO: renamed from: b */
    public static long m4619b(C3204C c3204c, C3233z c3233z, long j10) {
        long j11 = c3204c == null ? 0L : c3204c.f10630c;
        long jM4620c = m4620c(c3204c, c3233z, j10);
        long jM4621d = m4621d(c3233z);
        return jM4621d == C16311C.TIME_UNSET ? Math.max(jM4620c, j11) : C0519d0.m997k(j11, jM4620c, jM4621d);
    }

    /* JADX INFO: renamed from: c */
    public static long m4620c(C3204C c3204c, C3233z c3233z, long j10) {
        if (c3204c == null) {
            return 0L;
        }
        long jMax = c3204c.f10629b;
        if (c3204c.f10628a == 3) {
            Long lValueOf = j10 == C16311C.TIME_UNSET ? null : Long.valueOf(j10);
            jMax = Math.max(0L, jMax + ((long) (c3204c.f10631d * (lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime() - c3204c.f10635h))));
        }
        long j11 = jMax;
        long jM4621d = m4621d(c3233z);
        return jM4621d == C16311C.TIME_UNSET ? Math.max(0L, j11) : C0519d0.m997k(j11, 0L, jM4621d);
    }

    /* JADX INFO: renamed from: d */
    public static long m4621d(C3233z c3233z) {
        if (c3233z == null || !c3233z.f10806a.containsKey("android.media.metadata.DURATION")) {
            return C16311C.TIME_UNSET;
        }
        long jM5092a = c3233z.m5092a("android.media.metadata.DURATION");
        return jM5092a <= 0 ? C16311C.TIME_UNSET : jM5092a;
    }

    /* JADX INFO: renamed from: e */
    public static long m4622e(int i10) {
        switch (i10) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Unrecognized FolderType: "));
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m4623f(long j10) {
        if (j10 == 0) {
            return 0;
        }
        if (j10 == 1) {
            return 1;
        }
        if (j10 == 2) {
            return 2;
        }
        if (j10 == 3) {
            return 3;
        }
        if (j10 == 4) {
            return 4;
        }
        if (j10 == 5) {
            return 5;
        }
        return j10 == 6 ? 6 : 0;
    }

    /* JADX INFO: renamed from: g */
    public static int m4624g(int i10) {
        if (i10 == -110) {
            return 8;
        }
        if (i10 == -109) {
            return 11;
        }
        if (i10 == -6) {
            return 2;
        }
        if (i10 == -2) {
            return 1;
        }
        if (i10 == 1) {
            return 10;
        }
        switch (i10) {
            case -107:
                return 9;
            case -106:
                return 7;
            case -105:
                return 6;
            case -104:
                return 5;
            case -103:
                return 4;
            case -102:
                return 3;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static AbstractServiceC2541A1.a m4625h(Context context, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            bundle.setClassLoader(context.getClassLoader());
            int i10 = bundle.getInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", -1);
            if (i10 >= 0) {
                bundle.remove("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS");
                boolean z10 = true;
                if (i10 != 1) {
                    z10 = false;
                }
                bundle.putBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", z10);
            }
            Bundle bundle2 = Bundle.EMPTY;
            return new AbstractServiceC2541A1.a(bundle, bundle.getBoolean("android.service.media.extra.RECENT"), bundle.getBoolean("android.service.media.extra.OFFLINE"), bundle.getBoolean("android.service.media.extra.SUGGESTED"));
        } catch (Exception unused) {
            Bundle bundle3 = Bundle.EMPTY;
            return new AbstractServiceC2541A1.a(bundle, false, false, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    public static C3232y m4626i(C25744w c25744w, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        byte b10;
        CharSequence charSequence4;
        String str = c25744w.f88925a.equals("") ? null : c25744w.f88925a;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        C25746y c25746y = c25744w.f88928d;
        Bundle bundle = c25746y.f89108J;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        Integer num = c25746y.f89126q;
        boolean z10 = (num == null || num.intValue() == -1) ? false : true;
        Integer num2 = c25746y.f89107I;
        boolean z11 = num2 != null;
        if (z10 || z11) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z10) {
                num.getClass();
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", m4622e(num.intValue()));
            }
            if (z11) {
                num2.getClass();
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num2.intValue());
            }
        }
        AbstractC6765E<String> abstractC6765E = c25746y.f89109K;
        if (!abstractC6765E.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(abstractC6765E));
        }
        CharSequence charSequence5 = c25746y.f89110a;
        CharSequence charSequence6 = c25746y.f89116g;
        CharSequence charSequence7 = c25746y.f89115f;
        CharSequence charSequence8 = c25746y.f89114e;
        if (charSequence8 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence5);
            charSequence = charSequence6;
            charSequence2 = charSequence7;
            charSequence3 = charSequence8;
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 3; i11 < i12; i12 = 3) {
                String[] strArr = C3233z.f10805e;
                if (i10 < strArr.length) {
                    int i13 = i10 + 1;
                    String str2 = strArr[i10];
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1853648227:
                            if (str2.equals("android.media.metadata.ARTIST")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1850878751:
                            if (str2.equals("android.media.metadata.AUTHOR")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1224124471:
                            if (str2.equals("android.media.metadata.WRITER")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 194702059:
                            if (str2.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1058837545:
                            if (str2.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                b10 = 4;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1684534006:
                            if (str2.equals("android.media.metadata.COMPOSER")) {
                                b10 = 5;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1879671865:
                            if (str2.equals("android.media.metadata.ALBUM")) {
                                b10 = 6;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1897146402:
                            if (str2.equals("android.media.metadata.TITLE")) {
                                b10 = 7;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1965214221:
                            if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                b10 = 8;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            charSequence4 = c25746y.f89111b;
                            break;
                        case 1:
                        default:
                            charSequence4 = null;
                            break;
                        case 2:
                            charSequence4 = c25746y.f89099A;
                            break;
                        case 3:
                            charSequence4 = charSequence7;
                            break;
                        case 4:
                            charSequence4 = charSequence6;
                            break;
                        case 5:
                            charSequence4 = c25746y.f89100B;
                            break;
                        case 6:
                            charSequence4 = c25746y.f89112c;
                            break;
                        case 7:
                            charSequence4 = charSequence5;
                            break;
                        case 8:
                            charSequence4 = c25746y.f89113d;
                            break;
                    }
                    if (!TextUtils.isEmpty(charSequence4)) {
                        charSequenceArr[i11] = charSequence4;
                        i11++;
                    }
                    i10 = i13;
                } else {
                    CharSequence charSequence9 = charSequenceArr[0];
                    CharSequence charSequence10 = charSequenceArr[1];
                    charSequence = charSequenceArr[2];
                    charSequence2 = charSequence10;
                    charSequence3 = charSequence9;
                }
            }
            CharSequence charSequence11 = charSequenceArr[0];
            CharSequence charSequence12 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence2 = charSequence12;
            charSequence3 = charSequence11;
        }
        return new C3232y(str, charSequence3, charSequence2, charSequence, bitmap2, c25746y.f89123n, bundle, c25744w.f88930f.f89034a);
    }

    /* JADX INFO: renamed from: j */
    public static C25744w m4627j(C3232y c3232y) {
        c3232y.getClass();
        C25744w.c.a aVar = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C25744w.f.a aVar2 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        String str = c3232y.f10794a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C25744w.h.a aVar3 = new C25744w.h.a();
        aVar3.f89037a = c3232y.f10802j;
        C25744w.h hVar2 = new C25744w.h(aVar3);
        C25746y c25746yM4629l = m4629l(c3232y, 0);
        C25744w.d dVar = new C25744w.d(aVar);
        C25744w.f fVar = new C25744w.f(aVar2);
        if (c25746yM4629l == null) {
            c25746yM4629l = C25746y.f89063L;
        }
        return new C25744w(str2, dVar, null, fVar, c25746yM4629l, hVar2);
    }

    /* JADX INFO: renamed from: k */
    public static C25744w m4628k(String str, C3233z c3233z, int i10) {
        C25744w.h hVar;
        C25744w.c.a aVar = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar2 = new C25744w.f.a();
        C25744w.h hVar2 = C25744w.h.f89030d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = c3233z.f10806a.getCharSequence("android.media.metadata.MEDIA_URI");
        String string = charSequence != null ? charSequence.toString() : null;
        if (string != null) {
            C25744w.h.a aVar3 = new C25744w.h.a();
            aVar3.f89037a = Uri.parse(string);
            hVar = new C25744w.h(aVar3);
        } else {
            hVar = hVar2;
        }
        C25746y c25746yM4630m = m4630m(c3233z, i10);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C25744w.d dVar = new C25744w.d(aVar);
        C25744w.f fVar = new C25744w.f(aVar2);
        if (c25746yM4630m == null) {
            c25746yM4630m = C25746y.f89063L;
        }
        return new C25744w(str2, dVar, null, fVar, c25746yM4630m, hVar);
    }

    /* JADX INFO: renamed from: l */
    public static C25746y m4629l(C3232y c3232y, int i10) {
        C3205D c3205d;
        byte[] bArr;
        if (c3232y == null) {
            return C25746y.f89063L;
        }
        C25746y.a aVar = new C25746y.a();
        aVar.f89151f = c3232y.f10796c;
        aVar.f89152g = c3232y.f10797d;
        aVar.f89159n = c3232y.f10800g;
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                c3205d = new C3205D(i10, -1.0f);
                break;
            default:
                c3205d = null;
                break;
        }
        aVar.f89154i = m4634q(c3205d);
        Bitmap bitmap = c3232y.f10798e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (c3232y.f10799f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        c3232y.f10799f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    C0550x.m1063h("Failed to compress MediaDescriptionCompat artwork", e10);
                }
            }
            bArr = c3232y.f10799f;
        }
        if (bArr != null) {
            aVar.m32174b(bArr, 3);
        }
        Bundle bundle = c3232y.f10801h;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            aVar.f89162q = Integer.valueOf(m4623f(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        aVar.f89163r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            aVar.f89143H = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            aVar.f89145J = AbstractC6765E.m9125y(AbstractC6765E.m9125y(stringArrayList));
        }
        CharSequence charSequence = c3232y.f10795b;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            aVar.f89146a = charSequence;
        } else {
            aVar.f89146a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            aVar.f89150e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            aVar.f89144I = bundle2;
        }
        aVar.f89164s = Boolean.TRUE;
        return new C25746y(aVar);
    }

    /* JADX INFO: renamed from: m */
    public static C25746y m4630m(C3233z c3233z, int i10) {
        CharSequence charSequence;
        CharSequence charSequence2;
        C3205D c3205dM5055a;
        C3205D c3205dM5055a2;
        C3205D c3205d;
        String[] strArr;
        int i11;
        String string;
        if (c3233z == null) {
            return C25746y.f89063L;
        }
        C25746y.a aVar = new C25746y.a();
        Bundle bundle = c3233z.f10806a;
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (charSequence3 != null) {
            charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequence = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i12 = 0;
            int i13 = 0;
            while (i12 < 3) {
                String[] strArr2 = C3233z.f10805e;
                if (i13 >= strArr2.length) {
                    break;
                }
                int i14 = i13 + 1;
                CharSequence charSequence4 = bundle.getCharSequence(strArr2[i13]);
                if (!TextUtils.isEmpty(charSequence4)) {
                    charSequenceArr[i12] = charSequence4;
                    i12++;
                }
                i13 = i14;
            }
            CharSequence charSequence5 = charSequenceArr[0];
            CharSequence charSequence6 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence3 = charSequence5;
            charSequence2 = charSequence6;
        }
        CharSequence charSequence7 = bundle.getCharSequence("android.media.metadata.TITLE");
        if (charSequence7 == null) {
            charSequence7 = charSequence3;
        }
        aVar.f89146a = charSequence7;
        aVar.f89150e = charSequence3;
        aVar.f89151f = charSequence2;
        aVar.f89152g = charSequence;
        aVar.f89147b = bundle.getCharSequence("android.media.metadata.ARTIST");
        aVar.f89148c = bundle.getCharSequence("android.media.metadata.ALBUM");
        aVar.f89149d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        byte[] bArr = null;
        try {
            c3205dM5055a = C3205D.m5055a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e10) {
            C0550x.m1063h("Failed to retrieve a key as Rating.", e10);
            c3205dM5055a = null;
        }
        aVar.f89155j = m4634q(c3205dM5055a);
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long jM5092a = c3233z.m5092a("android.media.metadata.DURATION");
            if (jM5092a >= 0) {
                aVar.m32175c(Long.valueOf(jM5092a));
            }
        }
        try {
            c3205dM5055a2 = C3205D.m5055a(bundle.getParcelable("android.media.metadata.USER_RATING"));
            while (true) {
                if (i11 < 3) {
                    String str = strArr[i11];
                    if (bundle.containsKey(str)) {
                        CharSequence charSequence8 = bundle.getCharSequence(str);
                        if (charSequence8 != null) {
                            string = charSequence8.toString();
                        }
                    } else {
                        i11++;
                    }
                }
                string = null;
            }
        } catch (Exception e11) {
            C0550x.m1063h("Failed to retrieve a key as Rating.", e11);
            c3205dM5055a2 = null;
        }
        AbstractC25706G abstractC25706GM4634q = m4634q(c3205dM5055a2);
        if (abstractC25706GM4634q != null) {
            aVar.f89154i = abstractC25706GM4634q;
        } else {
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    c3205d = new C3205D(i10, -1.0f);
                    break;
                default:
                    c3205d = null;
                    break;
            }
            aVar.f89154i = m4634q(c3205d);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            aVar.f89165t = Integer.valueOf((int) c3233z.m5092a("android.media.metadata.YEAR"));
        }
        strArr = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI"};
        i11 = 0;
        Uri uri = string != null ? Uri.parse(string) : null;
        if (uri != null) {
            aVar.f89159n = uri;
        }
        Bitmap bitmapM5093b = c3233z.m5093b();
        if (bitmapM5093b != null) {
            if (c3233z.f10808c == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapM5093b.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        c3233z.f10808c = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e12) {
                    C0550x.m1063h("Failed to compress MediaMetadataCompat artwork", e12);
                }
            }
            bArr = c3233z.f10808c;
        }
        if (bArr != null) {
            aVar.m32174b(bArr, 3);
        }
        boolean zContainsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        aVar.f89163r = Boolean.valueOf(zContainsKey);
        if (zContainsKey) {
            aVar.f89162q = Integer.valueOf(m4623f(c3233z.m5092a("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            aVar.f89143H = Integer.valueOf((int) c3233z.m5092a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        aVar.f89164s = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        AbstractC6837z0<String> it = f9111a.iterator();
        while (it.hasNext()) {
            bundle2.remove(it.next());
        }
        if (!bundle2.isEmpty()) {
            aVar.f89144I = bundle2;
        }
        return new C25746y(aVar);
    }

    /* JADX INFO: renamed from: n */
    public static C3233z m4631n(C25746y c25746y, String str, Uri uri, long j10, Bitmap bitmap) {
        Long l;
        C3233z.b bVar = new C3233z.b();
        bVar.m5097d("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = c25746y.f89110a;
        if (charSequence != null) {
            bVar.m5098e(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = c25746y.f89114e;
        if (charSequence2 != null) {
            bVar.m5098e(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = c25746y.f89115f;
        if (charSequence3 != null) {
            bVar.m5098e(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = c25746y.f89116g;
        if (charSequence4 != null) {
            bVar.m5098e(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = c25746y.f89111b;
        if (charSequence5 != null) {
            bVar.m5098e(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = c25746y.f89112c;
        if (charSequence6 != null) {
            bVar.m5098e(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = c25746y.f89113d;
        if (charSequence7 != null) {
            bVar.m5098e(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num = c25746y.f89130u;
        if (num != null) {
            bVar.m5095b("android.media.metadata.YEAR", num.intValue());
        }
        CharSequence charSequence8 = c25746y.f89099A;
        if (charSequence8 != null) {
            bVar.m5098e(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = c25746y.f89100B;
        if (charSequence9 != null) {
            bVar.m5098e(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            bVar.m5097d("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = c25746y.f89123n;
        if (uri2 != null) {
            bVar.m5097d("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            bVar.m5097d("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            bVar.m5097d("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            bVar.m5094a("android.media.metadata.DISPLAY_ICON", bitmap);
            bVar.m5094a("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num2 = c25746y.f89126q;
        if (num2 != null && num2.intValue() != -1) {
            bVar.m5095b("android.media.metadata.BT_FOLDER_TYPE", m4622e(num2.intValue()));
        }
        if (j10 == C16311C.TIME_UNSET && (l = c25746y.f89117h) != null) {
            j10 = l.longValue();
        }
        if (j10 == C16311C.TIME_UNSET) {
            j10 = -1;
        }
        bVar.m5095b("android.media.metadata.DURATION", j10);
        C3205D c3205dM4635r = m4635r(c25746y.f89118i);
        if (c3205dM4635r != null) {
            bVar.m5096c("android.media.metadata.USER_RATING", c3205dM4635r);
        }
        C3205D c3205dM4635r2 = m4635r(c25746y.f89119j);
        if (c3205dM4635r2 != null) {
            bVar.m5096c("android.media.metadata.RATING", c3205dM4635r2);
        }
        Integer num3 = c25746y.f89107I;
        if (num3 != null) {
            bVar.m5095b("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num3.intValue());
        }
        Bundle bundle = c25746y.f89108J;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    bVar.m5098e((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    bVar.m5095b(str2, ((Number) obj).longValue());
                }
            }
        }
        return new C3233z(bVar.f10809a);
    }

    /* JADX INFO: renamed from: o */
    public static C25703D m4632o(C3204C c3204c, Context context) {
        if (c3204c == null || c3204c.f10628a != 7) {
            return null;
        }
        int i10 = c3204c.f10633f;
        CharSequence charSequenceM4641x = c3204c.f10634g;
        if (charSequenceM4641x == null) {
            charSequenceM4641x = m4641x(context, m4637t(i10));
        }
        String string = charSequenceM4641x != null ? charSequenceM4641x.toString() : null;
        int iM4637t = m4637t(i10);
        if (iM4637t == -5) {
            iM4637t = 2000;
        } else if (iM4637t == -1) {
            iM4637t = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        }
        int i11 = iM4637t;
        Bundle bundle = c3204c.f10638l;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new C25703D(string, null, i11, bundle, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: p */
    public static int m4633p(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                C0550x.m1062g("Unrecognized RepeatMode: " + i10 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC25706G m4634q(C3205D c3205d) {
        if (c3205d == null) {
            return null;
        }
        float f10 = c3205d.f10646b;
        int i10 = c3205d.f10645a;
        switch (i10) {
            case 1:
                if (c3205d.m5059c()) {
                    return new C25741t(i10 == 1 && f10 == 1.0f);
                }
                return new C25741t();
            case 2:
                if (c3205d.m5059c()) {
                    return new C25709J(i10 == 2 && f10 == 1.0f);
                }
                return new C25709J();
            case 3:
                return c3205d.m5059c() ? new C25707H(3, c3205d.m5058b()) : new C25707H(3);
            case 4:
                return c3205d.m5059c() ? new C25707H(4, c3205d.m5058b()) : new C25707H(4);
            case 5:
                return c3205d.m5059c() ? new C25707H(5, c3205d.m5058b()) : new C25707H(5);
            case 6:
                if (!c3205d.m5059c()) {
                    return new C25702C();
                }
                if (i10 != 6 || !c3205d.m5059c()) {
                    f10 = -1.0f;
                }
                return new C25702C(f10);
            default:
                return null;
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: r */
    public static C3205D m4635r(AbstractC25706G abstractC25706G) {
        if (abstractC25706G != null) {
            int iM4640w = m4640w(abstractC25706G);
            if (!abstractC25706G.mo32074b()) {
                switch (iM4640w) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new C3205D(iM4640w, -1.0f);
                    default:
                        return null;
                }
            }
            switch (iM4640w) {
                case 1:
                    return new C3205D(1, ((C25741t) abstractC25706G).f88913c ? 1.0f : 0.0f);
                case 2:
                    return new C3205D(2, ((C25709J) abstractC25706G).f88411c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return C3205D.m5057f(((C25707H) abstractC25706G).f88401c, iM4640w);
                case 6:
                    return C3205D.m5056d(((C25702C) abstractC25706G).f88359b);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static int m4636s(int i10) {
        if (i10 == -1 || i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                C0550x.m1062g("Unrecognized PlaybackStateCompat.RepeatMode: " + i10 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: t */
    public static int m4637t(int i10) {
        switch (i10) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case 5:
                return -104;
            case 6:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case 9:
                return -107;
            case 10:
                return 1;
            case 11:
                return -109;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: u */
    public static boolean m4638u(int i10) {
        if (i10 == -1 || i10 == 0) {
            return false;
        }
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        throw new IllegalArgumentException(C1357c.m2282a(i10, "Unrecognized ShuffleMode: "));
    }

    /* JADX INFO: renamed from: v */
    public static void m4639v(InterfaceFutureC8297q interfaceFutureC8297q) throws ExecutionException, TimeoutException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        long j10 = 3000;
        while (true) {
            try {
                try {
                    interfaceFutureC8297q.get(j10, TimeUnit.MILLISECONDS);
                    if (z10) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                } catch (InterruptedException unused) {
                    z10 = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j10 = 3000 - jElapsedRealtime2;
                }
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m4640w(AbstractC25706G abstractC25706G) {
        if (abstractC25706G instanceof C25741t) {
            return 1;
        }
        if (abstractC25706G instanceof C25709J) {
            return 2;
        }
        if (!(abstractC25706G instanceof C25707H)) {
            return abstractC25706G instanceof C25702C ? 6 : 0;
        }
        int i10 = ((C25707H) abstractC25706G).f88400b;
        int i11 = 3;
        if (i10 != 3) {
            i11 = 4;
            if (i10 != 4) {
                i11 = 5;
                if (i10 != 5) {
                    return 0;
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: x */
    public static String m4641x(Context context, int i10) {
        if (i10 == -100) {
            return context.getString(R.string.error_message_disconnected);
        }
        if (i10 == 1) {
            return context.getString(R.string.error_message_info_cancelled);
        }
        if (i10 == -6) {
            return context.getString(R.string.error_message_not_supported);
        }
        if (i10 == -5) {
            return context.getString(R.string.error_message_io);
        }
        if (i10 == -4) {
            return context.getString(R.string.error_message_permission_denied);
        }
        if (i10 == -3) {
            return context.getString(R.string.error_message_bad_value);
        }
        if (i10 == -2) {
            return context.getString(R.string.error_message_invalid_state);
        }
        switch (i10) {
            case -110:
                return context.getString(R.string.error_message_content_already_playing);
            case -109:
                return context.getString(R.string.error_message_end_of_playlist);
            case -108:
                return context.getString(R.string.error_message_setup_required);
            case -107:
                return context.getString(R.string.error_message_skip_limit_reached);
            case -106:
                return context.getString(R.string.error_message_not_available_in_region);
            case -105:
                return context.getString(R.string.error_message_parental_control_restricted);
            case -104:
                return context.getString(R.string.error_message_concurrent_stream_limit);
            case -103:
                return context.getString(R.string.error_message_fallback);
            case -102:
                return context.getString(R.string.error_message_authentication_expired);
            default:
                return context.getString(R.string.error_message_fallback);
        }
    }

    /* JADX INFO: renamed from: y */
    public static boolean m4642y(long j10, long j11) {
        return (j10 & j11) != 0;
    }
}
