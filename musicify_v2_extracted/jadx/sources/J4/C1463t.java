package J4;

import C3.C1005x;
import K4.C1624d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p509z3.C7056t;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1463t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uf.L<String> f9003a = Uf.L.B("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");

    /* JADX INFO: renamed from: J4.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    public static C1624d.h a(C7059w c7059w, Bitmap bitmap) {
        K4.y yVarI = i(c7059w, bitmap);
        p509z3.y yVar = c7059w.f86992d;
        Boolean bool = yVar.f87185r;
        int i10 = (bool == null || !bool.booleanValue()) ? 0 : 1;
        Boolean bool2 = yVar.f87186s;
        if (bool2 != null && bool2.booleanValue()) {
            i10 |= 2;
        }
        return new C1624d.h(yVarI, i10);
    }

    public static long b(K4.C c10, K4.z zVar, long j10) {
        long j11 = c10 == null ? 0L : c10.f10509c;
        long jC = c(c10, zVar, j10);
        long jD = d(zVar);
        return jD == com.google.android.exoplayer2.C.TIME_UNSET ? Math.max(jC, j11) : C3.d0.k(j11, jC, jD);
    }

    public static long c(K4.C c10, K4.z zVar, long j10) {
        if (c10 == null) {
            return 0L;
        }
        long jMax = c10.f10508b;
        if (c10.f10507a == 3) {
            Long lValueOf = j10 == com.google.android.exoplayer2.C.TIME_UNSET ? null : Long.valueOf(j10);
            jMax = Math.max(0L, jMax + ((long) (c10.f10510d * (lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime() - c10.f10514h))));
        }
        long j11 = jMax;
        long jD = d(zVar);
        return jD == com.google.android.exoplayer2.C.TIME_UNSET ? Math.max(0L, j11) : C3.d0.k(j11, 0L, jD);
    }

    public static long d(K4.z zVar) {
        if (zVar == null || !zVar.f10684a.containsKey("android.media.metadata.DURATION")) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        long jA = zVar.a("android.media.metadata.DURATION");
        return jA <= 0 ? com.google.android.exoplayer2.C.TIME_UNSET : jA;
    }

    public static long e(int i10) {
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
                throw new IllegalArgumentException(F9.c.a(i10, "Unrecognized FolderType: "));
        }
    }

    public static int f(long j10) {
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

    public static int g(int i10) {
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

    public static A1.a h(Context context, Bundle bundle) {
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
            return new A1.a(bundle, bundle.getBoolean("android.service.media.extra.RECENT"), bundle.getBoolean("android.service.media.extra.OFFLINE"), bundle.getBoolean("android.service.media.extra.SUGGESTED"));
        } catch (Exception unused) {
            Bundle bundle3 = Bundle.EMPTY;
            return new A1.a(bundle, false, false, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static K4.y i(C7059w c7059w, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        byte b10;
        CharSequence charSequence4;
        String str = c7059w.f86989a.equals("") ? null : c7059w.f86989a;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        p509z3.y yVar = c7059w.f86992d;
        Bundle bundle = yVar.f87167J;
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        Integer num = yVar.f87184q;
        boolean z10 = (num == null || num.intValue() == -1) ? false : true;
        Integer num2 = yVar.f87166I;
        boolean z11 = num2 != null;
        if (z10 || z11) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (z10) {
                num.getClass();
                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", e(num.intValue()));
            }
            if (z11) {
                num2.getClass();
                bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num2.intValue());
            }
        }
        Uf.E<String> e10 = yVar.f87168K;
        if (!e10.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(e10));
        }
        CharSequence charSequence5 = yVar.f87169a;
        CharSequence charSequence6 = yVar.f87175g;
        CharSequence charSequence7 = yVar.f87174f;
        CharSequence charSequence8 = yVar.f87173e;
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
                String[] strArr = K4.z.f10683e;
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
                            charSequence4 = yVar.f87170b;
                            break;
                        case 1:
                        default:
                            charSequence4 = null;
                            break;
                        case 2:
                            charSequence4 = yVar.f87158A;
                            break;
                        case 3:
                            charSequence4 = charSequence7;
                            break;
                        case 4:
                            charSequence4 = charSequence6;
                            break;
                        case 5:
                            charSequence4 = yVar.f87159B;
                            break;
                        case 6:
                            charSequence4 = yVar.f87171c;
                            break;
                        case 7:
                            charSequence4 = charSequence5;
                            break;
                        case 8:
                            charSequence4 = yVar.f87172d;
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
        return new K4.y(str, charSequence3, charSequence2, charSequence, bitmap2, yVar.f87181n, bundle, c7059w.f86994f.f87094a);
    }

    public static C7059w j(K4.y yVar) {
        yVar.getClass();
        C7059w.c.a aVar = new C7059w.c.a();
        Uf.m0 m0Var = Uf.m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.l0 l0Var = Uf.l0.f22820e;
        List list = Collections.EMPTY_LIST;
        C7059w.f.a aVar2 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        String str = yVar.f10672a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C7059w.h.a aVar3 = new C7059w.h.a();
        aVar3.f87097a = yVar.f10680j;
        C7059w.h hVar2 = new C7059w.h(aVar3);
        p509z3.y yVarL = l(yVar, 0);
        C7059w.d dVar = new C7059w.d(aVar);
        C7059w.f fVar = new C7059w.f(aVar2);
        if (yVarL == null) {
            yVarL = p509z3.y.f87122L;
        }
        return new C7059w(str2, dVar, null, fVar, yVarL, hVar2);
    }

    public static C7059w k(String str, K4.z zVar, int i10) {
        C7059w.h hVar;
        C7059w.c.a aVar = new C7059w.c.a();
        Uf.m0 m0Var = Uf.m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.l0 l0Var = Uf.l0.f22820e;
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var2 = Uf.l0.f22820e;
        C7059w.f.a aVar2 = new C7059w.f.a();
        C7059w.h hVar2 = C7059w.h.f87090d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = zVar.f10684a.getCharSequence("android.media.metadata.MEDIA_URI");
        String string = charSequence != null ? charSequence.toString() : null;
        if (string != null) {
            C7059w.h.a aVar3 = new C7059w.h.a();
            aVar3.f87097a = Uri.parse(string);
            hVar = new C7059w.h(aVar3);
        } else {
            hVar = hVar2;
        }
        p509z3.y yVarM = m(zVar, i10);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C7059w.d dVar = new C7059w.d(aVar);
        C7059w.f fVar = new C7059w.f(aVar2);
        if (yVarM == null) {
            yVarM = p509z3.y.f87122L;
        }
        return new C7059w(str2, dVar, null, fVar, yVarM, hVar);
    }

    public static p509z3.y l(K4.y yVar, int i10) {
        K4.D d10;
        byte[] bArr;
        if (yVar == null) {
            return p509z3.y.f87122L;
        }
        z3.y.a aVar = new z3.y.a();
        aVar.f87208f = yVar.f10674c;
        aVar.f87209g = yVar.f10675d;
        aVar.f87215n = yVar.f10678g;
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                d10 = new K4.D(i10, -1.0f);
                break;
            default:
                d10 = null;
                break;
        }
        aVar.f87211i = q(d10);
        Bitmap bitmap = yVar.f10676e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (yVar.f10677f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        yVar.f10677f = byteArrayOutputStream.toByteArray();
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
                    C1005x.h("Failed to compress MediaDescriptionCompat artwork", e10);
                }
            }
            bArr = yVar.f10677f;
        }
        if (bArr != null) {
            aVar.b(bArr, 3);
        }
        Bundle bundle = yVar.f10679h;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            aVar.f87218q = Integer.valueOf(f(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        aVar.f87219r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            aVar.f87200H = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            aVar.f87202J = Uf.E.y(Uf.E.y(stringArrayList));
        }
        CharSequence charSequence = yVar.f10673b;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            aVar.f87203a = charSequence;
        } else {
            aVar.f87203a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            aVar.f87207e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            aVar.f87201I = bundle2;
        }
        aVar.f87220s = Boolean.TRUE;
        return new p509z3.y(aVar);
    }

    public static p509z3.y m(K4.z zVar, int i10) {
        CharSequence charSequence;
        CharSequence charSequence2;
        K4.D dA;
        K4.D dA2;
        K4.D d10;
        String[] strArr;
        int i11;
        String string;
        if (zVar == null) {
            return p509z3.y.f87122L;
        }
        z3.y.a aVar = new z3.y.a();
        Bundle bundle = zVar.f10684a;
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (charSequence3 != null) {
            charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequence = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i12 = 0;
            int i13 = 0;
            while (i12 < 3) {
                String[] strArr2 = K4.z.f10683e;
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
        aVar.f87203a = charSequence7;
        aVar.f87207e = charSequence3;
        aVar.f87208f = charSequence2;
        aVar.f87209g = charSequence;
        aVar.f87204b = bundle.getCharSequence("android.media.metadata.ARTIST");
        aVar.f87205c = bundle.getCharSequence("android.media.metadata.ALBUM");
        aVar.f87206d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        byte[] bArr = null;
        try {
            dA = K4.D.a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e10) {
            C1005x.h("Failed to retrieve a key as Rating.", e10);
            dA = null;
        }
        aVar.f87212j = q(dA);
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long jA = zVar.a("android.media.metadata.DURATION");
            if (jA >= 0) {
                aVar.c(Long.valueOf(jA));
            }
        }
        try {
            dA2 = K4.D.a(bundle.getParcelable("android.media.metadata.USER_RATING"));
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
            C1005x.h("Failed to retrieve a key as Rating.", e11);
            dA2 = null;
        }
        p509z3.G gQ = q(dA2);
        if (gQ != null) {
            aVar.f87211i = gQ;
        } else {
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    d10 = new K4.D(i10, -1.0f);
                    break;
                default:
                    d10 = null;
                    break;
            }
            aVar.f87211i = q(d10);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            aVar.f87221t = Integer.valueOf((int) zVar.a("android.media.metadata.YEAR"));
        }
        strArr = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI"};
        i11 = 0;
        Uri uri = string != null ? Uri.parse(string) : null;
        if (uri != null) {
            aVar.f87215n = uri;
        }
        Bitmap bitmapB = zVar.b();
        if (bitmapB != null) {
            if (zVar.f10686c == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapB.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        zVar.f10686c = byteArrayOutputStream.toByteArray();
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
                    C1005x.h("Failed to compress MediaMetadataCompat artwork", e12);
                }
            }
            bArr = zVar.f10686c;
        }
        if (bArr != null) {
            aVar.b(bArr, 3);
        }
        boolean zContainsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        aVar.f87219r = Boolean.valueOf(zContainsKey);
        if (zContainsKey) {
            aVar.f87218q = Integer.valueOf(f(zVar.a("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            aVar.f87200H = Integer.valueOf((int) zVar.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        aVar.f87220s = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        Uf.z0<String> it = f9003a.iterator();
        while (it.hasNext()) {
            bundle2.remove(it.next());
        }
        if (!bundle2.isEmpty()) {
            aVar.f87201I = bundle2;
        }
        return new p509z3.y(aVar);
    }

    public static K4.z n(p509z3.y yVar, String str, Uri uri, long j10, Bitmap bitmap) {
        Long l;
        K4.z.b bVar = new K4.z.b();
        bVar.d("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = yVar.f87169a;
        if (charSequence != null) {
            bVar.e(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = yVar.f87173e;
        if (charSequence2 != null) {
            bVar.e(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = yVar.f87174f;
        if (charSequence3 != null) {
            bVar.e(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = yVar.f87175g;
        if (charSequence4 != null) {
            bVar.e(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = yVar.f87170b;
        if (charSequence5 != null) {
            bVar.e(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = yVar.f87171c;
        if (charSequence6 != null) {
            bVar.e(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = yVar.f87172d;
        if (charSequence7 != null) {
            bVar.e(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num = yVar.f87188u;
        if (num != null) {
            bVar.b("android.media.metadata.YEAR", num.intValue());
        }
        CharSequence charSequence8 = yVar.f87158A;
        if (charSequence8 != null) {
            bVar.e(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = yVar.f87159B;
        if (charSequence9 != null) {
            bVar.e(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            bVar.d("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = yVar.f87181n;
        if (uri2 != null) {
            bVar.d("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            bVar.d("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            bVar.d("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            bVar.a("android.media.metadata.DISPLAY_ICON", bitmap);
            bVar.a("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num2 = yVar.f87184q;
        if (num2 != null && num2.intValue() != -1) {
            bVar.b("android.media.metadata.BT_FOLDER_TYPE", e(num2.intValue()));
        }
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET && (l = yVar.f87176h) != null) {
            j10 = l.longValue();
        }
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            j10 = -1;
        }
        bVar.b("android.media.metadata.DURATION", j10);
        K4.D dR = r(yVar.f87177i);
        if (dR != null) {
            bVar.c("android.media.metadata.USER_RATING", dR);
        }
        K4.D dR2 = r(yVar.f87178j);
        if (dR2 != null) {
            bVar.c("android.media.metadata.RATING", dR2);
        }
        Integer num3 = yVar.f87166I;
        if (num3 != null) {
            bVar.b("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num3.intValue());
        }
        Bundle bundle = yVar.f87167J;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    bVar.e((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    bVar.b(str2, ((Number) obj).longValue());
                }
            }
        }
        return new K4.z(bVar.f10687a);
    }

    public static p509z3.D o(K4.C c10, Context context) {
        if (c10 == null || c10.f10507a != 7) {
            return null;
        }
        int i10 = c10.f10512f;
        CharSequence charSequenceX = c10.f10513g;
        if (charSequenceX == null) {
            charSequenceX = x(context, t(i10));
        }
        String string = charSequenceX != null ? charSequenceX.toString() : null;
        int iT = t(i10);
        if (iT == -5) {
            iT = 2000;
        } else if (iT == -1) {
            iT = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        }
        int i11 = iT;
        Bundle bundle = c10.l;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new p509z3.D(string, null, i11, bundle, SystemClock.elapsedRealtime());
    }

    public static int p(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                C1005x.g("Unrecognized RepeatMode: " + i10 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i11;
    }

    public static p509z3.G q(K4.D d10) {
        if (d10 == null) {
            return null;
        }
        float f10 = d10.f10524b;
        int i10 = d10.f10523a;
        switch (i10) {
            case 1:
                if (d10.c()) {
                    return new C7056t(i10 == 1 && f10 == 1.0f);
                }
                return new C7056t();
            case 2:
                if (d10.c()) {
                    return new p509z3.J(i10 == 2 && f10 == 1.0f);
                }
                return new p509z3.J();
            case 3:
                return d10.c() ? new p509z3.H(3, d10.b()) : new p509z3.H(3);
            case 4:
                return d10.c() ? new p509z3.H(4, d10.b()) : new p509z3.H(4);
            case 5:
                return d10.c() ? new p509z3.H(5, d10.b()) : new p509z3.H(5);
            case 6:
                if (!d10.c()) {
                    return new p509z3.C();
                }
                if (i10 != 6 || !d10.c()) {
                    f10 = -1.0f;
                }
                return new p509z3.C(f10);
            default:
                return null;
        }
    }

    @SuppressLint({"WrongConstant"})
    public static K4.D r(p509z3.G g10) {
        if (g10 != null) {
            int iW = w(g10);
            if (!g10.b()) {
                switch (iW) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new K4.D(iW, -1.0f);
                    default:
                        return null;
                }
            }
            switch (iW) {
                case 1:
                    return new K4.D(1, ((C7056t) g10).f86978c ? 1.0f : 0.0f);
                case 2:
                    return new K4.D(2, ((p509z3.J) g10).f86492c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return K4.D.f(((p509z3.H) g10).f86482c, iW);
                case 6:
                    return K4.D.d(((p509z3.C) g10).f86441b);
            }
        }
        return null;
    }

    public static int s(int i10) {
        if (i10 == -1 || i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 3) {
                C1005x.g("Unrecognized PlaybackStateCompat.RepeatMode: " + i10 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i11;
    }

    public static int t(int i10) {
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

    public static boolean u(int i10) {
        if (i10 == -1 || i10 == 0) {
            return false;
        }
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        throw new IllegalArgumentException(F9.c.a(i10, "Unrecognized ShuffleMode: "));
    }

    public static void v(Zf.q qVar) throws ExecutionException, TimeoutException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        long j10 = 3000;
        while (true) {
            try {
                try {
                    qVar.get(j10, TimeUnit.MILLISECONDS);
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

    public static int w(p509z3.G g10) {
        if (g10 instanceof C7056t) {
            return 1;
        }
        if (g10 instanceof p509z3.J) {
            return 2;
        }
        if (!(g10 instanceof p509z3.H)) {
            return g10 instanceof p509z3.C ? 6 : 0;
        }
        int i10 = ((p509z3.H) g10).f86481b;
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

    public static String x(Context context, int i10) {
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

    public static boolean y(long j10, long j11) {
        return (j10 & j11) != 0;
    }
}
