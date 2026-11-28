package p242la;

import B3.b;
import Gj.A;
import O0.i;
import P8.a;
import Re.Q;
import V0.C2536b;
import V0.C2537c;
import V0.C2541g;
import V0.C2542h;
import V0.L;
import android.graphics.Canvas;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.X2;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.D;
import p020ai.w;
import p020ai.y;
import p104ee.j;
import p139g7.d;

/* JADX INFO: renamed from: la.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C5335f0 implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f63941b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63942a;

    public /* synthetic */ C5335f0(int i10) {
        this.f63942a = i10;
    }

    public static final boolean A(Relationship relationship) {
        String next = relationship != null ? relationship.getNext() : null;
        return !(next == null || next.length() == 0);
    }

    public static final String B(MediaEntity mediaEntity) {
        Attributes attributes;
        String seeMoreUrl = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getSeeMoreUrl();
        if (seeMoreUrl == null || A.Q(seeMoreUrl)) {
            return null;
        }
        return seeMoreUrl;
    }

    public static final boolean C(MediaEntity mediaEntity) {
        Attributes attributes;
        String text;
        l.g(mediaEntity, "<this>");
        MediaEntity mediaEntityC = c(mediaEntity);
        return (mediaEntityC == null || (attributes = mediaEntityC.getAttributes()) == null || (text = attributes.getText()) == null || !(A.Q(text) ^ true)) ? false : true;
    }

    public static float D(float f10, float f11, float f12) {
        return (f12 * f11) + ((1.0f - f12) * f10);
    }

    public static int[] E(int[] iArr, int[] elements) {
        l.g(iArr, "<this>");
        l.g(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        l.d(iArrCopyOf);
        return iArrCopyOf;
    }

    public static Object[] F(Object[] objArr, Object[] objArr2) {
        l.g(objArr, "<this>");
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
        l.d(objArrCopyOf);
        return objArrCopyOf;
    }

    public static final i G(i iVar, float f10) {
        return f10 == 0.0f ? iVar : L.c(iVar, 0.0f, 0.0f, 0.0f, f10, null, false, 524031);
    }

    public static void H(Object[] objArr, Comparator comparator) {
        l.g(objArr, "<this>");
        l.g(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void I(Object[] objArr, Comparator comparator, int i10, int i11) {
        l.g(objArr, "<this>");
        l.g(comparator, "comparator");
        Arrays.sort(objArr, i10, i11, comparator);
    }

    public static String J(X2 x10) {
        StringBuilder sb2 = new StringBuilder(x10.r());
        for (int i10 = 0; i10 < x10.r(); i10++) {
            byte bD = x10.d(i10);
            if (bD == 34) {
                sb2.append("\\\"");
            } else if (bD == 39) {
                sb2.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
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
                        if (bD < 32 || bD > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bD >>> 6) & 3) + 48));
                            sb2.append((char) (((bD >>> 3) & 7) + 48));
                            sb2.append((char) ((bD & 7) + 48));
                        } else {
                            sb2.append((char) bD);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static final C2536b b(C2541g c2541g) {
        Canvas canvas = C2537c.f23218a;
        C2536b c2536b = new C2536b();
        c2536b.f23214a = new Canvas(C2542h.a(c2541g));
        return c2536b;
    }

    public static final MediaEntity c(MediaEntity mediaEntity) {
        Relationship relationship;
        MediaEntity[] entities;
        l.g(mediaEntity, "<this>");
        Map<String, Relationship> views = mediaEntity.getViews();
        if (views != null && (relationship = views.get(Relationship.ARTIST_BIOGRAPHY_CANVAS)) != null && (entities = relationship.getEntities()) != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (l.c(attributes != null ? attributes.getKind() : null, "ARTIST_BIOGRAPHY")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    public static List d(Object[] objArr) {
        l.g(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        l.f(listAsList, "asList(...)");
        return listAsList;
    }

    public static boolean e(Object[] objArr, Object[] objArr2) {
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
                    if (!e((Object[]) obj, (Object[]) obj2)) {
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
                } else if ((obj instanceof w) && (obj2 instanceof w)) {
                    w wVar = (w) obj2;
                    byte[] bArr = ((w) obj).f29123a;
                    if (bArr == null) {
                        bArr = null;
                    }
                    byte[] bArr2 = wVar.f29123a;
                    if (!Arrays.equals(bArr, bArr2 != null ? bArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof D) && (obj2 instanceof D)) {
                    D d10 = (D) obj2;
                    short[] sArr = ((D) obj).f29094a;
                    if (sArr == null) {
                        sArr = null;
                    }
                    short[] sArr2 = d10.f29094a;
                    if (!Arrays.equals(sArr, sArr2 != null ? sArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof y) && (obj2 instanceof y)) {
                    y yVar = (y) obj2;
                    int[] iArr = ((y) obj).f29127a;
                    if (iArr == null) {
                        iArr = null;
                    }
                    int[] iArr2 = yVar.f29127a;
                    if (!Arrays.equals(iArr, iArr2 != null ? iArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof p020ai.A) && (obj2 instanceof p020ai.A)) {
                    p020ai.A a10 = (p020ai.A) obj2;
                    long[] jArr = ((p020ai.A) obj).f29089a;
                    if (jArr == null) {
                        jArr = null;
                    }
                    long[] jArr2 = a10.f29089a;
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

    public static void f(int i10, int i11, int i12, int[] iArr, int[] destination) {
        l.g(iArr, "<this>");
        l.g(destination, "destination");
        System.arraycopy(iArr, i11, destination, i10, i12 - i11);
    }

    public static void g(int i10, int i11, int i12, Object[] objArr, Object[] destination) {
        l.g(objArr, "<this>");
        l.g(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
    }

    public static void h(int i10, byte[] bArr, int i11, byte[] destination, int i12) {
        l.g(bArr, "<this>");
        l.g(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
    }

    public static void i(char[] cArr, char[] destination, int i10, int i11, int i12) {
        l.g(cArr, "<this>");
        l.g(destination, "destination");
        System.arraycopy(cArr, i11, destination, i10, i12 - i11);
    }

    public static void j(long[] jArr, long[] destination, int i10, int i11, int i12) {
        l.g(jArr, "<this>");
        l.g(destination, "destination");
        System.arraycopy(jArr, i11, destination, i10, i12 - i11);
    }

    public static /* synthetic */ void k(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        f(i10, 0, i11, iArr, iArr2);
    }

    public static /* synthetic */ void l(int i10, int i11, int i12, Object[] objArr, Object[] objArr2) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = objArr.length;
        }
        g(0, i10, i11, objArr, objArr2);
    }

    public static byte[] m(byte[] bArr, int i10, int i11) {
        l.g(bArr, "<this>");
        o(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        l.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] n(Object[] objArr, int i10, int i11) {
        l.g(objArr, "<this>");
        o(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        l.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void o(int i10, int i11) {
        if (i10 > i11) {
            throw new IndexOutOfBoundsException(b.a("toIndex (", i10, ") is greater than size (", i11, ")."));
        }
    }

    public static float p(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f12 - f10, f13 - f11);
    }

    public static float q(float f10, float f11, float f12, float f13) {
        float fP = p(f10, f11, 0.0f, 0.0f);
        float fP2 = p(f10, f11, f12, 0.0f);
        float fP3 = p(f10, f11, f12, f13);
        float fP4 = p(f10, f11, 0.0f, f13);
        if (fP > fP2 && fP > fP3 && fP > fP4) {
            return fP;
        }
        if (fP2 <= fP3 || fP2 <= fP4) {
            return fP3 > fP4 ? fP3 : fP4;
        }
        return fP2;
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final MediaEntity[] s(MediaEntity mediaEntity, p308oi.l lVar) {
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
                if (l.c((attributes == null || (display = attributes.getDisplay()) == null) ? null : display.getStyle(), "artist-featured-content-and-tracks")) {
                    break;
                }
                i10++;
            }
            if (mediaEntity2 != null && (mediaEntity3 = (MediaEntity) lVar.invoke(mediaEntity2)) != null && (relationships = mediaEntity3.getRelationships()) != null && (relationship2 = relationships.get("contents")) != null) {
                return relationship2.getEntities();
            }
        }
        return null;
    }

    public static final MediaEntity t(MediaEntity mediaEntity) {
        Relationship relationship;
        l.g(mediaEntity, "<this>");
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (!l.c(attributes != null ? attributes.getKind() : null, "TOP_SONGS")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    public static final MediaEntity u(MediaEntity mediaEntity) {
        Relationship relationship;
        l.g(mediaEntity, "<this>");
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity2 : entities) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (l.c(attributes != null ? attributes.getKind() : null, "TOP_SONGS")) {
                    return mediaEntity2;
                }
            }
        }
        return null;
    }

    public static void v(Object[] objArr, Uj.y yVar, int i10, int i11) {
        l.g(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, yVar);
    }

    public static void w(int i10, int[] iArr) {
        int length = iArr.length;
        l.g(iArr, "<this>");
        Arrays.fill(iArr, 0, length, i10);
    }

    public static void x(long[] jArr, long j10) {
        int length = jArr.length;
        l.g(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j10);
    }

    public static final a z() {
        synchronized (G.f62970a.b(a.class)) {
            try {
                if (a.f15323f == null) {
                    d dVar = a.f15321d;
                    if (dVar == null) {
                        l.m("sAppBundleInfoConnector");
                        throw null;
                    }
                    j jVar = a.f15322e;
                    if (jVar == null) {
                        l.m("sFpdiConnector");
                        throw null;
                    }
                    a.f15323f = new a(dVar, jVar);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        a aVar = a.f15323f;
        if (aVar != null) {
            return aVar;
        }
        l.m("sFootHillApiInstance");
        throw null;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f63942a) {
            case 2:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).h());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).c());
        }
    }
}
