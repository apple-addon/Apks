package la;

import ai.C8518A;
import ai.C8521D;
import ai.C8546w;
import ai.C8548y;
import android.graphics.Canvas;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.AbstractC17093X2;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import ee.C18289j;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p025B3.C0230b;
import p149Gj.C1708A;
import p294O0.InterfaceC4280i;
import p323P8.C4588a;
import p371Re.InterfaceC5193Q;
import p436Uj.C6898y;
import p438V0.C6966L;
import p438V0.C6982b;
import p438V0.C6984c;
import p438V0.C6992g;
import p438V0.C6994h;
import p655g7.C18686d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: la.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C20236f0 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f65576b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65577a;

    public /* synthetic */ C20236f0(int i10) {
        this.f65577a = i10;
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m26710A(Relationship relationship) {
        String next = relationship != null ? relationship.getNext() : null;
        return !(next == null || next.length() == 0);
    }

    /* JADX INFO: renamed from: B */
    public static final String m26711B(MediaEntity mediaEntity) {
        Attributes attributes;
        String seeMoreUrl = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getSeeMoreUrl();
        if (seeMoreUrl == null || C1708A.m2860Q(seeMoreUrl)) {
            return null;
        }
        return seeMoreUrl;
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m26712C(MediaEntity mediaEntity) {
        Attributes attributes;
        String text;
        C19981l.m26525g(mediaEntity, "<this>");
        MediaEntity mediaEntityM26721c = m26721c(mediaEntity);
        return (mediaEntityM26721c == null || (attributes = mediaEntityM26721c.getAttributes()) == null || (text = attributes.getText()) == null || !(C1708A.m2860Q(text) ^ true)) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public static float m26713D(float f10, float f11, float f12) {
        return (f12 * f11) + ((1.0f - f12) * f10);
    }

    /* JADX INFO: renamed from: E */
    public static int[] m26714E(int[] iArr, int[] elements) {
        C19981l.m26525g(iArr, "<this>");
        C19981l.m26525g(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        C19981l.m26522d(iArrCopyOf);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: F */
    public static Object[] m26715F(Object[] objArr, Object[] objArr2) {
        C19981l.m26525g(objArr, "<this>");
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
        C19981l.m26522d(objArrCopyOf);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: G */
    public static final InterfaceC4280i m26716G(InterfaceC4280i interfaceC4280i, float f10) {
        return f10 == 0.0f ? interfaceC4280i : C6966L.m9338c(interfaceC4280i, 0.0f, 0.0f, 0.0f, f10, null, false, 524031);
    }

    /* JADX INFO: renamed from: H */
    public static void m26717H(Object[] objArr, Comparator comparator) {
        C19981l.m26525g(objArr, "<this>");
        C19981l.m26525g(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m26718I(Object[] objArr, Comparator comparator, int i10, int i11) {
        C19981l.m26525g(objArr, "<this>");
        C19981l.m26525g(comparator, "comparator");
        Arrays.sort(objArr, i10, i11, comparator);
    }

    /* JADX INFO: renamed from: J */
    public static String m26719J(AbstractC17093X2 abstractC17093X2) {
        StringBuilder sb2 = new StringBuilder(abstractC17093X2.mo21383r());
        for (int i10 = 0; i10 < abstractC17093X2.mo21383r(); i10++) {
            byte bMo21379d = abstractC17093X2.mo21379d(i10);
            if (bMo21379d == 34) {
                sb2.append("\\\"");
            } else if (bMo21379d == 39) {
                sb2.append("\\'");
            } else if (bMo21379d != 92) {
                switch (bMo21379d) {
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
                        if (bMo21379d < 32 || bMo21379d > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo21379d >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo21379d >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo21379d & 7) + 48));
                        } else {
                            sb2.append((char) bMo21379d);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final C6982b m26720b(C6992g c6992g) {
        Canvas canvas = C6984c.f23518a;
        C6982b c6982b = new C6982b();
        c6982b.f23514a = new Canvas(C6994h.m9432a(c6992g));
        return c6982b;
    }

    /* JADX INFO: renamed from: c */
    public static final MediaEntity m26721c(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        C19981l.m26525g(mediaEntity, "<this>");
        Map<String, Relationship> views = mediaEntity.getViews();
        if (views != null && (relationship = views.get(Relationship.ARTIST_BIOGRAPHY_CANVAS)) != null && (entities = relationship.getEntities()) != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (C19981l.m26521c(attributes != null ? attributes.getKind() : null, "ARTIST_BIOGRAPHY")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static List m26722d(Object[] objArr) {
        C19981l.m26525g(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        C19981l.m26524f(listAsList, "asList(...)");
        return listAsList;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m26723e(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            Object obj2 = objArr2[i10];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!m26723e((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof C8546w) && (obj2 instanceof C8546w)) {
                    C8546w c8546w = (C8546w) obj2;
                    byte[] bArr = ((C8546w) obj).f29537a;
                    if (bArr == null) {
                        bArr = null;
                    }
                    byte[] bArr2 = c8546w.f29537a;
                    if (!Arrays.equals(bArr, bArr2 != null ? bArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof C8521D) && (obj2 instanceof C8521D)) {
                    C8521D c8521d = (C8521D) obj2;
                    short[] sArr = ((C8521D) obj).f29508a;
                    if (sArr == null) {
                        sArr = null;
                    }
                    short[] sArr2 = c8521d.f29508a;
                    if (!Arrays.equals(sArr, sArr2 != null ? sArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof C8548y) && (obj2 instanceof C8548y)) {
                    C8548y c8548y = (C8548y) obj2;
                    int[] iArr = ((C8548y) obj).f29541a;
                    if (iArr == null) {
                        iArr = null;
                    }
                    int[] iArr2 = c8548y.f29541a;
                    if (!Arrays.equals(iArr, iArr2 != null ? iArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof C8518A) && (obj2 instanceof C8518A)) {
                    C8518A c8518a = (C8518A) obj2;
                    long[] jArr = ((C8518A) obj).f29503a;
                    if (jArr == null) {
                        jArr = null;
                    }
                    long[] jArr2 = c8518a.f29503a;
                    if (!Arrays.equals(jArr, jArr2 != null ? jArr2 : null)) {
                        return false;
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static void m26724f(int i10, int i11, int i12, int[] iArr, int[] destination) {
        C19981l.m26525g(iArr, "<this>");
        C19981l.m26525g(destination, "destination");
        System.arraycopy(iArr, i11, destination, i10, i12 - i11);
    }

    /* JADX INFO: renamed from: g */
    public static void m26725g(int i10, int i11, int i12, Object[] objArr, Object[] destination) {
        C19981l.m26525g(objArr, "<this>");
        C19981l.m26525g(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
    }

    /* JADX INFO: renamed from: h */
    public static void m26726h(int i10, byte[] bArr, int i11, byte[] destination, int i12) {
        C19981l.m26525g(bArr, "<this>");
        C19981l.m26525g(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
    }

    /* JADX INFO: renamed from: i */
    public static void m26727i(char[] cArr, char[] destination, int i10, int i11, int i12) {
        C19981l.m26525g(cArr, "<this>");
        C19981l.m26525g(destination, "destination");
        System.arraycopy(cArr, i11, destination, i10, i12 - i11);
    }

    /* JADX INFO: renamed from: j */
    public static void m26728j(long[] jArr, long[] destination, int i10, int i11, int i12) {
        C19981l.m26525g(jArr, "<this>");
        C19981l.m26525g(destination, "destination");
        System.arraycopy(jArr, i11, destination, i10, i12 - i11);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m26729k(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        m26724f(i10, 0, i11, iArr, iArr2);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m26730l(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = objArr.length;
        }
        m26725g(0, i10, i11, objArr, objArr2);
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m26731m(byte[] bArr, int i10, int i11) {
        C19981l.m26525g(bArr, "<this>");
        m26733o(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        C19981l.m26524f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: n */
    public static Object[] m26732n(Object[] objArr, int i10, int i11) {
        C19981l.m26525g(objArr, "<this>");
        m26733o(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        C19981l.m26524f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: o */
    public static final void m26733o(int i10, int i11) {
        if (i10 > i11) {
            throw new IndexOutOfBoundsException(C0230b.m479a("toIndex (", i10, ") is greater than size (", i11, ")."));
        }
    }

    /* JADX INFO: renamed from: p */
    public static float m26734p(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f12 - f10, f13 - f11);
    }

    /* JADX INFO: renamed from: q */
    public static float m26735q(float f10, float f11, float f12, float f13) {
        float fM26734p = m26734p(f10, f11, 0.0f, 0.0f);
        float fM26734p2 = m26734p(f10, f11, f12, 0.0f);
        float fM26734p3 = m26734p(f10, f11, f12, f13);
        float fM26734p4 = m26734p(f10, f11, 0.0f, f13);
        if (fM26734p > fM26734p2 && fM26734p > fM26734p3 && fM26734p > fM26734p4) {
            return fM26734p;
        }
        if (fM26734p2 <= fM26734p3 || fM26734p2 <= fM26734p4) {
            return fM26734p3 > fM26734p4 ? fM26734p3 : fM26734p4;
        }
        return fM26734p2;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m26736r(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public static final MediaEntity[] m26737s(MediaEntity mediaEntity, InterfaceC21233l interfaceC21233l) {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        MediaEntity mediaEntity3;
        Map<String, Relationship> relationships;
        Relationship relationship2;
        Display display;
        Map<String, Relationship> views = mediaEntity.getViews();
        if (views != null && (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
            int length = entities.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    mediaEntity2 = null;
                    break;
                }
                mediaEntity2 = entities[i10];
                Attributes attributes = mediaEntity2.getAttributes();
                if (C19981l.m26521c((attributes == null || (display = attributes.getDisplay()) == null) ? null : display.getStyle(), "artist-featured-content-and-tracks")) {
                    break;
                }
                i10++;
            }
            if (mediaEntity2 != null && (mediaEntity3 = (MediaEntity) interfaceC21233l.invoke(mediaEntity2)) != null && (relationships = mediaEntity3.getRelationships()) != null && (relationship2 = relationships.get("contents")) != null) {
                return relationship2.getEntities();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static final MediaEntity m26738t(MediaEntity mediaEntity) {
        Relationship relationship;
        C19981l.m26525g(mediaEntity, "<this>");
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (!C19981l.m26521c(attributes != null ? attributes.getKind() : null, "TOP_SONGS")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final MediaEntity m26739u(MediaEntity mediaEntity) {
        Relationship relationship;
        C19981l.m26525g(mediaEntity, "<this>");
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (C19981l.m26521c(attributes != null ? attributes.getKind() : null, "TOP_SONGS")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static void m26740v(Object[] objArr, C6898y c6898y, int i10, int i11) {
        C19981l.m26525g(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, c6898y);
    }

    /* JADX INFO: renamed from: w */
    public static void m26741w(int i10, int[] iArr) {
        int length = iArr.length;
        C19981l.m26525g(iArr, "<this>");
        Arrays.fill(iArr, 0, length, i10);
    }

    /* JADX INFO: renamed from: x */
    public static void m26742x(long[] jArr, long j10) {
        int length = jArr.length;
        C19981l.m26525g(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j10);
    }

    /* JADX INFO: renamed from: z */
    public static final C4588a m26744z() {
        synchronized (C19965G.f64588a.mo26494b(C4588a.class)) {
            try {
                if (C4588a.f15512f == null) {
                    C18686d c18686d = C4588a.f15510d;
                    if (c18686d == null) {
                        C19981l.m26531m("sAppBundleInfoConnector");
                        throw null;
                    }
                    C18289j c18289j = C4588a.f15511e;
                    if (c18289j == null) {
                        C19981l.m26531m("sFpdiConnector");
                        throw null;
                    }
                    C4588a.f15512f = new C4588a(c18686d, c18289j);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4588a c4588a = C4588a.f15512f;
        if (c4588a != null) {
            return c4588a;
        }
        C19981l.m26531m("sFootHillApiInstance");
        throw null;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f65577a) {
            case 2:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21739h());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20917c());
        }
    }
}
