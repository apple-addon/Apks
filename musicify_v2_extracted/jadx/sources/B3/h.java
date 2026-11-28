package B3;

import Di.s;
import Gj.A;
import Gj.w;
import J3.B;
import Ki.C1633f;
import Ki.C1634g;
import Nj.C1709l;
import O.C1759k0;
import O.D0;
import Re.Q;
import Wi.v;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.W;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Curator;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.SocialProfile;
import com.google.android.gms.internal.measurement.AbstractC4643m;
import com.google.android.gms.internal.measurement.C4646m2;
import com.google.android.gms.internal.measurement.C4684s;
import com.google.android.gms.internal.measurement.C4735z1;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4636l;
import com.google.android.gms.internal.measurement.InterfaceC4671q;
import com.google.android.gms.internal.measurement.L4;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.D;
import p042bi.x;
import p506z0.InterfaceC6988n;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Qd.a, Q {
    public static final void c(v vVar, p112f1.c cVar, D0 d10, p112f1.b bVar, C1759k0 c1759k0, long j10) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j11;
        c1759k0.getClass();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.f57478c >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cVar.f57478c & 4294967295L));
        boolean z10 = cVar.f57479d;
        boolean z11 = cVar.f57483h;
        boolean z12 = !z11 && z10;
        ArrayList arrayList = c1759k0.f14071b;
        if (z12) {
            c1759k0.f14070a = 0;
            arrayList.clear();
        }
        if (!d(cVar) && (z11 || !z10)) {
            if (arrayList.size() == 3) {
                int i10 = c1759k0.f14070a;
                c1759k0.f14070a = i10 + 1;
                arrayList.set(i10, cVar);
            } else {
                arrayList.add(cVar);
            }
            if (c1759k0.f14070a == 3) {
                c1759k0.f14070a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((p112f1.c) arrayList.get(i11)).f57478c >> 32))));
            }
            fIntBitsToFloat2 = (float) p042bi.v.R(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((p112f1.c) arrayList.get(i12)).f57478c & 4294967295L))));
            }
            fIntBitsToFloat3 = (float) p042bi.v.R(arrayList3);
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (d10 != null) {
            int i13 = bVar.f57475a;
            if (i13 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
            } else if (i13 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
            }
            if (d10 == D0.Horizontal) {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j11 = jFloatToRawIntBits3 << 32;
            } else {
                long jFloatToRawIntBits4 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j11 = jFloatToRawIntBits4 << 32;
            }
            jFloatToRawIntBits2 = j11 | (jFloatToRawIntBits & 4294967295L);
        }
        ((p193j1.b) vVar.f25150c).a(cVar.f57477b, U0.c.f(jFloatToRawIntBits2, j10));
    }

    public static final boolean d(p112f1.c cVar) {
        return cVar.f57483h && !cVar.f57479d;
    }

    public static final void e(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, Object obj, int i10, int i11) {
        for (Object obj2 : spannableStringBuilder.getSpans(i10, i11, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i10 && spannableStringBuilder.getSpanEnd(obj2) == i11 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i10, i11, 33);
    }

    public static final Object g(m mVar, p150gi.c cVar) {
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        mVar.b(new s(c1709l, 2));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static final List h(ArrayList arrayList) {
        l.g(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return x.f36258a;
        }
        if (size == 1) {
            return Bd.c.l(p042bi.v.b0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static BaseContentItem i(CollectionItemView collectionItemView) {
        String artistId;
        long artistPersistentId;
        String artistName;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        if (collectionItemView.getContentType() != 1 && collectionItemView.getContentType() != 2 && collectionItemView.getContentType() != 42 && collectionItemView.getContentType() != 14 && collectionItemView.getContentType() != 30) {
            if (collectionItemView.getContentType() == 3) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                artistId = albumCollectionItem.getArtistId();
                artistName = albumCollectionItem.getArtistName();
                artistPersistentId = albumCollectionItem.getArtistPersistentId();
            } else if (collectionItemView.getContentType() == 4) {
                PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
                artistId = playlistCollectionItem.getArtistId();
                artistName = playlistCollectionItem.getWorkArtistName();
                artistPersistentId = playlistCollectionItem.getArtistPersistentId();
                if (artistId == null && artistPersistentId == 0) {
                    artistId = playlistCollectionItem.getCuratorId();
                    String curatorUrl = playlistCollectionItem.getCuratorUrl();
                    String curatorName = playlistCollectionItem.getCuratorName();
                    String playlistCuratorType = playlistCollectionItem.getPlaylistCuratorType();
                    if (artistId != null && PlaylistCollectionItem.EXTERNAL.equals(playlistCuratorType)) {
                        Curator curator = new Curator();
                        curator.setId(artistId);
                        curator.setUrl(curatorUrl);
                        curator.setTitle(curatorName);
                        return curator;
                    }
                    if (artistId != null && PlaylistCollectionItem.EDITORIAL.equals(playlistCuratorType)) {
                        Editor editor = new Editor();
                        editor.setId(artistId);
                        editor.setUrl(curatorUrl);
                        editor.setTitle(curatorName);
                        return editor;
                    }
                    artistName = curatorName;
                }
                if (artistId == null && artistPersistentId == 0) {
                    SocialProfile socialProfile = new SocialProfile();
                    String socialProfileId = playlistCollectionItem.getSocialProfileId();
                    String curatorName2 = playlistCollectionItem.getCuratorName();
                    socialProfile.setId(socialProfileId);
                    socialProfile.setTitle(curatorName2);
                    if (socialProfileId != null || artistPersistentId != 0) {
                        return socialProfile;
                    }
                }
            } else {
                artistId = null;
                artistName = null;
                artistPersistentId = 0;
            }
            if (artistId == null) {
            }
            artistCollectionItem.setId(artistId);
            artistCollectionItem.setPersistentId(artistPersistentId);
            artistCollectionItem.setArtistName(artistName);
            return artistCollectionItem;
        }
        BasePlaybackItem basePlaybackItem = (BasePlaybackItem) collectionItemView;
        if (basePlaybackItem.getPlaybackEndpointType() != 2) {
            artistId = basePlaybackItem.getArtistId();
            artistPersistentId = basePlaybackItem.getArtistPersistentId();
            artistName = basePlaybackItem.getArtistName();
            if (artistId == null || artistPersistentId != 0) {
                artistCollectionItem.setId(artistId);
                artistCollectionItem.setPersistentId(artistPersistentId);
                artistCollectionItem.setArtistName(artistName);
                return artistCollectionItem;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    public static final C1634g j(Annotation[] annotationArr, p087dj.c fqName) {
        l.g(annotationArr, "<this>");
        l.g(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (l.c(C1633f.a(p287ni.a.h(p287ni.a.f(annotation))).a(), fqName)) {
                if (annotation != null) {
                    return new C1634g(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C1634g(annotation);
        }
        return null;
    }

    public static final ArrayList k(Annotation[] annotationArr) {
        l.g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C1634g(annotation));
        }
        return arrayList;
    }

    public static final String l(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a);
        return ((Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getString(i10);
    }

    public static final boolean m(InterfaceC6988n interfaceC6988n) {
        return (((Configuration) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29971a)).uiMode & 48) == 32;
    }

    public static final void n(String key) {
        l.g(key, "key");
        throw new IllegalArgumentException(F9.j.c("No valid saved state was found for the key '", key, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static final long o(p112f1.c cVar, D0 d10, p112f1.b bVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j10;
        if (d10 == null) {
            return cVar.f57478c;
        }
        int i10 = bVar.f57475a;
        if (i10 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.f57478c >> 32));
        } else {
            if (i10 != 2) {
                return cVar.f57478c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.f57478c & 4294967295L));
        }
        if (d10 == D0.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j10 = jFloatToRawIntBits3 << 32;
        }
        return j10 | (4294967295L & jFloatToRawIntBits);
    }

    public static final long p(p112f1.c cVar, D0 d10, p112f1.b bVar) {
        float fIntBitsToFloat;
        long j10 = cVar.f57482g;
        if (d10 == null) {
            return j10;
        }
        int i10 = bVar.f57475a;
        if (i10 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        } else {
            if (i10 != 2) {
                return j10;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        if (d10 == D0.Horizontal) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public static p087dj.f q(p087dj.f fVar, String str, String str2, int i10) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z10 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if (!fVar.f56906b) {
            String strG = fVar.g();
            if (w.E(strG, str, false) && strG.length() != str.length() && ('a' > (cCharAt = strG.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return p087dj.f.o(str2.concat(A.V(strG, str)));
                }
                if (!z10) {
                    return fVar;
                }
                String strV = A.V(strG, str);
                if (strV.length() != 0 && Bj.a.j(0, strV)) {
                    if (strV.length() != 1 && Bj.a.j(1, strV)) {
                        Iterator<Integer> it = A.J(strV).iterator();
                        do {
                            if (!((p425ui.e) it).f76981c) {
                                next = null;
                                break;
                            }
                            next = ((D) it).next();
                        } while (Bj.a.j(((Number) next).intValue(), strV));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strV.substring(0, iIntValue);
                            l.f(strSubstring, "substring(...)");
                            String strO = Bj.a.o(strSubstring);
                            String strSubstring2 = strV.substring(iIntValue);
                            l.f(strSubstring2, "substring(...)");
                            strV = strO.concat(strSubstring2);
                        } else {
                            strV = Bj.a.o(strV);
                        }
                    } else if (strV.length() != 0 && 'A' <= (cCharAt2 = strV.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strV.substring(1);
                        l.f(strSubstring3, "substring(...)");
                        strV = lowerCase + strSubstring3;
                    }
                }
                if (p087dj.f.p(strV)) {
                    return p087dj.f.o(strV);
                }
            }
        }
        return null;
    }

    public static InterfaceC4671q r(InterfaceC4636l interfaceC4636l, C4684s c4684s, C4646m2 c4646m2, ArrayList arrayList) {
        String str = c4684s.f53873a;
        if (interfaceC4636l.q(str)) {
            InterfaceC4671q interfaceC4671qN = interfaceC4636l.n(str);
            if (interfaceC4671qN instanceof AbstractC4643m) {
                return ((AbstractC4643m) interfaceC4671qN).a(c4646m2, arrayList);
            }
            throw new IllegalArgumentException(A.c.d(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(A.b.e("Object has no function ", str));
        }
        C4735z1.e(1, "hasOwnProperty", arrayList);
        return interfaceC4636l.q(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e()) ? InterfaceC4671q.f53845C : InterfaceC4671q.f53846D;
    }

    public static Object s(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalStateException(B.a(A6.m.b("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
    }

    public static void t(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    @Override // Re.Q
    public Object a() {
        return ((L4) I4.f53457b.get()).I();
    }

    @Override // Qd.a
    public long b() {
        return System.currentTimeMillis();
    }
}
