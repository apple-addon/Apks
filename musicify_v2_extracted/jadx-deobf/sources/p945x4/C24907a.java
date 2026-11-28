package p945x4;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0550x;
import p082Dg.C0865i;
import p924w4.AbstractC24307m;
import p924w4.C24304j;

/* JADX INFO: renamed from: x4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24907a extends AbstractC24909c {

    /* JADX INFO: renamed from: j */
    public final int f84759j;

    /* JADX INFO: renamed from: k */
    public final int f84760k;

    /* JADX INFO: renamed from: o */
    public List<C0229a> f84764o;

    /* JADX INFO: renamed from: p */
    public List<C0229a> f84765p;

    /* JADX INFO: renamed from: q */
    public int f84766q;

    /* JADX INFO: renamed from: r */
    public int f84767r;

    /* JADX INFO: renamed from: s */
    public boolean f84768s;

    /* JADX INFO: renamed from: t */
    public boolean f84769t;

    /* JADX INFO: renamed from: u */
    public byte f84770u;

    /* JADX INFO: renamed from: v */
    public byte f84771v;

    /* JADX INFO: renamed from: x */
    public boolean f84773x;

    /* JADX INFO: renamed from: y */
    public long f84774y;

    /* JADX INFO: renamed from: z */
    public static final int[] f84756z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A */
    public static final int[] f84749A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B */
    public static final int[] f84750B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C */
    public static final int[] f84751C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, C13449BR.isFirst, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, C13449BR.isItemSelected, 93, C13449BR.isLoading, C13449BR.isPlayerVisible, C13449BR.isSeeAllInvisible, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, C13449BR.displayTextTitle, C13449BR.downloaded, C13449BR.drawableResId, C13449BR.duration, 120, 121, 122, C13449BR.isInUberHeader, C13449BR.isPreviewPlaying, C13449BR.isCloudIdUniversal, C13449BR.isPageHeader, 9632};

    /* JADX INFO: renamed from: D */
    public static final int[] f84752D = {C13449BR.hideSeparator, C13449BR.hideTitle, 189, C13449BR.imageUrls, 8482, C13449BR.heroArtwork, C13449BR.heroBGColor, 9834, 224, 32, C13449BR.isInitialized, C13449BR.isFloatingSearchBarHidden, C13449BR.isLast, C13449BR.isLyricRtl, C13449BR.isPlaying, C13449BR.isSeeAllVisible};

    /* JADX INFO: renamed from: E */
    public static final int[] f84753E = {C13449BR.imageWidth, C13449BR.inviter_email_id, C13449BR.isDarkArtwork, C13449BR.isDownloading, C13449BR.isEnabled, C13449BR.isSelectAllChecked, 8216, C13449BR.height, 42, 39, 8212, C13449BR.hideDivider, 8480, 8226, 8220, 8221, 192, C13449BR.impressionIds, C13449BR.invitee_first_name, 200, C13449BR.isActionDisabled, C13449BR.isActionModeActive, C13449BR.isLaunchAsLibraryItem, C13449BR.isAvailable, 207, C13449BR.isMadeForYou, C13449BR.isDarkBG, C13449BR.isDividerVisible, C13449BR.isPronunciationRtl, 219, C13449BR.hideEndMargin, C13449BR.imageHeight};

    /* JADX INFO: renamed from: F */
    public static final int[] f84754F = {C13449BR.inLibrary, C13449BR.isFollowButtonInactive, C13449BR.isAddMusicMode, C13449BR.isActivated, C13449BR.isLive, C13449BR.isCollaborative, C13449BR.isPiP, C13449BR.isDarkBackground, C13449BR.isPlaylist, C13449BR.elapsedTimeFormatted, 125, 92, 94, 95, 124, 126, C13449BR.includedLayoutMargins, C13449BR.isGreyedOut, C13449BR.isDescriptionEnabled, C13449BR.isPointerOnTop, C13449BR.isExplicit, C13449BR.heroOverlayDesc, C13449BR.heroImageUrl, 9474, C13449BR.indicatorColor, C13449BR.isGroup, C13449BR.isDigitalMaster, C13449BR.isProfileEditMode, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G */
    public static final boolean[] f84755G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: i */
    public int f84758i = -1;

    /* JADX INFO: renamed from: h */
    public final C0497K f84757h = new C0497K();

    /* JADX INFO: renamed from: m */
    public final ArrayList<a> f84762m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public a f84763n = new a(0, 4);

    /* JADX INFO: renamed from: w */
    public int f84772w = 0;

    /* JADX INFO: renamed from: l */
    public final long f84761l = 16000000;

    /* JADX INFO: renamed from: x4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f84775a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f84776b;

        /* JADX INFO: renamed from: c */
        public final StringBuilder f84777c;

        /* JADX INFO: renamed from: d */
        public int f84778d;

        /* JADX INFO: renamed from: e */
        public int f84779e;

        /* JADX INFO: renamed from: f */
        public int f84780f;

        /* JADX INFO: renamed from: g */
        public int f84781g;

        /* JADX INFO: renamed from: h */
        public int f84782h;

        /* JADX INFO: renamed from: x4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26289a {

            /* JADX INFO: renamed from: a */
            public final int f84783a;

            /* JADX INFO: renamed from: b */
            public final boolean f84784b;

            /* JADX INFO: renamed from: c */
            public int f84785c;

            public C26289a(int i10, boolean z10, int i11) {
                this.f84783a = i10;
                this.f84784b = z10;
                this.f84785c = i11;
            }
        }

        public a(int i10, int i11) {
            ArrayList arrayList = new ArrayList();
            this.f84775a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f84776b = arrayList2;
            StringBuilder sb2 = new StringBuilder();
            this.f84777c = sb2;
            this.f84781g = i10;
            arrayList.clear();
            arrayList2.clear();
            sb2.setLength(0);
            this.f84778d = 15;
            this.f84779e = 0;
            this.f84780f = 0;
            this.f84782h = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m31065a(char c10) {
            StringBuilder sb2 = this.f84777c;
            if (sb2.length() < 32) {
                sb2.append(c10);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m31066b() {
            StringBuilder sb2 = this.f84777c;
            int length = sb2.length();
            if (length > 0) {
                sb2.delete(length - 1, length);
                ArrayList arrayList = this.f84775a;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C26289a c26289a = (C26289a) arrayList.get(size);
                    int i10 = c26289a.f84785c;
                    if (i10 != length) {
                        return;
                    }
                    c26289a.f84785c = i10 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final C0229a m31067c(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f84776b;
                if (i11 >= arrayList.size()) {
                    break;
                }
                spannableStringBuilder.append((CharSequence) arrayList.get(i11));
                spannableStringBuilder.append('\n');
                i11++;
            }
            spannableStringBuilder.append((CharSequence) m31068d());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f84779e + this.f84780f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                if (this.f84781g != 2 || (Math.abs(i13) >= 3 && length >= 0)) {
                    i10 = (this.f84781g != 2 || i13 <= 0) ? 0 : 2;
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
            int i14 = this.f84778d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f84781g == 1) {
                i14 -= this.f84782h - 1;
            }
            C0229a.a aVar = new C0229a.a();
            aVar.f831a = spannableStringBuilder;
            aVar.f832b = null;
            aVar.f833c = Layout.Alignment.ALIGN_NORMAL;
            aVar.f835e = i14;
            aVar.f836f = 1;
            aVar.f838h = f10;
            aVar.f839i = i10;
            return aVar.m477a();
        }

        /* JADX INFO: renamed from: d */
        public final SpannableString m31068d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f84777c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (true) {
                ArrayList arrayList = this.f84775a;
                if (i14 >= arrayList.size()) {
                    break;
                }
                C26289a c26289a = (C26289a) arrayList.get(i14);
                boolean z11 = c26289a.f84784b;
                int i16 = c26289a.f84783a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = C24907a.f84750B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c26289a.f84785c;
                i14++;
                if (i17 != (i14 < arrayList.size() ? ((C26289a) arrayList.get(i14)).f84785c : length)) {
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

        /* JADX INFO: renamed from: e */
        public final boolean m31069e() {
            return this.f84775a.isEmpty() && this.f84776b.isEmpty() && this.f84777c.length() == 0;
        }
    }

    public C24907a(int i10) {
        if (i10 == 1) {
            this.f84760k = 0;
            this.f84759j = 0;
        } else if (i10 == 2) {
            this.f84760k = 1;
            this.f84759j = 0;
        } else if (i10 == 3) {
            this.f84760k = 0;
            this.f84759j = 1;
        } else if (i10 != 4) {
            C0550x.m1062g("Invalid channel. Defaulting to CC1.");
            this.f84760k = 0;
            this.f84759j = 0;
        } else {
            this.f84760k = 1;
            this.f84759j = 1;
        }
        m31064i(0);
        m31063h();
        this.f84773x = true;
        this.f84774y = C16311C.TIME_UNSET;
    }

    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: c */
    public final C0865i mo31058c() {
        List<C0229a> list = this.f84764o;
        this.f84765p = list;
        list.getClass();
        return new C0865i(list);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb A[FALL_THROUGH] */
    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: d */
    public final void mo31059d(AbstractC24909c.a aVar) {
        int i10;
        boolean z10;
        ByteBuffer byteBuffer = aVar.f6118d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C0497K c0497k = this.f84757h;
        c0497k.m881L(bArrArray, iLimit);
        int i11 = -1;
        if (this.f84758i == -1 && c0497k.m885a() > 2) {
            int iM891j = c0497k.m891j();
            if ((iM891j & C13449BR.isProfileEditMode) == 248) {
                this.f84758i = 3;
            } else {
                this.f84758i = 2;
            }
            C0550x.m1061f("First byte: " + Integer.toBinaryString(iM891j) + ".  Packet length set to " + this.f84758i);
        }
        boolean z11 = false;
        while (this.f84758i != i11) {
            int iM885a = c0497k.m885a();
            int i12 = this.f84758i;
            if (iM885a < i12) {
                if (z11) {
                    i10 = this.f84766q;
                    if (i10 != 1 || i10 == 3) {
                        this.f84764o = m31062g();
                        this.f84774y = this.f84838e;
                    }
                    return;
                }
            }
            int iM870A = i12 == 2 ? -4 : c0497k.m870A();
            int iM870A2 = c0497k.m870A();
            int iM870A3 = c0497k.m870A();
            if ((iM870A & 2) == 0 && (iM870A & 1) == this.f84759j) {
                byte b10 = (byte) (iM870A2 & 127);
                byte b11 = (byte) (iM870A3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f84768s;
                    if ((iM870A & 4) == 4) {
                        boolean[] zArr = f84755G;
                        if (zArr[iM870A2] && zArr[iM870A3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f84768s = z10;
                    if (!z10 || (b10 & 240) != 16) {
                        this.f84769t = false;
                    } else if (this.f84769t && this.f84770u == b10 && this.f84771v == b11) {
                        this.f84769t = false;
                    } else {
                        this.f84769t = true;
                        this.f84770u = b10;
                        this.f84771v = b11;
                    }
                    if (z10) {
                        if (1 <= b10 && b10 <= 15) {
                            this.f84773x = false;
                        } else if ((b10 & 246) == 20) {
                            if (b11 != 32 && b11 != 47) {
                                switch (b11) {
                                    default:
                                        switch (b11) {
                                            case 42:
                                            case 43:
                                                this.f84773x = false;
                                                break;
                                        }
                                    case 37:
                                    case 38:
                                    case 39:
                                        this.f84773x = true;
                                        break;
                                }
                            } else {
                                this.f84773x = true;
                            }
                        }
                        if (this.f84773x) {
                            int i13 = b10 & 224;
                            if (i13 == 0) {
                                this.f84772w = (b10 >> 3) & 1;
                            }
                            if (this.f84772w == this.f84760k) {
                                if (i13 == 0) {
                                    int i14 = b10 & 247;
                                    if (i14 == 17 && (b11 & 240) == 48) {
                                        this.f84763n.m31065a((char) f84752D[b11 & 15]);
                                    } else {
                                        int i15 = b10 & 246;
                                        if (i15 == 18 && (b11 & 224) == 32) {
                                            this.f84763n.m31066b();
                                            this.f84763n.m31065a((char) ((b10 & 1) == 0 ? f84753E[b11 & 31] : f84754F[b11 & 31]));
                                        } else if (i14 == 17 && (b11 & 240) == 32) {
                                            this.f84763n.m31065a(' ');
                                            boolean z13 = (b11 & 1) == 1;
                                            a aVar2 = this.f84763n;
                                            aVar2.f84775a.add(new a.C26289a((b11 >> 1) & 7, z13, aVar2.f84777c.length()));
                                        } else if ((b10 & 240) == 16 && (b11 & 192) == 64) {
                                            int i16 = f84756z[b10 & 7];
                                            if ((b11 & 32) != 0) {
                                                i16++;
                                            }
                                            a aVar3 = this.f84763n;
                                            if (i16 != aVar3.f84778d) {
                                                if (this.f84766q != 1 && !aVar3.m31069e()) {
                                                    a aVar4 = new a(this.f84766q, this.f84767r);
                                                    this.f84763n = aVar4;
                                                    this.f84762m.add(aVar4);
                                                }
                                                this.f84763n.f84778d = i16;
                                            }
                                            boolean z14 = (b11 & 16) == 16;
                                            boolean z15 = (b11 & 1) == 1;
                                            int i17 = (b11 >> 1) & 7;
                                            a aVar5 = this.f84763n;
                                            aVar5.f84775a.add(new a.C26289a(z14 ? 8 : i17, z15, aVar5.f84777c.length()));
                                            if (z14) {
                                                this.f84763n.f84779e = f84749A[i17];
                                            }
                                        } else if (i14 == 23 && b11 >= 33 && b11 <= 35) {
                                            this.f84763n.f84780f = b11 - 32;
                                        } else if (i15 == 20 && (b11 & 240) == 32) {
                                            if (b11 == 32) {
                                                m31064i(2);
                                            } else if (b11 != 41) {
                                                switch (b11) {
                                                    case 37:
                                                        m31064i(1);
                                                        this.f84767r = 2;
                                                        this.f84763n.f84782h = 2;
                                                        break;
                                                    case 38:
                                                        m31064i(1);
                                                        this.f84767r = 3;
                                                        this.f84763n.f84782h = 3;
                                                        break;
                                                    case 39:
                                                        m31064i(1);
                                                        this.f84767r = 4;
                                                        this.f84763n.f84782h = 4;
                                                        break;
                                                    default:
                                                        int i18 = this.f84766q;
                                                        if (i18 != 0) {
                                                            if (b11 != 33) {
                                                                switch (b11) {
                                                                    case 44:
                                                                        this.f84764o = Collections.EMPTY_LIST;
                                                                        if (i18 == 1 || i18 == 3) {
                                                                            m31063h();
                                                                        }
                                                                        break;
                                                                    case 45:
                                                                        if (i18 == 1 && !this.f84763n.m31069e()) {
                                                                            a aVar6 = this.f84763n;
                                                                            ArrayList arrayList = aVar6.f84776b;
                                                                            arrayList.add(aVar6.m31068d());
                                                                            aVar6.f84777c.setLength(0);
                                                                            aVar6.f84775a.clear();
                                                                            int iMin = Math.min(aVar6.f84782h, aVar6.f84778d);
                                                                            while (arrayList.size() >= iMin) {
                                                                                arrayList.remove(0);
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 46:
                                                                        m31063h();
                                                                        break;
                                                                    case 47:
                                                                        this.f84764o = m31062g();
                                                                        m31063h();
                                                                        break;
                                                                }
                                                            } else {
                                                                this.f84763n.m31066b();
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                            } else {
                                                m31064i(3);
                                            }
                                        }
                                    }
                                } else {
                                    a aVar7 = this.f84763n;
                                    int[] iArr = f84751C;
                                    aVar7.m31065a((char) iArr[(b10 & 127) - 32]);
                                    if ((b11 & 224) != 0) {
                                        this.f84763n.m31065a((char) iArr[(b11 & 127) - 32]);
                                    }
                                }
                                z11 = true;
                            }
                        }
                    } else if (z12) {
                        m31063h();
                        z11 = true;
                    }
                }
            }
            i11 = -1;
        }
        if (z11) {
            i10 = this.f84766q;
            if (i10 != 1) {
            }
            this.f84764o = m31062g();
            this.f84774y = this.f84838e;
        }
    }

    @Override // p945x4.AbstractC24909c, p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: e */
    public final AbstractC24307m dequeueOutputBuffer() throws C24304j {
        AbstractC24307m abstractC24307mPollFirst;
        AbstractC24307m abstractC24307mDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (abstractC24307mDequeueOutputBuffer != null) {
            return abstractC24307mDequeueOutputBuffer;
        }
        long j10 = this.f84761l;
        if (j10 == C16311C.TIME_UNSET) {
            return null;
        }
        long j11 = this.f84774y;
        if (j11 == C16311C.TIME_UNSET || this.f84838e - j11 < j10 || (abstractC24307mPollFirst = this.f84835b.pollFirst()) == null) {
            return null;
        }
        this.f84764o = Collections.EMPTY_LIST;
        this.f84774y = C16311C.TIME_UNSET;
        C0865i c0865iMo31058c = mo31058c();
        long j12 = this.f84838e;
        abstractC24307mPollFirst.f6123b = j12;
        abstractC24307mPollFirst.f82058d = c0865iMo31058c;
        abstractC24307mPollFirst.f82059e = j12;
        return abstractC24307mPollFirst;
    }

    @Override // p945x4.AbstractC24909c
    /* JADX INFO: renamed from: f */
    public final boolean mo31061f() {
        return this.f84764o != this.f84765p;
    }

    @Override // p945x4.AbstractC24909c, p154H3.InterfaceC1888d
    public final void flush() {
        super.flush();
        this.f84764o = null;
        this.f84765p = null;
        m31064i(0);
        this.f84767r = 4;
        this.f84763n.f84782h = 4;
        m31063h();
        this.f84768s = false;
        this.f84769t = false;
        this.f84770u = (byte) 0;
        this.f84771v = (byte) 0;
        this.f84772w = 0;
        this.f84773x = true;
        this.f84774y = C16311C.TIME_UNSET;
        this.f84758i = -1;
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList m31062g() {
        ArrayList<a> arrayList = this.f84762m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            C0229a c0229aM31067c = arrayList.get(i10).m31067c(Integer.MIN_VALUE);
            arrayList2.add(c0229aM31067c);
            if (c0229aM31067c != null) {
                iMin = Math.min(iMin, c0229aM31067c.f821i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            C0229a c0229aM31067c2 = (C0229a) arrayList2.get(i11);
            if (c0229aM31067c2 != null) {
                if (c0229aM31067c2.f821i != iMin) {
                    c0229aM31067c2 = arrayList.get(i11).m31067c(iMin);
                    c0229aM31067c2.getClass();
                }
                arrayList3.add(c0229aM31067c2);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: h */
    public final void m31063h() {
        a aVar = this.f84763n;
        aVar.f84781g = this.f84766q;
        aVar.f84775a.clear();
        aVar.f84776b.clear();
        aVar.f84777c.setLength(0);
        aVar.f84778d = 15;
        aVar.f84779e = 0;
        aVar.f84780f = 0;
        ArrayList<a> arrayList = this.f84762m;
        arrayList.clear();
        arrayList.add(this.f84763n);
    }

    /* JADX INFO: renamed from: i */
    public final void m31064i(int i10) {
        int i11 = this.f84766q;
        if (i11 == i10) {
            return;
        }
        this.f84766q = i10;
        if (i10 != 3) {
            m31063h();
            if (i11 == 3 || i10 == 1 || i10 == 0) {
                this.f84764o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i12 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f84762m;
            if (i12 >= arrayList.size()) {
                return;
            }
            arrayList.get(i12).f84781g = i10;
            i12++;
        }
    }

    @Override // p945x4.AbstractC24909c, p154H3.InterfaceC1888d
    public final void release() {
    }
}
