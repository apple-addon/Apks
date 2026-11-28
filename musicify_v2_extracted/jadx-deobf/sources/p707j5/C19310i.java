package p707j5;

import bi.C10073l;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10087z;
import ci.C10359b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.C0414e;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p279N5.C3874b0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: j5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19310i {

    /* JADX INFO: renamed from: a */
    public static final String[] f61769a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: renamed from: j5.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g((Integer) ((Map.Entry) t9).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX INFO: renamed from: j5.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g((Integer) ((Map.Entry) t9).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX INFO: renamed from: a */
    public static final Set<String> m25638a(String createStatement) {
        Character ch2;
        Character ch3;
        C19981l.m26525g(createStatement, "createStatement");
        if (createStatement.length() == 0) {
            return C10087z.f36821a;
        }
        String strSubstring = createStatement.substring(C1708A.m2857N(createStatement, '(', 0, 6) + 1, C1708A.m2861R(createStatement, ')', 0, 6));
        C19981l.m26524f(strSubstring, "substring(...)");
        ArrayList arrayList = new ArrayList();
        C10073l c10073l = new C10073l();
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i11);
            int i13 = i12 + 1;
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (c10073l.isEmpty()) {
                    c10073l.addFirst(Character.valueOf(cCharAt));
                } else {
                    ch2 = (Character) c10073l.m14347q();
                    if (ch2 != null && ch2.charValue() == cCharAt) {
                        C10080s.m14409M(c10073l);
                    }
                }
            } else if (cCharAt != ',') {
                if (cCharAt != '[') {
                    if (cCharAt != ']') {
                        if (cCharAt == '`') {
                            if (c10073l.isEmpty()) {
                                c10073l.addFirst(Character.valueOf(cCharAt));
                            } else {
                                ch2 = (Character) c10073l.m14347q();
                                if (ch2 != null) {
                                    C10080s.m14409M(c10073l);
                                }
                            }
                        }
                    } else if (!c10073l.isEmpty() && (ch3 = (Character) c10073l.m14347q()) != null && ch3.charValue() == '[') {
                        C10080s.m14409M(c10073l);
                    }
                } else if (c10073l.isEmpty()) {
                    c10073l.addFirst(Character.valueOf(cCharAt));
                }
            } else if (c10073l.isEmpty()) {
                String strSubstring2 = strSubstring.substring(i10 + 1, i12);
                C19981l.m26524f(strSubstring2, "substring(...)");
                int length = strSubstring2.length() - 1;
                int i14 = 0;
                boolean z10 = false;
                while (i14 <= length) {
                    boolean z11 = C19981l.m26526h(strSubstring2.charAt(!z10 ? i14 : length), 32) <= 0;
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
        C19981l.m26524f(strSubstring3, "substring(...)");
        arrayList.add(C1708A.m2880k0(strSubstring3).toString());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            String[] strArr = f61769a;
            for (int i15 = 0; i15 < 9; i15++) {
                if (C1732w.m2973E(str, strArr[i15], false)) {
                    arrayList2.add(obj);
                    break;
                }
            }
        }
        return C10083v.m14433R0(arrayList2);
    }

    /* JADX INFO: renamed from: b */
    public static final List<C19306e> m25639b(InterfaceC21052c interfaceC21052c) {
        int iM734c = C0414e.m734c(interfaceC21052c, "id");
        int iM734c2 = C0414e.m734c(interfaceC21052c, "seq");
        int iM734c3 = C0414e.m734c(interfaceC21052c, Constants.MessagePayloadKeys.FROM);
        int iM734c4 = C0414e.m734c(interfaceC21052c, "to");
        C10359b c10359bM565i = C0354c.m565i();
        while (interfaceC21052c.mo13839H0()) {
            c10359bM565i.add(new C19306e((int) interfaceC21052c.mo13845n0(iM734c), (int) interfaceC21052c.mo13845n0(iM734c2), interfaceC21052c.mo13849y0(iM734c3), interfaceC21052c.mo13849y0(iM734c4)));
        }
        return C10083v.m14417D0(C0354c.m560d(c10359bM565i));
    }

    /* JADX INFO: renamed from: c */
    public static final C19311j.d m25640c(InterfaceC21050a interfaceC21050a, String str, boolean z10) throws Exception {
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM734c = C0414e.m734c(interfaceC21052cMo24558J0, "seqno");
            int iM734c2 = C0414e.m734c(interfaceC21052cMo24558J0, "cid");
            int iM734c3 = C0414e.m734c(interfaceC21052cMo24558J0, "name");
            int iM734c4 = C0414e.m734c(interfaceC21052cMo24558J0, "desc");
            if (iM734c != -1 && iM734c2 != -1 && iM734c3 != -1 && iM734c4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC21052cMo24558J0.mo13839H0()) {
                    if (((int) interfaceC21052cMo24558J0.mo13845n0(iM734c2)) >= 0) {
                        int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(iM734c);
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM734c3);
                        String str2 = interfaceC21052cMo24558J0.mo13845n0(iM734c4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(iMo13845n0), strMo13849y0);
                        linkedHashMap2.put(Integer.valueOf(iMo13845n0), str2);
                    }
                }
                List listM14418E0 = C10083v.m14418E0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14418E0, 10));
                Iterator it = listM14418E0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM14426M0 = C10083v.m14426M0(arrayList);
                List listM14418E1 = C10083v.m14418E0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(listM14418E1, 10));
                Iterator it2 = listM14418E1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C19311j.d dVar = new C19311j.d(str, z10, listM14426M0, C10083v.m14426M0(arrayList2));
                interfaceC21052cMo24558J0.close();
                return dVar;
            }
            interfaceC21052cMo24558J0.close();
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }
}
