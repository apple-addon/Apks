package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16924z1 {

    /* JADX INFO: renamed from: a */
    public static final C16924z1 f54818a = new C16924z1();

    /* JADX INFO: renamed from: a */
    public static String m20728a(AbstractC16867s6 abstractC16867s6) {
        StringBuilder sb2 = new StringBuilder(abstractC16867s6.mo20635f());
        for (int i10 = 0; i10 < abstractC16867s6.mo20635f(); i10++) {
            byte bMo20633d = abstractC16867s6.mo20633d(i10);
            if (bMo20633d == 34) {
                sb2.append("\\\"");
            } else if (bMo20633d == 39) {
                sb2.append("\\'");
            } else if (bMo20633d != 92) {
                switch (bMo20633d) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo20633d < 32 || bMo20633d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo20633d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo20633d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo20633d & 7) + 48));
                        } else {
                            sb2.append((char) bMo20633d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
