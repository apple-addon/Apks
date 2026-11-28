package p196J4;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p512Yf.C7991a;
import p987z3.AbstractC25706G;
import p987z3.C25715P;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2698f {

    /* JADX INFO: renamed from: k */
    public static final String f8631k;

    /* JADX INFO: renamed from: l */
    public static final String f8632l;

    /* JADX INFO: renamed from: m */
    public static final String f8633m;

    /* JADX INFO: renamed from: n */
    public static final String f8634n;

    /* JADX INFO: renamed from: o */
    public static final String f8635o;

    /* JADX INFO: renamed from: p */
    public static final String f8636p;

    /* JADX INFO: renamed from: q */
    public static final String f8637q;

    /* JADX INFO: renamed from: r */
    public static final String f8638r;

    /* JADX INFO: renamed from: s */
    public static final String f8639s;

    /* JADX INFO: renamed from: t */
    public static final String f8640t;

    /* JADX INFO: renamed from: a */
    public final C2775r4 f8641a;

    /* JADX INFO: renamed from: b */
    public final int f8642b;

    /* JADX INFO: renamed from: c */
    public final int f8643c;

    /* JADX INFO: renamed from: d */
    public final int f8644d;

    /* JADX INFO: renamed from: e */
    public final Uri f8645e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f8646f;

    /* JADX INFO: renamed from: g */
    public final Bundle f8647g;

    /* JADX INFO: renamed from: h */
    public final C7991a f8648h;

    /* JADX INFO: renamed from: i */
    public final boolean f8649i;

    /* JADX INFO: renamed from: j */
    public final Object f8650j;

    /* JADX INFO: renamed from: J4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f8651a;

        /* JADX INFO: renamed from: b */
        public C2775r4 f8652b;

        /* JADX INFO: renamed from: c */
        public int f8653c;

        /* JADX INFO: renamed from: d */
        public int f8654d;

        /* JADX INFO: renamed from: e */
        public Uri f8655e;

        /* JADX INFO: renamed from: f */
        public CharSequence f8656f;

        /* JADX INFO: renamed from: g */
        public Bundle f8657g;

        /* JADX INFO: renamed from: h */
        public boolean f8658h;

        /* JADX INFO: renamed from: i */
        public C7991a f8659i;

        /* JADX INFO: renamed from: j */
        public Object f8660j;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            int i11;
            String str = C2698f.f8631k;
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
        /* JADX INFO: renamed from: a */
        public final C2698f m4373a() {
            int i10;
            int i11 = 1;
            C1255m.m2210x("Exactly one of sessionCommand and playerCommand should be set", (this.f8652b == null) != (this.f8653c == -1));
            if (this.f8659i == null) {
                int i12 = this.f8653c;
                String str = C2698f.f8631k;
                if (i12 != 1 && (i10 = this.f8651a) != 57399 && i10 != 57396) {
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
                this.f8659i = new C7991a(new int[]{i11});
            }
            return new C2698f(this.f8652b, this.f8653c, this.f8651a, this.f8654d, this.f8655e, this.f8656f, this.f8657g, this.f8658h, this.f8659i, this.f8660j);
        }

        /* JADX INFO: renamed from: b */
        public final void m4374b(Uri uri) {
            C1255m.m2199m("Only content or resource Uris are supported for CommandButton", Objects.equals(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(uri.getScheme(), "android.resource"));
            this.f8655e = uri;
        }

        /* JADX INFO: renamed from: c */
        public final void m4375c(int i10) {
            C1255m.m2199m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", this.f8652b == null);
            this.f8653c = i10;
            this.f8660j = null;
        }

        /* JADX INFO: renamed from: d */
        public final void m4376d(C2775r4 c2775r4) {
            C1255m.m2199m("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", this.f8653c == -1);
            this.f8652b = c2775r4;
            this.f8660j = null;
        }

        /* JADX INFO: renamed from: e */
        public final void m4377e(C2775r4 c2775r4, Object obj) {
            C1255m.m2199m("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", this.f8653c == -1);
            this.f8652b = c2775r4;
            String str = C2698f.f8631k;
            this.f8660j = C2698f.m4357a(c2775r4.f9097a == 40010 ? 5 : 0, obj);
        }

        public a(int i10, int i11) {
            this.f8651a = i10;
            this.f8654d = i11;
            this.f8656f = "";
            this.f8657g = Bundle.EMPTY;
            this.f8653c = -1;
            this.f8658h = true;
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f8631k = Integer.toString(0, 36);
        f8632l = Integer.toString(1, 36);
        f8633m = Integer.toString(2, 36);
        f8634n = Integer.toString(3, 36);
        f8635o = Integer.toString(4, 36);
        f8636p = Integer.toString(5, 36);
        f8637q = Integer.toString(6, 36);
        f8638r = Integer.toString(7, 36);
        f8639s = Integer.toString(8, 36);
        f8640t = Integer.toString(9, 36);
    }

    public C2698f(C2775r4 c2775r4, int i10, int i11, int i12, Uri uri, CharSequence charSequence, Bundle bundle, boolean z10, C7991a c7991a, Object obj) {
        this.f8641a = c2775r4;
        this.f8642b = i10;
        this.f8643c = i11;
        this.f8644d = i12;
        this.f8645e = uri;
        this.f8646f = charSequence;
        this.f8647g = new Bundle(bundle);
        this.f8649i = z10;
        this.f8648h = c7991a;
        this.f8650j = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Object m4357a(int i10, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i10) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case 2:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case 3:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case 5:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof AbstractC25706G);
                return obj;
            case 6:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof C25744w);
                return obj;
            case 7:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof C25746y);
                return obj;
            case 8:
                C1255m.m2199m("Parameter has incorrect type.", obj instanceof C25715P);
                return obj;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4358c(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (((C2698f) list.get(i11)).f8648h.m10447a(0) == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static C2698f m4359d(C2775r4 c2775r4) {
        String str = c2775r4.f9098b;
        boolean zStartsWith = str.startsWith("androidx.media3.session.PLAYER_COMMAND_");
        Bundle bundle = c2775r4.f9099c;
        if (!zStartsWith) {
            int i10 = Integer.parseInt(str.substring(40));
            Object objM4364l = m4364l(i10 == 40010 ? 5 : 0, 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
            a aVar = new a(0);
            aVar.m4377e(new C2775r4(i10), objM4364l);
            return aVar.m4373a();
        }
        int i11 = Integer.parseInt(str.substring(39));
        Object objM4364l2 = m4364l(m4365m(i11), 9, bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
        a aVar2 = new a(0);
        C1255m.m2199m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", aVar2.f8652b == null);
        aVar2.f8653c = i11;
        aVar2.f8660j = m4357a(m4365m(i11), objM4364l2);
        return aVar2.m4373a();
    }

    /* JADX INFO: renamed from: g */
    public static C6809l0 m4360g(List list, C2781s4 c2781s4, InterfaceC25705F.a aVar) {
        AbstractC6765E.a aVar2 = new AbstractC6765E.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C2698f c2698f = (C2698f) list.get(i10);
            C2775r4 c2775r4 = c2698f.f8641a;
            if (c2775r4 != null) {
                c2781s4.getClass();
                if (!c2781s4.f9110a.contains(c2775r4)) {
                }
                aVar2.m9111c(c2698f);
            }
            int i11 = c2698f.f8642b;
            if (i11 == -1 || !aVar.m32077a(i11)) {
                if (c2698f.f8649i) {
                    c2698f = new C2698f(c2698f.f8641a, c2698f.f8642b, c2698f.f8643c, c2698f.f8644d, c2698f.f8645e, c2698f.f8646f, new Bundle(c2698f.f8647g), false, c2698f.f8648h, c2698f.f8650j);
                }
                aVar2.m9111c(c2698f);
            } else {
                aVar2.m9111c(c2698f);
            }
        }
        return aVar2.m9128g();
    }

    /* JADX INFO: renamed from: i */
    public static C2698f m4361i(int i10, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f8631k);
        C2775r4 c2775r4M4613a = bundle2 == null ? null : C2775r4.m4613a(bundle2);
        int i11 = bundle.getInt(f8632l, -1);
        int i12 = bundle.getInt(f8633m, 0);
        CharSequence charSequence = bundle.getCharSequence(f8634n, "");
        Bundle bundleM1000n = C0519d0.m1000n(bundle.getBundle(f8635o));
        boolean z10 = i10 < 3 || bundle.getBoolean(f8636p, true);
        Uri uri = (Uri) bundle.getParcelable(f8637q);
        int i13 = bundle.getInt(f8638r, 0);
        int[] intArray = bundle.getIntArray(f8639s);
        a aVar = new a(i13, i12);
        String str = f8640t;
        if (c2775r4M4613a != null) {
            aVar.m4377e(c2775r4M4613a, m4364l(c2775r4M4613a.f9097a == 40010 ? 5 : 0, i10, bundle, str));
        }
        if (i11 != -1) {
            Object objM4364l = m4364l(m4365m(i11), i10, bundle, str);
            C1255m.m2199m("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", aVar.f8652b == null);
            aVar.f8653c = i11;
            aVar.f8660j = m4357a(m4365m(i11), objM4364l);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT) || Objects.equals(uri.getScheme(), "android.resource"))) {
            aVar.m4374b(uri);
        }
        aVar.f8656f = charSequence;
        if (bundleM1000n == null) {
            bundleM1000n = Bundle.EMPTY;
        }
        aVar.f8657g = new Bundle(bundleM1000n);
        aVar.f8658h = z10;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        C1255m.m2200n(intArray.length != 0);
        C7991a c7991a = C7991a.f27342c;
        aVar.f8659i = intArray.length == 0 ? C7991a.f27342c : new C7991a(Arrays.copyOf(intArray, intArray.length));
        return aVar.m4373a();
    }

    /* JADX INFO: renamed from: j */
    public static C6809l0 m4362j(List list, boolean z10, boolean z11, int i10) {
        int iM10447a;
        if (list.isEmpty()) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < list.size(); i13++) {
            C2698f c2698f = (C2698f) list.get(i13);
            if (c2698f.f8649i && c2698f.m4367b()) {
                int i14 = 0;
                while (true) {
                    C7991a c7991a = c2698f.f8648h;
                    if (i14 >= c7991a.f27344b || (iM10447a = c7991a.m10447a(i14)) == 6) {
                        break;
                    }
                    if (z10 && i11 == -1 && iM10447a == 2) {
                        i11 = i13;
                        break;
                    }
                    if (z11 && i12 == -1 && iM10447a == 3) {
                        i12 = i13;
                        break;
                    }
                    i14++;
                }
            }
        }
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        if (i11 != -1) {
            aVar.m9111c(((C2698f) list.get(i11)).m4368e(2, i10));
        }
        if (i12 != -1) {
            aVar.m9111c(((C2698f) list.get(i12)).m4368e(3, i10));
        }
        for (int i15 = 0; i15 < list.size(); i15++) {
            C2698f c2698f2 = (C2698f) list.get(i15);
            if (c2698f2.f8649i && c2698f2.m4367b() && i15 != i11 && i15 != i12) {
                int i16 = 0;
                while (true) {
                    C7991a c7991a2 = c2698f2.f8648h;
                    if (i16 >= c7991a2.f27344b) {
                        i16 = -1;
                        break;
                    }
                    if (c7991a2.f27343a[i16] == 6) {
                        break;
                    }
                    i16++;
                }
                if (i16 >= 0) {
                    aVar.m9111c(c2698f2.m4368e(6, i10));
                }
            }
        }
        return aVar.m9128g();
    }

    /* JADX INFO: renamed from: k */
    public static C6809l0 m4363k(List list, InterfaceC25705F.a aVar, Bundle bundle) {
        if (list.isEmpty()) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            return C6809l0.f23112e;
        }
        boolean zM32148a = aVar.f88377a.m32148a(7, 6);
        boolean zM32148a2 = aVar.f88377a.m32148a(9, 8);
        boolean z10 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i10 = (zM32148a || z10) ? -1 : 0;
        int i11 = (zM32148a2 || z11) ? -1 : i10 == 0 ? 1 : 0;
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar2 = new AbstractC6765E.a();
        for (int i12 = 0; i12 < list.size(); i12++) {
            C2698f c2698f = (C2698f) list.get(i12);
            if (i12 == i10) {
                if (i11 == -1) {
                    aVar2.m9111c(c2698f.m4369f(new C7991a(new int[]{2, 6})));
                } else {
                    aVar2.m9111c(c2698f.m4369f(new C7991a(new int[]{2, 3, 6})));
                }
            } else if (i12 == i11) {
                aVar2.m9111c(c2698f.m4369f(new C7991a(new int[]{3, 6})));
            } else {
                aVar2.m9111c(c2698f.m4369f(new C7991a(new int[]{6})));
            }
        }
        return aVar2.m9128g();
    }

    /* JADX INFO: renamed from: l */
    public static Object m4364l(int i10, int i11, Bundle bundle, String str) {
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
                return AbstractC25706G.m32086a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle(str);
                bundle3.getClass();
                return C25744w.m32159b(i11, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle(str);
                bundle4.getClass();
                return C25746y.m32170b(i11, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle(str);
                bundle5.getClass();
                return C25715P.m32108b(bundle5);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m4365m(int i10) {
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

    /* JADX INFO: renamed from: n */
    public static boolean m4366n(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4367b() {
        Object obj = this.f8650j;
        C2775r4 c2775r4 = this.f8641a;
        if (c2775r4 != null) {
            int i10 = c2775r4.f9097a;
            if (i10 != 0) {
                return i10 == 40010 && obj != null;
            }
            return true;
        }
        int i11 = this.f8642b;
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

    /* JADX INFO: renamed from: e */
    public final C2698f m4368e(int i10, int i11) {
        String str;
        C2775r4 c2775r4 = this.f8641a;
        if (c2775r4 != null && c2775r4.f9097a == 0) {
            return m4369f(new C7991a(new int[]{i10}));
        }
        Bundle bundle = Bundle.EMPTY;
        if (this.f8650j != null) {
            bundle = new Bundle();
            m4372p("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i11, bundle);
        }
        if (c2775r4 != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + c2775r4.f9097a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.f8642b;
        }
        return new C2698f(new C2775r4(str, bundle), -1, this.f8643c, this.f8644d, this.f8645e, this.f8646f, this.f8647g, this.f8649i, new C7991a(new int[]{i10}), null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2698f)) {
            return false;
        }
        C2698f c2698f = (C2698f) obj;
        return Objects.equals(this.f8641a, c2698f.f8641a) && this.f8642b == c2698f.f8642b && this.f8643c == c2698f.f8643c && this.f8644d == c2698f.f8644d && Objects.equals(this.f8645e, c2698f.f8645e) && TextUtils.equals(this.f8646f, c2698f.f8646f) && this.f8649i == c2698f.f8649i && this.f8648h.equals(c2698f.f8648h) && Objects.equals(this.f8650j, c2698f.f8650j);
    }

    /* JADX INFO: renamed from: f */
    public final C2698f m4369f(C7991a c7991a) {
        if (this.f8648h.equals(c7991a)) {
            return this;
        }
        Bundle bundle = new Bundle(this.f8647g);
        return new C2698f(this.f8641a, this.f8642b, this.f8643c, this.f8644d, this.f8645e, this.f8646f, bundle, this.f8649i, c7991a, this.f8650j);
    }

    /* JADX INFO: renamed from: h */
    public final void m4370h(InterfaceC25705F interfaceC25705F) {
        if (this.f8649i) {
            Object obj = this.f8650j;
            int i10 = this.f8642b;
            if (i10 == 19) {
                if (obj != null) {
                    interfaceC25705F.mo4074E((C25746y) obj);
                    return;
                }
                return;
            }
            if (i10 == 24) {
                if (obj != null) {
                    interfaceC25705F.setVolume(((Float) obj).floatValue());
                    return;
                } else if (interfaceC25705F.getVolume() == 0.0f) {
                    interfaceC25705F.mo4136x();
                    return;
                } else {
                    interfaceC25705F.mo4075F();
                    return;
                }
            }
            if (i10 == 29) {
                if (obj != null) {
                    interfaceC25705F.mo4082M((C25715P) obj);
                    return;
                }
                return;
            }
            if (i10 == 31) {
                if (obj != null) {
                    interfaceC25705F.mo4129r((C25744w) obj);
                    return;
                }
                return;
            }
            switch (i10) {
                case 1:
                    if (obj == null) {
                        interfaceC25705F.setPlayWhenReady(!interfaceC25705F.getPlayWhenReady());
                    } else {
                        interfaceC25705F.setPlayWhenReady(((Boolean) obj).booleanValue());
                    }
                    break;
                case 2:
                    interfaceC25705F.prepare();
                    break;
                case 3:
                    interfaceC25705F.stop();
                    break;
                case 4:
                    interfaceC25705F.seekToDefaultPosition();
                    break;
                case 5:
                    if (obj != null) {
                        interfaceC25705F.seekTo(((Long) obj).longValue());
                    }
                    break;
                case 6:
                    interfaceC25705F.mo4122n();
                    break;
                case 7:
                    interfaceC25705F.mo4135w();
                    break;
                case 8:
                    interfaceC25705F.mo4137y();
                    break;
                case 9:
                    interfaceC25705F.mo4078I();
                    break;
                case 10:
                    if (obj != null) {
                        interfaceC25705F.seekToDefaultPosition(((Integer) obj).intValue());
                    }
                    break;
                case 11:
                    interfaceC25705F.mo4111h0();
                    break;
                case 12:
                    interfaceC25705F.mo4109g0();
                    break;
                case 13:
                    if (obj != null) {
                        interfaceC25705F.mo4114j(((Float) obj).floatValue());
                    }
                    break;
                case 14:
                    if (obj == null) {
                        interfaceC25705F.setShuffleModeEnabled(!interfaceC25705F.getShuffleModeEnabled());
                    } else {
                        interfaceC25705F.setShuffleModeEnabled(((Boolean) obj).booleanValue());
                    }
                    break;
                case 15:
                    if (obj != null) {
                        interfaceC25705F.setRepeatMode(((Integer) obj).intValue());
                    }
                    break;
            }
        }
    }

    public final int hashCode() {
        return Objects.hash(this.f8641a, Integer.valueOf(this.f8642b), Integer.valueOf(this.f8643c), Integer.valueOf(this.f8644d), this.f8646f, Boolean.valueOf(this.f8649i), this.f8645e, this.f8648h, this.f8650j);
    }

    /* JADX INFO: renamed from: o */
    public final Bundle m4371o(int i10) {
        Bundle bundle = new Bundle();
        C2775r4 c2775r4 = this.f8641a;
        if (c2775r4 != null) {
            bundle.putBundle(f8631k, c2775r4.m4614b());
        }
        int i11 = this.f8642b;
        if (i11 != -1) {
            bundle.putInt(f8632l, i11);
        }
        int i12 = this.f8643c;
        if (i12 != 0) {
            bundle.putInt(f8638r, i12);
        }
        int i13 = this.f8644d;
        if (i13 != 0) {
            bundle.putInt(f8633m, i13);
        }
        CharSequence charSequence = this.f8646f;
        if (charSequence != "") {
            bundle.putCharSequence(f8634n, charSequence);
        }
        Bundle bundle2 = this.f8647g;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f8635o, bundle2);
        }
        Uri uri = this.f8645e;
        if (uri != null) {
            bundle.putParcelable(f8637q, uri);
        }
        boolean z10 = this.f8649i;
        if (!z10) {
            bundle.putBoolean(f8636p, z10);
        }
        C7991a c7991a = this.f8648h;
        if (c7991a.f27344b != 1 || c7991a.m10447a(0) != 6) {
            bundle.putIntArray(f8639s, Arrays.copyOfRange(c7991a.f27343a, 0, c7991a.f27344b));
        }
        if (this.f8650j != null) {
            m4372p(f8640t, i10, bundle);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: p */
    public final void m4372p(String str, int i10, Bundle bundle) {
        int iM4365m;
        C2775r4 c2775r4 = this.f8641a;
        if (c2775r4 != null) {
            iM4365m = c2775r4.f9097a == 40010 ? 5 : 0;
        } else {
            iM4365m = m4365m(this.f8642b);
        }
        Object obj = this.f8650j;
        switch (iM4365m) {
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
                bundle.putBundle(str, ((AbstractC25706G) obj).mo32075c());
                break;
            case 6:
                bundle.putBundle(str, ((C25744w) obj).m32162d(i10, false));
                break;
            case 7:
                bundle.putBundle(str, ((C25746y) obj).m32172c(i10));
                break;
            case 8:
                bundle.putBundle(str, ((C25715P) obj).mo8945c());
                break;
        }
    }
}
