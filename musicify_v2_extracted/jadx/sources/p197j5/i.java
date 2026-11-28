package p197j5;

import Bi.e;
import Gj.A;
import Gj.w;
import N5.b0;
import com.apple.android.music.library3.librarypin.o;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import p042bi.C3148l;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import p042bi.z;
import p295o5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f60198a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return o.g((Integer) ((Map.Entry) t9).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return o.g((Integer) ((Map.Entry) t9).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    public static final Set<String> a(String createStatement) {
        Character ch2;
        Character ch3;
        l.g(createStatement, "createStatement");
        if (createStatement.length() == 0) {
            return z.f36260a;
        }
        String strSubstring = createStatement.substring(A.N(createStatement, '(', 0, 6) + 1, A.R(createStatement, ')', 0, 6));
        l.f(strSubstring, "substring(...)");
        ArrayList arrayList = new ArrayList();
        C3148l c3148l = new C3148l();
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i11);
            int i13 = i12 + 1;
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (c3148l.isEmpty()) {
                    c3148l.addFirst(Character.valueOf(cCharAt));
                } else {
                    ch2 = (Character) c3148l.q();
                    if (ch2 != null && ch2.charValue() == cCharAt) {
                        s.M(c3148l);
                    }
                }
            } else if (cCharAt != ',') {
                if (cCharAt != '[') {
                    if (cCharAt != ']') {
                        if (cCharAt == '`') {
                            if (c3148l.isEmpty()) {
                                c3148l.addFirst(Character.valueOf(cCharAt));
                            } else {
                                ch2 = (Character) c3148l.q();
                                if (ch2 != null) {
                                    s.M(c3148l);
                                }
                            }
                        }
                    } else if (!c3148l.isEmpty() && (ch3 = (Character) c3148l.q()) != null && ch3.charValue() == '[') {
                        s.M(c3148l);
                    }
                } else if (c3148l.isEmpty()) {
                    c3148l.addFirst(Character.valueOf(cCharAt));
                }
            } else if (c3148l.isEmpty()) {
                String strSubstring2 = strSubstring.substring(i10 + 1, i12);
                l.f(strSubstring2, "substring(...)");
                int length = strSubstring2.length() - 1;
                int i14 = 0;
                boolean z10 = false;
                while (i14 <= length) {
                    boolean z11 = l.h(strSubstring2.charAt(!z10 ? i14 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i14++;
                    } else {
                        z10 = true;
                    }
                }
                arrayList.add(strSubstring2.subSequence(i14, length + 1).toString());
                i10 = i12;
            }
            i11++;
            i12 = i13;
        }
        String strSubstring3 = strSubstring.substring(i10 + 1);
        l.f(strSubstring3, "substring(...)");
        arrayList.add(A.k0(strSubstring3).toString());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            String[] strArr = f60198a;
            for (int i15 = 0; i15 < 9; i15++) {
                if (w.E(str, strArr[i15], false)) {
                    arrayList2.add(obj);
                    break;
                }
            }
        }
        return v.R0(arrayList2);
    }

    public static final List<e> b(c cVar) {
        int iC = e.c(cVar, "id");
        int iC2 = e.c(cVar, "seq");
        int iC3 = e.c(cVar, Constants.MessagePayloadKeys.FROM);
        int iC4 = e.c(cVar, "to");
        p064ci.b bVarI = Bd.c.i();
        while (cVar.H0()) {
            bVarI.add(new e((int) cVar.n0(iC), (int) cVar.n0(iC2), cVar.y0(iC3), cVar.y0(iC4)));
        }
        return v.D0(Bd.c.d(bVarI));
    }

    public static final j.d c(p295o5.a aVar, String str, boolean z10) throws Exception {
        c cVarJ0 = aVar.J0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iC = e.c(cVarJ0, "seqno");
            int iC2 = e.c(cVarJ0, "cid");
            int iC3 = e.c(cVarJ0, "name");
            int iC4 = e.c(cVarJ0, "desc");
            if (iC != -1 && iC2 != -1 && iC3 != -1 && iC4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (cVarJ0.H0()) {
                    if (((int) cVarJ0.n0(iC2)) >= 0) {
                        int iN0 = (int) cVarJ0.n0(iC);
                        String strY0 = cVarJ0.y0(iC3);
                        String str2 = cVarJ0.n0(iC4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(iN0), strY0);
                        linkedHashMap2.put(Integer.valueOf(iN0), str2);
                    }
                }
                List listE0 = v.E0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(p.A(listE0, 10));
                Iterator it = listE0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM0 = v.M0(arrayList);
                List listE1 = v.E0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(p.A(listE1, 10));
                Iterator it2 = listE1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                j.d dVar = new j.d(str, z10, listM0, v.M0(arrayList2));
                cVarJ0.close();
                return dVar;
            }
            cVarJ0.close();
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }
}
