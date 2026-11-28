package p430v2;

import android.text.SpannableStringBuilder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f77185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f77186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f77187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f77188e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77189a;

    /* JADX INFO: renamed from: v2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0845a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f77190e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f77191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f77192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f77194d;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f77190e[i10] = Character.getDirectionality(i10);
            }
        }

        public C0845a(CharSequence charSequence) {
            this.f77191a = charSequence;
            this.f77192b = charSequence.length();
        }

        public final byte a() {
            int i10 = this.f77193c - 1;
            CharSequence charSequence = this.f77191a;
            char cCharAt = charSequence.charAt(i10);
            this.f77194d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f77193c);
                this.f77193c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f77193c--;
            char c10 = this.f77194d;
            return c10 < 1792 ? f77190e[c10] : Character.getDirectionality(c10);
        }
    }

    static {
        c.C0847c c0847c = c.f77208c;
        f77185b = Character.toString((char) 8206);
        f77186c = Character.toString((char) 8207);
        f77187d = new a(false);
        f77188e = new a(true);
    }

    public a(boolean z10) {
        c.C0847c c0847c = c.f77206a;
        this.f77189a = z10;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0845a c0845a = new C0845a(charSequence);
        c0845a.f77193c = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = c0845a.f77193c;
            if (i13 < c0845a.f77192b && i10 == 0) {
                CharSequence charSequence2 = c0845a.f77191a;
                char cCharAt = charSequence2.charAt(i13);
                c0845a.f77194d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, c0845a.f77193c);
                    c0845a.f77193c = Character.charCount(iCodePointAt) + c0845a.f77193c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0845a.f77193c++;
                    char c10 = c0845a.f77194d;
                    directionality = c10 < 1792 ? C0845a.f77190e[c10] : Character.getDirectionality(c10);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
        }
        if (i10 != 0) {
            if (i11 == 0) {
                while (c0845a.f77193c > 0) {
                    switch (c0845a.a()) {
                        case 14:
                        case 15:
                            if (i10 == i12) {
                                return -1;
                            }
                            i12--;
                            break;
                        case 16:
                        case 17:
                            if (i10 == i12) {
                                return 1;
                            }
                            i12--;
                            break;
                        case 18:
                            i12++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i11;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0845a c0845a = new C0845a(charSequence);
        c0845a.f77193c = c0845a.f77192b;
        int i10 = 0;
        while (true) {
            int i11 = i10;
            while (c0845a.f77193c > 0) {
                byte bA = c0845a.a();
                if (bA == 0) {
                    if (i10 == 0) {
                        return -1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i10 == 0) {
                        return 1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i11 == i10) {
                                return -1;
                            }
                            i10--;
                            break;
                        case 16:
                        case 17:
                            if (i11 == i10) {
                                return 1;
                            }
                            i10--;
                            break;
                        case 18:
                            i10++;
                            break;
                        default:
                            if (i11 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        c.C0847c c0847c = c.f77208c;
        if (charSequence == null) {
            return null;
        }
        boolean zB = c0847c.b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zB2 = (zB ? c.f77207b : c.f77206a).b(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = f77186c;
        String str4 = f77185b;
        boolean z10 = this.f77189a;
        if (z10 || !(zB2 || a(charSequence) == 1)) {
            str = (!z10 || (zB2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zB != z10) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? c.f77207b : c.f77206a).b(charSequence.length(), charSequence);
        if (!z10 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
