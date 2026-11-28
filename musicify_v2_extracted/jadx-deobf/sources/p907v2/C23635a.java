package p907v2;

import android.text.SpannableStringBuilder;

/* JADX INFO: renamed from: v2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23635a {

    /* JADX INFO: renamed from: b */
    public static final String f78941b;

    /* JADX INFO: renamed from: c */
    public static final String f78942c;

    /* JADX INFO: renamed from: d */
    public static final C23635a f78943d;

    /* JADX INFO: renamed from: e */
    public static final C23635a f78944e;

    /* JADX INFO: renamed from: a */
    public final boolean f78945a;

    /* JADX INFO: renamed from: v2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: e */
        public static final byte[] f78946e = new byte[1792];

        /* JADX INFO: renamed from: a */
        public final CharSequence f78947a;

        /* JADX INFO: renamed from: b */
        public final int f78948b;

        /* JADX INFO: renamed from: c */
        public int f78949c;

        /* JADX INFO: renamed from: d */
        public char f78950d;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f78946e[i10] = Character.getDirectionality(i10);
            }
        }

        public a(CharSequence charSequence) {
            this.f78947a = charSequence;
            this.f78948b = charSequence.length();
        }

        /* JADX INFO: renamed from: a */
        public final byte m29978a() {
            int i10 = this.f78949c - 1;
            CharSequence charSequence = this.f78947a;
            char cCharAt = charSequence.charAt(i10);
            this.f78950d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f78949c);
                this.f78949c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f78949c--;
            char c10 = this.f78950d;
            return c10 < 1792 ? f78946e[c10] : Character.getDirectionality(c10);
        }
    }

    static {
        C23637c.c cVar = C23637c.f78964c;
        f78941b = Character.toString((char) 8206);
        f78942c = Character.toString((char) 8207);
        f78943d = new C23635a(false);
        f78944e = new C23635a(true);
    }

    public C23635a(boolean z10) {
        C23637c.c cVar = C23637c.f78962a;
        this.f78945a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static int m29975a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f78949c = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = aVar.f78949c;
            if (i13 < aVar.f78948b && i10 == 0) {
                CharSequence charSequence2 = aVar.f78947a;
                char cCharAt = charSequence2.charAt(i13);
                aVar.f78950d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.f78949c);
                    aVar.f78949c = Character.charCount(iCodePointAt) + aVar.f78949c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.f78949c++;
                    char c10 = aVar.f78950d;
                    directionality = c10 < 1792 ? a.f78946e[c10] : Character.getDirectionality(c10);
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
                while (aVar.f78949c > 0) {
                    switch (aVar.m29978a()) {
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

    /* JADX INFO: renamed from: b */
    public static int m29976b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f78949c = aVar.f78948b;
        int i10 = 0;
        while (true) {
            int i11 = i10;
            while (aVar.f78949c > 0) {
                byte bM29978a = aVar.m29978a();
                if (bM29978a == 0) {
                    if (i10 == 0) {
                        return -1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bM29978a == 1 || bM29978a == 2) {
                    if (i10 == 0) {
                        return 1;
                    }
                    if (i11 == 0) {
                    }
                } else if (bM29978a != 9) {
                    switch (bM29978a) {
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

    /* JADX INFO: renamed from: c */
    public final SpannableStringBuilder m29977c(CharSequence charSequence) {
        String str;
        C23637c.c cVar = C23637c.f78964c;
        if (charSequence == null) {
            return null;
        }
        boolean zM29981b = cVar.m29981b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zM29981b2 = (zM29981b ? C23637c.f78963b : C23637c.f78962a).m29981b(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = f78942c;
        String str4 = f78941b;
        boolean z10 = this.f78945a;
        if (z10 || !(zM29981b2 || m29975a(charSequence) == 1)) {
            str = (!z10 || (zM29981b2 && m29975a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zM29981b != z10) {
            spannableStringBuilder.append(zM29981b ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zM29981b3 = (zM29981b ? C23637c.f78963b : C23637c.f78962a).m29981b(charSequence.length(), charSequence);
        if (!z10 && (zM29981b3 || m29976b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zM29981b3 || m29976b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
