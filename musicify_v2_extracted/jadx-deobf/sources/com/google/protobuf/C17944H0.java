package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17944H0 {

    /* JADX INFO: renamed from: com.google.protobuf.H0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17989h f57180a;

        public a(AbstractC17989h abstractC17989h) {
            this.f57180a = abstractC17989h;
        }

        @Override // com.google.protobuf.C17944H0.b
        /* JADX INFO: renamed from: a */
        public final byte mo23243a(int i10) {
            return this.f57180a.mo23441d(i10);
        }

        @Override // com.google.protobuf.C17944H0.b
        public final int size() {
            return this.f57180a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.H0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo23243a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    public static String m23241a(AbstractC17989h abstractC17989h) {
        return m23242b(new a(abstractC17989h));
    }

    /* JADX INFO: renamed from: b */
    public static String m23242b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo23243a = bVar.mo23243a(i10);
            if (bMo23243a == 34) {
                sb2.append("\\\"");
            } else if (bMo23243a == 39) {
                sb2.append("\\'");
            } else if (bMo23243a != 92) {
                switch (bMo23243a) {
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
                        if (bMo23243a < 32 || bMo23243a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo23243a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo23243a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo23243a & 7) + 48));
                        } else {
                            sb2.append((char) bMo23243a);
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
