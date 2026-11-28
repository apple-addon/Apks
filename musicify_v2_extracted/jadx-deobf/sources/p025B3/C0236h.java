package p025B3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.AbstractC10052D;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Curator;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.SocialProfile;
import com.google.android.gms.internal.measurement.AbstractC17201m;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17204m2;
import com.google.android.gms.internal.measurement.C17243s;
import com.google.android.gms.internal.measurement.C17294z1;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17194l;
import com.google.android.gms.internal.measurement.InterfaceC17229q;
import dj.C18164c;
import dj.C18167f;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p000A.C0002c;
import p006A6.C0087m;
import p035Bd.C0354c;
import p041Bj.C0433a;
import p084Di.C0896s;
import p1000zh.AbstractC25927m;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2446B;
import p231Ki.C3361f;
import p231Ki.C3362g;
import p292Nj.C4111l;
import p293O.C4225k0;
import p293O.EnumC4150D0;
import p349Qd.InterfaceC4786a;
import p371Re.InterfaceC5193Q;
import p419U0.C6543c;
import p476Wi.C7508v;
import p630f1.C18355b;
import p630f1.C18356c;
import p703j1.C19259b;
import p902ui.C23534e;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: B3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0236h implements InterfaceC4786a, InterfaceC5193Q {
    /* JADX INFO: renamed from: c */
    public static final void m482c(C7508v c7508v, C18356c c18356c, EnumC4150D0 enumC4150D0, C18355b c18355b, C4225k0 c4225k0, long j10) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j11;
        c4225k0.getClass();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c18356c.f58999c >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (c18356c.f58999c & 4294967295L));
        boolean z10 = c18356c.f59000d;
        boolean z11 = c18356c.f59004h;
        boolean z12 = !z11 && z10;
        ArrayList arrayList = c4225k0.f14249b;
        if (z12) {
            c4225k0.f14248a = 0;
            arrayList.clear();
        }
        if (!m483d(c18356c) && (z11 || !z10)) {
            if (arrayList.size() == 3) {
                int i10 = c4225k0.f14248a;
                c4225k0.f14248a = i10 + 1;
                arrayList.set(i10, c18356c);
            } else {
                arrayList.add(c18356c);
            }
            if (c4225k0.f14248a == 3) {
                c4225k0.f14248a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((C18356c) arrayList.get(i11)).f58999c >> 32))));
            }
            fIntBitsToFloat2 = (float) C10083v.m14432R(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((C18356c) arrayList.get(i12)).f58999c & 4294967295L))));
            }
            fIntBitsToFloat3 = (float) C10083v.m14432R(arrayList3);
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (enumC4150D0 != null) {
            int i13 = c18355b.f58996a;
            if (i13 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
            } else if (i13 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
            }
            if (enumC4150D0 == EnumC4150D0.Horizontal) {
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
        ((C19259b) c7508v.f25487c).m25612a(c18356c.f58998b, C6543c.m8816f(jFloatToRawIntBits2, j10));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m483d(C18356c c18356c) {
        return c18356c.f59004h && !c18356c.f59000d;
    }

    /* JADX INFO: renamed from: e */
    public static final void m484e(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m485f(SpannableStringBuilder spannableStringBuilder, Object obj, int i10, int i11) {
        for (Object obj2 : spannableStringBuilder.getSpans(i10, i11, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i10 && spannableStringBuilder.getSpanEnd(obj2) == i11 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i10, i11, 33);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m486g(AbstractC25927m abstractC25927m, AbstractC18775c abstractC18775c) {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        abstractC25927m.mo32290b(new C0896s(c4111l, 2));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: h */
    public static final List m487h(ArrayList arrayList) {
        C19981l.m26525g(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return C10085x.f36819a;
        }
        if (size == 1) {
            return C0354c.m568l(C10083v.m14446b0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static BaseContentItem m488i(CollectionItemView collectionItemView) {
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
    /* JADX INFO: renamed from: j */
    public static final C3362g m489j(Annotation[] annotationArr, C18164c fqName) {
        C19981l.m26525g(annotationArr, "<this>");
        C19981l.m26525g(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (C19981l.m26521c(C3361f.m5235a(C20883a.m27451h(C20883a.m27449f(annotation))).m24160a(), fqName)) {
                if (annotation != null) {
                    return new C3362g(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C3362g(annotation);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final ArrayList m490k(Annotation[] annotationArr) {
        C19981l.m26525g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C3362g(annotation));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static final String m491l(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
        return ((Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getString(i10);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m492m(InterfaceC25604n interfaceC25604n) {
        return (((Configuration) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: n */
    public static final void m493n(String key) {
        C19981l.m26525g(key, "key");
        throw new IllegalArgumentException(C1364j.m2297c("No valid saved state was found for the key '", key, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    /* JADX INFO: renamed from: o */
    public static final long m494o(C18356c c18356c, EnumC4150D0 enumC4150D0, C18355b c18355b) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j10;
        if (enumC4150D0 == null) {
            return c18356c.f58999c;
        }
        int i10 = c18355b.f58996a;
        if (i10 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (c18356c.f58999c >> 32));
        } else {
            if (i10 != 2) {
                return c18356c.f58999c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (c18356c.f58999c & 4294967295L));
        }
        if (enumC4150D0 == EnumC4150D0.Horizontal) {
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

    /* JADX INFO: renamed from: p */
    public static final long m495p(C18356c c18356c, EnumC4150D0 enumC4150D0, C18355b c18355b) {
        float fIntBitsToFloat;
        long j10 = c18356c.f59003g;
        if (enumC4150D0 == null) {
            return j10;
        }
        int i10 = c18355b.f58996a;
        if (i10 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        } else {
            if (i10 != 2) {
                return j10;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        if (enumC4150D0 == EnumC4150D0.Horizontal) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX INFO: renamed from: q */
    public static C18167f m496q(C18167f c18167f, String str, String str2, int i10) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z10 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if (!c18167f.f58415b) {
            String strM24186g = c18167f.m24186g();
            if (C1732w.m2973E(strM24186g, str, false) && strM24186g.length() != str.length() && ('a' > (cCharAt = strM24186g.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return C18167f.m24182o(str2.concat(C1708A.m2865V(strM24186g, str)));
                }
                if (!z10) {
                    return c18167f;
                }
                String strM2865V = C1708A.m2865V(strM24186g, str);
                if (strM2865V.length() != 0 && C0433a.m814j(0, strM2865V)) {
                    if (strM2865V.length() != 1 && C0433a.m814j(1, strM2865V)) {
                        Iterator<Integer> it = C1708A.m2853J(strM2865V).iterator();
                        do {
                            if (!((C23534e) it).f78737c) {
                                next = null;
                                break;
                            }
                            next = ((AbstractC10052D) it).next();
                        } while (C0433a.m814j(((Number) next).intValue(), strM2865V));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strM2865V.substring(0, iIntValue);
                            C19981l.m26524f(strSubstring, "substring(...)");
                            String strM819o = C0433a.m819o(strSubstring);
                            String strSubstring2 = strM2865V.substring(iIntValue);
                            C19981l.m26524f(strSubstring2, "substring(...)");
                            strM2865V = strM819o.concat(strSubstring2);
                        } else {
                            strM2865V = C0433a.m819o(strM2865V);
                        }
                    } else if (strM2865V.length() != 0 && 'A' <= (cCharAt2 = strM2865V.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strM2865V.substring(1);
                        C19981l.m26524f(strSubstring3, "substring(...)");
                        strM2865V = lowerCase + strSubstring3;
                    }
                }
                if (C18167f.m24183p(strM2865V)) {
                    return C18167f.m24182o(strM2865V);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static InterfaceC17229q m497r(InterfaceC17194l interfaceC17194l, C17243s c17243s, C17204m2 c17204m2, ArrayList arrayList) {
        String str = c17243s.f55318a;
        if (interfaceC17194l.mo21460q(str)) {
            InterfaceC17229q interfaceC17229qMo21459n = interfaceC17194l.mo21459n(str);
            if (interfaceC17229qMo21459n instanceof AbstractC17201m) {
                return ((AbstractC17201m) interfaceC17229qMo21459n).mo21220a(c17204m2, arrayList);
            }
            throw new IllegalArgumentException(C0002c.m10d(str, " is not a function"));
        }
        if (!"hasOwnProperty".equals(str)) {
            throw new IllegalArgumentException(C0001b.m5e("Object has no function ", str));
        }
        C17294z1.m21759e(1, "hasOwnProperty", arrayList);
        return interfaceC17194l.mo21460q(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e()) ? InterfaceC17229q.f55289C : InterfaceC17229q.f55290D;
    }

    /* JADX INFO: renamed from: s */
    public static Object m498s(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalStateException(C2446B.m3847a(C0087m.m226b("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
    }

    /* JADX INFO: renamed from: t */
    public static void m499t(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20895I();
    }

    @Override // p349Qd.InterfaceC4786a
    /* JADX INFO: renamed from: b */
    public long mo501b() {
        return System.currentTimeMillis();
    }
}
