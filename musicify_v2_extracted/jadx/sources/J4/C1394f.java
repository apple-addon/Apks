package J4;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1394f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f8534k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f8535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f8536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f8537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f8538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f8539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f8540r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f8541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f8542t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r4 f8543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f8547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f8548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f8549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Yf.a f8550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f8552j;

    /* JADX INFO: renamed from: J4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r4 f8554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f8556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Uri f8557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f8558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f8559g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f8560h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Yf.a f8561i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object f8562j;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            int i11;
            String str = C1394f.f8534k;
            switch (i10) {
                case 57369:
                    i11 = R.drawable.media3_icon_album;
                    break;
                case 57370:
                    i11 = R.drawable.media3_icon_artist;
                    break;
                case 57372:
                    i11 = R.drawable.media3_icon_closed_captions;
                    break;
                case 57375:
                    i11 = R.drawable.media3_icon_fast_forward;
                    break;
                case 57376:
                    i11 = R.drawable.media3_icon_rewind;
                    break;
                case 57396:
                    i11 = R.drawable.media3_icon_pause;
                    break;
                case 57399:
                    i11 = R.drawable.media3_icon_play;
                    break;
                case 57403:
                    i11 = R.drawable.media3_icon_playlist_add;
                    break;
                case 57408:
                    i11 = R.drawable.media3_icon_repeat_all;
                    break;
                case 57409:
                    i11 = R.drawable.media3_icon_repeat_one;
                    break;
                case 57410:
                    i11 = R.drawable.media3_icon_skip_back;
                    break;
                case 57411:
                    i11 = R.drawable.media3_icon_shuffle_on;
                    break;
                case 57412:
                    i11 = R.drawable.media3_icon_next;
                    break;
                case 57413:
                    i11 = R.drawable.media3_icon_previous;
                    break;
                case 57415:
                    i11 = R.drawable.media3_icon_stop;
                    break;
                case 57416:
                    i11 = R.drawable.media3_icon_subtitles;
                    break;
                case 57421:
                    i11 = R.drawable.media3_icon_volume_down;
                    break;
                case 57423:
                    i11 = R.drawable.media3_icon_volume_off;
                    break;
                case 57424:
                    i11 = R.drawable.media3_icon_volume_up;
                    break;
                case 57430:
                    i11 = R.drawable.media3_icon_skip_forward_10;
                    break;
                case 57431:
                    i11 = R.drawable.media3_icon_skip_forward_30;
                    break;
                case 57432:
                    i11 = R.drawable.media3_icon_skip_forward_5;
                    break;
                case 57433:
                    i11 = R.drawable.media3_icon_skip_back_10;
                    break;
                case 57434:
                    i11 = R.drawable.media3_icon_skip_back_30;
                    break;
                case 57435:
                    i11 = R.drawable.media3_icon_skip_back_5;
                    break;
                case 57436:
                    i11 = R.drawable.media3_icon_queue_add;
                    break;
                case 57446:
                    i11 = R.drawable.media3_icon_queue_next;
                    break;
                case 57447:
                    i11 = R.drawable.media3_icon_queue_remove;
                    break;
                case 57448:
                    i11 = R.drawable.media3_icon_playback_speed;
                    break;
                case 57573:
                    i11 = R.drawable.media3_icon_feed;
                    break;
                case 57669:
                    i11 = R.drawable.media3_icon_plus;
                    break;
                case 57671:
                    i11 = R.drawable.media3_icon_plus_circle_unfilled;
                    break;
                case 57675:
                    i11 = R.drawable.media3_icon_block;
                    break;
                case 57683:
                    i11 = R.drawable.media3_icon_flag_unfilled;
                    break;
                case 57691:
                    i11 = R.drawable.media3_icon_minus;
                    break;
                case 58409:
                    i11 = R.drawable.media3_icon_quality;
                    break;
                case 58654:
                    i11 = R.drawable.media3_icon_radio;
                    break;
                case 58919:
                    i11 = R.drawable.media3_icon_sync;
                    break;
                case 59405:
                    i11 = R.drawable.media3_icon_share;
                    break;
                case 59448:
                    i11 = R.drawable.media3_icon_star_unfilled;
                    break;
                case 59494:
                    i11 = R.drawable.media3_icon_bookmark_unfilled;
                    break;
                case 59500:
                    i11 = R.drawable.media3_icon_check_circle_unfilled;
                    break;
                case 59517:
                    i11 = R.drawable.media3_icon_heart_unfilled;
                    break;
                case 59576:
                    i11 = R.drawable.media3_icon_settings;
                    break;
                case 59611:
                    i11 = R.drawable.media3_icon_thumb_down_unfilled;
                    break;
                case 59612:
                    i11 = R.drawable.media3_icon_thumb_up_unfilled;
                    break;
                case 60288:
                    i11 = R.drawable.media3_icon_playlist_remove;
                    break;
                case 61298:
                    i11 = R.drawable.media3_icon_subtitles_off;
                    break;
                case 61389:
                    i11 = R.drawable.media3_icon_playback_speed_1_0;
                    break;
                case 61512:
                    i11 = R.drawable.media3_icon_signal;
                    break;
                case 61916:
                    i11 = R.drawable.media3_icon_closed_captions_off;
                    break;
                case 62688:
                    i11 = R.drawable.media3_icon_playback_speed_1_5;
                    break;
                case 62689:
                    i11 = R.drawable.media3_icon_playback_speed_1_2;
                    break;
                case 62690:
                    i11 = R.drawable.media3_icon_playback_speed_0_5;
                    break;
                case 62699:
                    i11 = R.drawable.media3_icon_playback_speed_2_0;
                    break;
                case 63220:
                    i11 = R.drawable.media3_icon_skip_forward;
                    break;
                case 1040448:
                    i11 = R.drawable.media3_icon_repeat_off;
                    break;
                case 1040451:
                    i11 = R.drawable.media3_icon_shuffle_star;
                    break;
                case 1040452:
                    i11 = R.drawable.media3_icon_shuffle_off;
                    break;
                case 1040470:
                    i11 = R.drawable.media3_icon_skip_forward_15;
                    break;
                case 1040473:
                    i11 = R.drawable.media3_icon_skip_back_15;
                    break;
                case 1040711:
                    i11 = R.drawable.media3_icon_plus_circle_filled;
                    break;
                case 1040712:
                    i11 = R.drawable.media3_icon_minus_circle_filled;
                    break;
                case 1040713:
                    i11 = R.drawable.media3_icon_minus_circle_unfilled;
                    break;
                case 1040723:
                    i11 = R.drawable.media3_icon_flag_filled;
                    break;
                case 1042488:
                    i11 = R.drawable.media3_icon_star_filled;
                    break;
                case 1042534:
                    i11 = R.drawable.media3_icon_bookmark_filled;
                    break;
                case 1042540:
                    i11 = R.drawable.media3_icon_check_circle_filled;
                    break;
                case 1042557:
                    i11 = R.drawable.media3_icon_heart_filled;
                    break;
                case 1042651:
                    i11 = R.drawable.media3_icon_thumb_down_filled;
                    break;
                case 1042652:
                    i11 = R.drawable.media3_icon_thumb_up_filled;
                    break;
                case 1045728:
                    i11 = R.drawable.media3_icon_playback_speed_1_8;
                    break;
                case 1045730:
                    i11 = R.drawable.media3_icon_playback_speed_0_8;
                    break;
                default:
                    i11 = 0;
                    break;
            }
            this(i10, i11);
        }

        /* JADX WARN: Code duplicated, block: B:63:0x008f  */
        public final C1394f a() {
            int i10;
            int i11 = 1;
            F3.m.x("Exactly one of sessionCommand and playerCommand should be set", (this.f8554b == null) != (this.f8555c == -1));
            if (this.f8561i == null) {
                int i12 = this.f8555c;
                String str = C1394f.f8534k;
                if (i12 != 1 && (i10 = this.f8553a) != 57399 && i10 != 57396) {
                    if (i12 == 11 || i12 == 7) {
                        i11 = 2;
                    } else {
                        i11 = 6;
                        if (i12 == 6 || i10 == 57413 || i10 == 57376 || i10 == 57410 || i10 == 57435 || i10 == 57433 || i10 == 1040473 || i10 == 57434) {
                            i11 = 2;
                        } else if (i12 == 12 || i12 == 9 || i12 == 8 || i10 == 57412 || i10 == 57375 || i10 == 63220 || i10 == 57432 || i10 == 57430 || i10 == 1040470 || i10 == 57431) {
                            i11 = 3;
                        }
                    }
                }
                this.f8561i = new Yf.a(new int[]{i11});
            }
            return new C1394f(this.f8554b, this.f8555c, this.f8553a, this.f8556d, this.f8557e, this.f8558f, this.f8559g, this.f8560h, this.f8561i, this.f8562j);
        }

        public final void b(Uri uri) {
            F3.m.m("Only content or resource Uris are supported for CommandButton", Objects.equals(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(uri.getScheme(), "android.resource"));
            this.f8557e = uri;
        }

        public final void c(int i10) {
            F3.m.m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", this.f8554b == null);
            this.f8555c = i10;
            this.f8562j = null;
        }

        public final void d(r4 r4Var) {
            F3.m.m("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", this.f8555c == -1);
            this.f8554b = r4Var;
            this.f8562j = null;
        }

        public final void e(r4 r4Var, Object obj) {
            F3.m.m("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", this.f8555c == -1);
            this.f8554b = r4Var;
            String str = C1394f.f8534k;
            this.f8562j = C1394f.a(r4Var.f8989a == 40010 ? 5 : 0, obj);
        }

        public a(int i10, int i11) {
            this.f8553a = i10;
            this.f8556d = i11;
            this.f8558f = "";
            this.f8559g = Bundle.EMPTY;
            this.f8555c = -1;
            this.f8560h = true;
        }
    }

    static {
        int i10 = C3.d0.f1720a;
        f8534k = Integer.toString(0, 36);
        l = Integer.toString(1, 36);
        f8535m = Integer.toString(2, 36);
        f8536n = Integer.toString(3, 36);
        f8537o = Integer.toString(4, 36);
        f8538p = Integer.toString(5, 36);
        f8539q = Integer.toString(6, 36);
        f8540r = Integer.toString(7, 36);
        f8541s = Integer.toString(8, 36);
        f8542t = Integer.toString(9, 36);
    }

    public C1394f(r4 r4Var, int i10, int i11, int i12, Uri uri, CharSequence charSequence, Bundle bundle, boolean z10, Yf.a aVar, Object obj) {
        this.f8543a = r4Var;
        this.f8544b = i10;
        this.f8545c = i11;
        this.f8546d = i12;
        this.f8547e = uri;
        this.f8548f = charSequence;
        this.f8549g = new Bundle(bundle);
        this.f8551i = z10;
        this.f8550h = aVar;
        this.f8552j = obj;
    }

    public static Object a(int i10, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i10) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                F3.m.m("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case 2:
                F3.m.m("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case 3:
                F3.m.m("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                F3.m.m("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case 5:
                F3.m.m("Parameter has incorrect type.", obj instanceof p509z3.G);
                return obj;
            case 6:
                F3.m.m("Parameter has incorrect type.", obj instanceof C7059w);
                return obj;
            case 7:
                F3.m.m("Parameter has incorrect type.", obj instanceof p509z3.y);
                return obj;
            case 8:
                F3.m.m("Parameter has incorrect type.", obj instanceof p509z3.P);
                return obj;
            default:
                return null;
        }
    }

    public static boolean c(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (((C1394f) list.get(i11)).f8550h.a(0) == i10) {
                return true;
            }
        }
        return false;
    }

    public static C1394f d(r4 r4Var) {
        String str = r4Var.f8990b;
        boolean zStartsWith = str.startsWith("androidx.media3.session.PLAYER_COMMAND_");
        Bundle bundle = r4Var.f8991c;
        if (!zStartsWith) {
            int i10 = Integer.parseInt(str.substring(40));
            Object objL = l(i10 == 40010 ? 5 : 0, 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
            a aVar = new a(0);
            aVar.e(new r4(i10), objL);
            return aVar.a();
        }
        int i11 = Integer.parseInt(str.substring(39));
        Object objL2 = l(m(i11), 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
        a aVar2 = new a(0);
        F3.m.m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", aVar2.f8554b == null);
        aVar2.f8555c = i11;
        aVar2.f8562j = a(m(i11), objL2);
        return aVar2.a();
    }

    public static Uf.l0 g(List list, s4 s4Var, z3.F.a aVar) {
        Uf.E.a aVar2 = new Uf.E.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1394f c1394f = (C1394f) list.get(i10);
            r4 r4Var = c1394f.f8543a;
            if (r4Var != null) {
                s4Var.getClass();
                if (!s4Var.f9002a.contains(r4Var)) {
                }
                aVar2.c(c1394f);
            }
            int i11 = c1394f.f8544b;
            if (i11 == -1 || !aVar.a(i11)) {
                if (c1394f.f8551i) {
                    c1394f = new C1394f(c1394f.f8543a, c1394f.f8544b, c1394f.f8545c, c1394f.f8546d, c1394f.f8547e, c1394f.f8548f, new Bundle(c1394f.f8549g), false, c1394f.f8550h, c1394f.f8552j);
                }
                aVar2.c(c1394f);
            } else {
                aVar2.c(c1394f);
            }
        }
        return aVar2.g();
    }

    public static C1394f i(int i10, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f8534k);
        r4 r4VarA = bundle2 == null ? null : r4.a(bundle2);
        int i11 = bundle.getInt(l, -1);
        int i12 = bundle.getInt(f8535m, 0);
        CharSequence charSequence = bundle.getCharSequence(f8536n, "");
        Bundle bundleN = C3.d0.n(bundle.getBundle(f8537o));
        boolean z10 = i10 < 3 || bundle.getBoolean(f8538p, true);
        Uri uri = (Uri) bundle.getParcelable(f8539q);
        int i13 = bundle.getInt(f8540r, 0);
        int[] intArray = bundle.getIntArray(f8541s);
        a aVar = new a(i13, i12);
        String str = f8542t;
        if (r4VarA != null) {
            aVar.e(r4VarA, l(r4VarA.f8989a == 40010 ? 5 : 0, i10, bundle, str));
        }
        if (i11 != -1) {
            Object objL = l(m(i11), i10, bundle, str);
            F3.m.m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", aVar.f8554b == null);
            aVar.f8555c = i11;
            aVar.f8562j = a(m(i11), objL);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(uri.getScheme(), "android.resource"))) {
            aVar.b(uri);
        }
        aVar.f8558f = charSequence;
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        aVar.f8559g = new Bundle(bundleN);
        aVar.f8560h = z10;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        F3.m.n(intArray.length != 0);
        Yf.a aVar2 = Yf.a.f26975c;
        aVar.f8561i = intArray.length == 0 ? Yf.a.f26975c : new Yf.a(Arrays.copyOf(intArray, intArray.length));
        return aVar.a();
    }

    public static Uf.l0 j(List list, boolean z10, boolean z11, int i10) {
        int iA;
        if (list.isEmpty()) {
            Uf.E.b bVar = Uf.E.f22670b;
            return Uf.l0.f22820e;
        }
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < list.size(); i13++) {
            C1394f c1394f = (C1394f) list.get(i13);
            if (c1394f.f8551i && c1394f.b()) {
                int i14 = 0;
                while (true) {
                    Yf.a aVar = c1394f.f8550h;
                    if (i14 >= aVar.f26977b || (iA = aVar.a(i14)) == 6) {
                        break;
                    }
                    if (z10 && i11 == -1 && iA == 2) {
                        i11 = i13;
                        break;
                    }
                    if (z11 && i12 == -1 && iA == 3) {
                        i12 = i13;
                        break;
                    }
                    i14++;
                }
            }
        }
        Uf.E.b bVar2 = Uf.E.f22670b;
        Uf.E.a aVar2 = new Uf.E.a();
        if (i11 != -1) {
            aVar2.c(((C1394f) list.get(i11)).e(2, i10));
        }
        if (i12 != -1) {
            aVar2.c(((C1394f) list.get(i12)).e(3, i10));
        }
        for (int i15 = 0; i15 < list.size(); i15++) {
            C1394f c1394f2 = (C1394f) list.get(i15);
            if (c1394f2.f8551i && c1394f2.b() && i15 != i11 && i15 != i12) {
                int i16 = 0;
                while (true) {
                    Yf.a aVar3 = c1394f2.f8550h;
                    if (i16 >= aVar3.f26977b) {
                        i16 = -1;
                        break;
                    }
                    if (aVar3.f26976a[i16] == 6) {
                        break;
                    }
                    i16++;
                }
                if (i16 >= 0) {
                    aVar2.c(c1394f2.e(6, i10));
                }
            }
        }
        return aVar2.g();
    }

    public static Uf.l0 k(List list, z3.F.a aVar, Bundle bundle) {
        if (list.isEmpty()) {
            Uf.E.b bVar = Uf.E.f22670b;
            return Uf.l0.f22820e;
        }
        boolean zA = aVar.f86459a.a(7, 6);
        boolean zA2 = aVar.f86459a.a(9, 8);
        boolean z10 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i10 = (zA || z10) ? -1 : 0;
        int i11 = (zA2 || z11) ? -1 : i10 == 0 ? 1 : 0;
        Uf.E.b bVar2 = Uf.E.f22670b;
        Uf.E.a aVar2 = new Uf.E.a();
        for (int i12 = 0; i12 < list.size(); i12++) {
            C1394f c1394f = (C1394f) list.get(i12);
            if (i12 == i10) {
                if (i11 == -1) {
                    aVar2.c(c1394f.f(new Yf.a(new int[]{2, 6})));
                } else {
                    aVar2.c(c1394f.f(new Yf.a(new int[]{2, 3, 6})));
                }
            } else if (i12 == i11) {
                aVar2.c(c1394f.f(new Yf.a(new int[]{3, 6})));
            } else {
                aVar2.c(c1394f.f(new Yf.a(new int[]{6})));
            }
        }
        return aVar2.g();
    }

    public static Object l(int i10, int i11, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return null;
        }
        switch (i10) {
            case 1:
                return Long.valueOf(bundle.getLong(str));
            case 2:
                return Integer.valueOf(bundle.getInt(str));
            case 3:
                return Boolean.valueOf(bundle.getBoolean(str));
            case 4:
                return Float.valueOf(bundle.getFloat(str));
            case 5:
                Bundle bundle2 = bundle.getBundle(str);
                bundle2.getClass();
                return p509z3.G.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle(str);
                bundle3.getClass();
                return C7059w.b(i11, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle(str);
                bundle4.getClass();
                return p509z3.y.b(i11, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle(str);
                bundle5.getClass();
                return p509z3.P.b(bundle5);
            default:
                return null;
        }
    }

    public static int m(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 5) {
            return 1;
        }
        if (i10 == 10) {
            return 2;
        }
        if (i10 == 19) {
            return 7;
        }
        if (i10 == 24) {
            return 4;
        }
        if (i10 == 29) {
            return 8;
        }
        if (i10 == 31) {
            return 6;
        }
        switch (i10) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean n(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public final boolean b() {
        Object obj = this.f8552j;
        r4 r4Var = this.f8543a;
        if (r4Var != null) {
            int i10 = r4Var.f8989a;
            if (i10 != 0) {
                return i10 == 40010 && obj != null;
            }
            return true;
        }
        int i11 = this.f8544b;
        if (i11 != 19) {
            if (i11 != 24) {
                if (i11 != 29 && i11 != 31) {
                    switch (i11) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case 5:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final C1394f e(int i10, int i11) {
        String str;
        r4 r4Var = this.f8543a;
        if (r4Var != null && r4Var.f8989a == 0) {
            return f(new Yf.a(new int[]{i10}));
        }
        Bundle bundle = Bundle.EMPTY;
        if (this.f8552j != null) {
            bundle = new Bundle();
            p("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i11, bundle);
        }
        if (r4Var != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + r4Var.f8989a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.f8544b;
        }
        return new C1394f(new r4(str, bundle), -1, this.f8545c, this.f8546d, this.f8547e, this.f8548f, this.f8549g, this.f8551i, new Yf.a(new int[]{i10}), null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1394f)) {
            return false;
        }
        C1394f c1394f = (C1394f) obj;
        return Objects.equals(this.f8543a, c1394f.f8543a) && this.f8544b == c1394f.f8544b && this.f8545c == c1394f.f8545c && this.f8546d == c1394f.f8546d && Objects.equals(this.f8547e, c1394f.f8547e) && TextUtils.equals(this.f8548f, c1394f.f8548f) && this.f8551i == c1394f.f8551i && this.f8550h.equals(c1394f.f8550h) && Objects.equals(this.f8552j, c1394f.f8552j);
    }

    public final C1394f f(Yf.a aVar) {
        if (this.f8550h.equals(aVar)) {
            return this;
        }
        Bundle bundle = new Bundle(this.f8549g);
        return new C1394f(this.f8543a, this.f8544b, this.f8545c, this.f8546d, this.f8547e, this.f8548f, bundle, this.f8551i, aVar, this.f8552j);
    }

    public final void h(p509z3.F f10) {
        if (this.f8551i) {
            Object obj = this.f8552j;
            int i10 = this.f8544b;
            if (i10 == 19) {
                if (obj != null) {
                    f10.E((p509z3.y) obj);
                    return;
                }
                return;
            }
            if (i10 == 24) {
                if (obj != null) {
                    f10.setVolume(((Float) obj).floatValue());
                    return;
                } else if (f10.getVolume() == 0.0f) {
                    f10.x();
                    return;
                } else {
                    f10.F();
                    return;
                }
            }
            if (i10 == 29) {
                if (obj != null) {
                    f10.M((p509z3.P) obj);
                    return;
                }
                return;
            }
            if (i10 == 31) {
                if (obj != null) {
                    f10.r((C7059w) obj);
                    return;
                }
                return;
            }
            switch (i10) {
                case 1:
                    if (obj == null) {
                        f10.setPlayWhenReady(!f10.getPlayWhenReady());
                    } else {
                        f10.setPlayWhenReady(((Boolean) obj).booleanValue());
                    }
                    break;
                case 2:
                    f10.prepare();
                    break;
                case 3:
                    f10.stop();
                    break;
                case 4:
                    f10.seekToDefaultPosition();
                    break;
                case 5:
                    if (obj != null) {
                        f10.seekTo(((Long) obj).longValue());
                    }
                    break;
                case 6:
                    f10.n();
                    break;
                case 7:
                    f10.w();
                    break;
                case 8:
                    f10.y();
                    break;
                case 9:
                    f10.I();
                    break;
                case 10:
                    if (obj != null) {
                        f10.seekToDefaultPosition(((Integer) obj).intValue());
                    }
                    break;
                case 11:
                    f10.h0();
                    break;
                case 12:
                    f10.g0();
                    break;
                case 13:
                    if (obj != null) {
                        f10.j(((Float) obj).floatValue());
                    }
                    break;
                case 14:
                    if (obj == null) {
                        f10.setShuffleModeEnabled(!f10.getShuffleModeEnabled());
                    } else {
                        f10.setShuffleModeEnabled(((Boolean) obj).booleanValue());
                    }
                    break;
                case 15:
                    if (obj != null) {
                        f10.setRepeatMode(((Integer) obj).intValue());
                    }
                    break;
            }
        }
    }

    public final int hashCode() {
        return Objects.hash(this.f8543a, Integer.valueOf(this.f8544b), Integer.valueOf(this.f8545c), Integer.valueOf(this.f8546d), this.f8548f, Boolean.valueOf(this.f8551i), this.f8547e, this.f8550h, this.f8552j);
    }

    public final Bundle o(int i10) {
        Bundle bundle = new Bundle();
        r4 r4Var = this.f8543a;
        if (r4Var != null) {
            bundle.putBundle(f8534k, r4Var.b());
        }
        int i11 = this.f8544b;
        if (i11 != -1) {
            bundle.putInt(l, i11);
        }
        int i12 = this.f8545c;
        if (i12 != 0) {
            bundle.putInt(f8540r, i12);
        }
        int i13 = this.f8546d;
        if (i13 != 0) {
            bundle.putInt(f8535m, i13);
        }
        CharSequence charSequence = this.f8548f;
        if (charSequence != "") {
            bundle.putCharSequence(f8536n, charSequence);
        }
        Bundle bundle2 = this.f8549g;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f8537o, bundle2);
        }
        Uri uri = this.f8547e;
        if (uri != null) {
            bundle.putParcelable(f8539q, uri);
        }
        boolean z10 = this.f8551i;
        if (!z10) {
            bundle.putBoolean(f8538p, z10);
        }
        Yf.a aVar = this.f8550h;
        if (aVar.f26977b != 1 || aVar.a(0) != 6) {
            bundle.putIntArray(f8541s, Arrays.copyOfRange(aVar.f26976a, 0, aVar.f26977b));
        }
        if (this.f8552j != null) {
            p(f8542t, i10, bundle);
        }
        return bundle;
    }

    public final void p(String str, int i10, Bundle bundle) {
        int iM;
        r4 r4Var = this.f8543a;
        if (r4Var != null) {
            iM = r4Var.f8989a == 40010 ? 5 : 0;
        } else {
            iM = m(this.f8544b);
        }
        Object obj = this.f8552j;
        switch (iM) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case 5:
                bundle.putBundle(str, ((p509z3.G) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((C7059w) obj).d(i10, false));
                break;
            case 7:
                bundle.putBundle(str, ((p509z3.y) obj).c(i10));
                break;
            case 8:
                bundle.putBundle(str, ((p509z3.P) obj).c());
                break;
        }
    }
}
