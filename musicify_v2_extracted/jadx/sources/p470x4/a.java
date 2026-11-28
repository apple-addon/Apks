package p470x4;

import C3.C1005x;
import C3.K;
import Dg.i;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p450w4.j;
import p450w4.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f82910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f82911k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<B3.a> f82914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List<B3.a> f82915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f82916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f82917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f82918s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f82919t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f82920u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f82921v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f82922x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f82923y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f82907z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f82900A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f82901B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f82902C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, BR.isFirst, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, BR.isItemSelected, 93, BR.isLoading, BR.isPlayerVisible, BR.isSeeAllInvisible, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, BR.displayTextTitle, BR.downloaded, BR.drawableResId, BR.duration, 120, 121, 122, BR.isInUberHeader, BR.isPreviewPlaying, BR.isCloudIdUniversal, BR.isPageHeader, 9632};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f82903D = {BR.hideSeparator, BR.hideTitle, 189, BR.imageUrls, 8482, BR.heroArtwork, BR.heroBGColor, 9834, 224, 32, BR.isInitialized, BR.isFloatingSearchBarHidden, BR.isLast, BR.isLyricRtl, BR.isPlaying, BR.isSeeAllVisible};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f82904E = {BR.imageWidth, BR.inviter_email_id, BR.isDarkArtwork, BR.isDownloading, BR.isEnabled, BR.isSelectAllChecked, 8216, BR.height, 42, 39, 8212, BR.hideDivider, 8480, 8226, 8220, 8221, 192, BR.impressionIds, BR.invitee_first_name, 200, BR.isActionDisabled, BR.isActionModeActive, BR.isLaunchAsLibraryItem, BR.isAvailable, 207, BR.isMadeForYou, BR.isDarkBG, BR.isDividerVisible, BR.isPronunciationRtl, 219, BR.hideEndMargin, BR.imageHeight};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f82905F = {BR.inLibrary, BR.isFollowButtonInactive, BR.isAddMusicMode, BR.isActivated, BR.isLive, BR.isCollaborative, BR.isPiP, BR.isDarkBackground, BR.isPlaylist, BR.elapsedTimeFormatted, 125, 92, 94, 95, 124, 126, BR.includedLayoutMargins, BR.isGreyedOut, BR.isDescriptionEnabled, BR.isPointerOnTop, BR.isExplicit, BR.heroOverlayDesc, BR.heroImageUrl, 9474, BR.indicatorColor, BR.isGroup, BR.isDigitalMaster, BR.isProfileEditMode, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean[] f82906G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f82909i = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f82908h = new K();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<C0884a> f82912m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0884a f82913n = new C0884a(0, 4);
    public int w = 0;
    public final long l = 16000000;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0884a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f82924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f82925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final StringBuilder f82926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f82927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f82928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f82929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f82930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f82931h;

        /* JADX INFO: renamed from: x4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0885a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f82932a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f82933b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f82934c;

            public C0885a(int i10, boolean z10, int i11) {
                this.f82932a = i10;
                this.f82933b = z10;
                this.f82934c = i11;
            }
        }

        public C0884a(int i10, int i11) {
            ArrayList arrayList = new ArrayList();
            this.f82924a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f82925b = arrayList2;
            StringBuilder sb2 = new StringBuilder();
            this.f82926c = sb2;
            this.f82930g = i10;
            arrayList.clear();
            arrayList2.clear();
            sb2.setLength(0);
            this.f82927d = 15;
            this.f82928e = 0;
            this.f82929f = 0;
            this.f82931h = i11;
        }

        public final void a(char c10) {
            StringBuilder sb2 = this.f82926c;
            if (sb2.length() < 32) {
                sb2.append(c10);
            }
        }

        public final void b() {
            StringBuilder sb2 = this.f82926c;
            int length = sb2.length();
            if (length > 0) {
                sb2.delete(length - 1, length);
                ArrayList arrayList = this.f82924a;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C0885a c0885a = (C0885a) arrayList.get(size);
                    int i10 = c0885a.f82934c;
                    if (i10 != length) {
                        return;
                    }
                    c0885a.f82934c = i10 - 1;
                }
            }
        }

        public final B3.a c(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f82925b;
                if (i11 >= arrayList.size()) {
                    break;
                }
                spannableStringBuilder.append((CharSequence) arrayList.get(i11));
                spannableStringBuilder.append('\n');
                i11++;
            }
            spannableStringBuilder.append((CharSequence) d());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f82928e + this.f82929f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                if (this.f82930g != 2 || (Math.abs(i13) >= 3 && length >= 0)) {
                    i10 = (this.f82930g != 2 || i13 <= 0) ? 0 : 2;
                } else {
                    i10 = 1;
                }
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f82927d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f82930g == 1) {
                i14 -= this.f82931h - 1;
            }
            B3.a.C0012a c0012a = new B3.a.C0012a();
            c0012a.f851a = spannableStringBuilder;
            c0012a.f852b = null;
            c0012a.f853c = Layout.Alignment.ALIGN_NORMAL;
            c0012a.f855e = i14;
            c0012a.f856f = 1;
            c0012a.f858h = f10;
            c0012a.f859i = i10;
            return c0012a.a();
        }

        public final SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f82926c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (true) {
                ArrayList arrayList = this.f82924a;
                if (i14 >= arrayList.size()) {
                    break;
                }
                C0885a c0885a = (C0885a) arrayList.get(i14);
                boolean z11 = c0885a.f82933b;
                int i16 = c0885a.f82932a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.f82901B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0885a.f82934c;
                i14++;
                if (i17 != (i14 < arrayList.size() ? ((C0885a) arrayList.get(i14)).f82934c : length)) {
                    if (i10 != -1 && !z11) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i17, 33);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i11, i17, 33);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        if (i12 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i15, i17, 33);
                        }
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
            }
            if (i11 != -1 && i11 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, length, 33);
            }
            if (i15 != length && i12 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i15, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final boolean e() {
            return this.f82924a.isEmpty() && this.f82925b.isEmpty() && this.f82926c.length() == 0;
        }
    }

    public a(int i10) {
        if (i10 == 1) {
            this.f82911k = 0;
            this.f82910j = 0;
        } else if (i10 == 2) {
            this.f82911k = 1;
            this.f82910j = 0;
        } else if (i10 == 3) {
            this.f82911k = 0;
            this.f82910j = 1;
        } else if (i10 != 4) {
            C1005x.g("Invalid channel. Defaulting to CC1.");
            this.f82911k = 0;
            this.f82910j = 0;
        } else {
            this.f82911k = 1;
            this.f82910j = 1;
        }
        i(0);
        h();
        this.f82922x = true;
        this.f82923y = C.TIME_UNSET;
    }

    @Override // p470x4.c
    public final i c() {
        List<B3.a> list = this.f82914o;
        this.f82915p = list;
        list.getClass();
        return new i(list);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb A[FALL_THROUGH] */
    @Override // p470x4.c
    public final void d(c.a aVar) {
        int i10;
        boolean z10;
        ByteBuffer byteBuffer = aVar.f6068d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        K k10 = this.f82908h;
        k10.L(bArrArray, iLimit);
        int i11 = -1;
        if (this.f82909i == -1 && k10.a() > 2) {
            int iJ = k10.j();
            if ((iJ & BR.isProfileEditMode) == 248) {
                this.f82909i = 3;
            } else {
                this.f82909i = 2;
            }
            C1005x.f("First byte: " + Integer.toBinaryString(iJ) + ".  Packet length set to " + this.f82909i);
        }
        boolean z11 = false;
        while (this.f82909i != i11) {
            int iA = k10.a();
            int i12 = this.f82909i;
            if (iA < i12) {
                if (z11) {
                    i10 = this.f82916q;
                    if (i10 != 1 || i10 == 3) {
                        this.f82914o = g();
                        this.f82923y = this.f82984e;
                    }
                    return;
                }
            }
            int iA2 = i12 == 2 ? -4 : k10.A();
            int iA3 = k10.A();
            int iA4 = k10.A();
            if ((iA2 & 2) == 0 && (iA2 & 1) == this.f82910j) {
                byte b10 = (byte) (iA3 & 127);
                byte b11 = (byte) (iA4 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f82918s;
                    if ((iA2 & 4) == 4) {
                        boolean[] zArr = f82906G;
                        if (zArr[iA3] && zArr[iA4]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f82918s = z10;
                    if (!z10 || (b10 & 240) != 16) {
                        this.f82919t = false;
                    } else if (this.f82919t && this.f82920u == b10 && this.f82921v == b11) {
                        this.f82919t = false;
                    } else {
                        this.f82919t = true;
                        this.f82920u = b10;
                        this.f82921v = b11;
                    }
                    if (z10) {
                        if (1 <= b10 && b10 <= 15) {
                            this.f82922x = false;
                        } else if ((b10 & 246) == 20) {
                            if (b11 != 32 && b11 != 47) {
                                switch (b11) {
                                    default:
                                        switch (b11) {
                                            case 42:
                                            case 43:
                                                this.f82922x = false;
                                                break;
                                        }
                                    case 37:
                                    case 38:
                                    case 39:
                                        this.f82922x = true;
                                        break;
                                }
                            } else {
                                this.f82922x = true;
                            }
                        }
                        if (this.f82922x) {
                            int i13 = b10 & 224;
                            if (i13 == 0) {
                                this.w = (b10 >> 3) & 1;
                            }
                            if (this.w == this.f82911k) {
                                if (i13 == 0) {
                                    int i14 = b10 & 247;
                                    if (i14 == 17 && (b11 & 240) == 48) {
                                        this.f82913n.a((char) f82903D[b11 & 15]);
                                    } else {
                                        int i15 = b10 & 246;
                                        if (i15 == 18 && (b11 & 224) == 32) {
                                            this.f82913n.b();
                                            this.f82913n.a((char) ((b10 & 1) == 0 ? f82904E[b11 & 31] : f82905F[b11 & 31]));
                                        } else if (i14 == 17 && (b11 & 240) == 32) {
                                            this.f82913n.a(' ');
                                            boolean z13 = (b11 & 1) == 1;
                                            C0884a c0884a = this.f82913n;
                                            c0884a.f82924a.add(new C0884a.C0885a((b11 >> 1) & 7, z13, c0884a.f82926c.length()));
                                        } else if ((b10 & 240) == 16 && (b11 & 192) == 64) {
                                            int i16 = f82907z[b10 & 7];
                                            if ((b11 & 32) != 0) {
                                                i16++;
                                            }
                                            C0884a c0884a2 = this.f82913n;
                                            if (i16 != c0884a2.f82927d) {
                                                if (this.f82916q != 1 && !c0884a2.e()) {
                                                    C0884a c0884a3 = new C0884a(this.f82916q, this.f82917r);
                                                    this.f82913n = c0884a3;
                                                    this.f82912m.add(c0884a3);
                                                }
                                                this.f82913n.f82927d = i16;
                                            }
                                            boolean z14 = (b11 & 16) == 16;
                                            boolean z15 = (b11 & 1) == 1;
                                            int i17 = (b11 >> 1) & 7;
                                            C0884a c0884a4 = this.f82913n;
                                            c0884a4.f82924a.add(new C0884a.C0885a(z14 ? 8 : i17, z15, c0884a4.f82926c.length()));
                                            if (z14) {
                                                this.f82913n.f82928e = f82900A[i17];
                                            }
                                        } else if (i14 == 23 && b11 >= 33 && b11 <= 35) {
                                            this.f82913n.f82929f = b11 - 32;
                                        } else if (i15 == 20 && (b11 & 240) == 32) {
                                            if (b11 == 32) {
                                                i(2);
                                            } else if (b11 != 41) {
                                                switch (b11) {
                                                    case 37:
                                                        i(1);
                                                        this.f82917r = 2;
                                                        this.f82913n.f82931h = 2;
                                                        break;
                                                    case 38:
                                                        i(1);
                                                        this.f82917r = 3;
                                                        this.f82913n.f82931h = 3;
                                                        break;
                                                    case 39:
                                                        i(1);
                                                        this.f82917r = 4;
                                                        this.f82913n.f82931h = 4;
                                                        break;
                                                    default:
                                                        int i18 = this.f82916q;
                                                        if (i18 != 0) {
                                                            if (b11 != 33) {
                                                                switch (b11) {
                                                                    case 44:
                                                                        this.f82914o = Collections.EMPTY_LIST;
                                                                        if (i18 == 1 || i18 == 3) {
                                                                            h();
                                                                        }
                                                                        break;
                                                                    case 45:
                                                                        if (i18 == 1 && !this.f82913n.e()) {
                                                                            C0884a c0884a5 = this.f82913n;
                                                                            ArrayList arrayList = c0884a5.f82925b;
                                                                            arrayList.add(c0884a5.d());
                                                                            c0884a5.f82926c.setLength(0);
                                                                            c0884a5.f82924a.clear();
                                                                            int iMin = Math.min(c0884a5.f82931h, c0884a5.f82927d);
                                                                            while (arrayList.size() >= iMin) {
                                                                                arrayList.remove(0);
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 46:
                                                                        h();
                                                                        break;
                                                                    case 47:
                                                                        this.f82914o = g();
                                                                        h();
                                                                        break;
                                                                }
                                                            } else {
                                                                this.f82913n.b();
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            } else {
                                                i(3);
                                            }
                                        }
                                    }
                                } else {
                                    C0884a c0884a6 = this.f82913n;
                                    int[] iArr = f82902C;
                                    c0884a6.a((char) iArr[(b10 & 127) - 32]);
                                    if ((b11 & 224) != 0) {
                                        this.f82913n.a((char) iArr[(b11 & 127) - 32]);
                                    }
                                }
                                z11 = true;
                            }
                        }
                    } else if (z12) {
                        h();
                        z11 = true;
                    }
                }
            }
            i11 = -1;
        }
        if (z11) {
            i10 = this.f82916q;
            if (i10 != 1) {
            }
            this.f82914o = g();
            this.f82923y = this.f82984e;
        }
    }

    @Override // p470x4.c, H3.d
    /* JADX INFO: renamed from: e */
    public final m dequeueOutputBuffer() throws j {
        m mVarPollFirst;
        m mVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (mVarDequeueOutputBuffer != null) {
            return mVarDequeueOutputBuffer;
        }
        long j10 = this.l;
        if (j10 == C.TIME_UNSET) {
            return null;
        }
        long j11 = this.f82923y;
        if (j11 == C.TIME_UNSET || this.f82984e - j11 < j10 || (mVarPollFirst = this.f82981b.pollFirst()) == null) {
            return null;
        }
        this.f82914o = Collections.EMPTY_LIST;
        this.f82923y = C.TIME_UNSET;
        i iVarC = c();
        long j12 = this.f82984e;
        mVarPollFirst.f6073b = j12;
        mVarPollFirst.f80231d = iVarC;
        mVarPollFirst.f80232e = j12;
        return mVarPollFirst;
    }

    @Override // p470x4.c
    public final boolean f() {
        return this.f82914o != this.f82915p;
    }

    @Override // p470x4.c, H3.d
    public final void flush() {
        super.flush();
        this.f82914o = null;
        this.f82915p = null;
        i(0);
        this.f82917r = 4;
        this.f82913n.f82931h = 4;
        h();
        this.f82918s = false;
        this.f82919t = false;
        this.f82920u = (byte) 0;
        this.f82921v = (byte) 0;
        this.w = 0;
        this.f82922x = true;
        this.f82923y = C.TIME_UNSET;
        this.f82909i = -1;
    }

    public final ArrayList g() {
        ArrayList<C0884a> arrayList = this.f82912m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            B3.a aVarC = arrayList.get(i10).c(Integer.MIN_VALUE);
            arrayList2.add(aVarC);
            if (aVarC != null) {
                iMin = Math.min(iMin, aVarC.f842i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            B3.a aVarC2 = (B3.a) arrayList2.get(i11);
            if (aVarC2 != null) {
                if (aVarC2.f842i != iMin) {
                    aVarC2 = arrayList.get(i11).c(iMin);
                    aVarC2.getClass();
                }
                arrayList3.add(aVarC2);
            }
        }
        return arrayList3;
    }

    public final void h() {
        C0884a c0884a = this.f82913n;
        c0884a.f82930g = this.f82916q;
        c0884a.f82924a.clear();
        c0884a.f82925b.clear();
        c0884a.f82926c.setLength(0);
        c0884a.f82927d = 15;
        c0884a.f82928e = 0;
        c0884a.f82929f = 0;
        ArrayList<C0884a> arrayList = this.f82912m;
        arrayList.clear();
        arrayList.add(this.f82913n);
    }

    public final void i(int i10) {
        int i11 = this.f82916q;
        if (i11 == i10) {
            return;
        }
        this.f82916q = i10;
        if (i10 != 3) {
            h();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.f82914o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i12 = 0;
        while (true) {
            ArrayList<C0884a> arrayList = this.f82912m;
            if (i12 >= arrayList.size()) {
                return;
            }
            arrayList.get(i12).f82930g = i10;
            i12++;
        }
    }

    @Override // p470x4.c, H3.d
    public final void release() {
    }
}
