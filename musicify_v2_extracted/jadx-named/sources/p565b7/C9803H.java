package p565b7;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p1000zh.AbstractC25927m;
import p149Gj.C1732w;
import p259M6.C3651d;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p911v6.C23670a;
import p929w9.InterfaceC24474a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: b7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9803H {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f35686c = 0;

    /* JADX INFO: renamed from: a */
    public final MediaPlaybackService f35687a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24474a f35688b;

    public C9803H(MediaPlaybackService mediaPlaybackService, InterfaceC24474a mediaApi) {
        C19981l.m26525g(mediaApi, "mediaApi");
        this.f35687a = mediaPlaybackService;
        this.f35688b = mediaApi;
    }

    /* JADX INFO: renamed from: a */
    public static String m14129a(String str, List ids) {
        C19981l.m26525g(ids, "ids");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("/");
        }
        sb2.append(str);
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static Uri m14130b(int i10, int i11, String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String string = Integer.toString(i10);
        C19981l.m26524f(string, "toString(...)");
        String strM2970B = C1732w.m2970B(str, "{w}", string);
        String string2 = Integer.toString(i11);
        C19981l.m26524f(string2, "toString(...)");
        return Uri.parse(C1732w.m2970B(C1732w.m2970B(C1732w.m2970B(strM2970B, "{h}", string2), "{c}", "cc"), "{f}", "jpg"));
    }

    /* JADX INFO: renamed from: e */
    public static C25744w m14131e(Bundle bundle, List idParts, String str, String str2, int i10, int i11, int i12, String str3) {
        Uri uri;
        C19981l.m26525g(idParts, "idParts");
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", i11);
        bundle2.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", i10);
        if (i12 != 0) {
            uri = Uri.parse("android.resource://com.apple.android.music/" + i12);
        } else {
            uri = str3 != null ? Uri.parse(str3) : null;
        }
        C25746y.a aVar = new C25746y.a();
        aVar.f89146a = str2;
        aVar.f89143H = 20;
        aVar.f89163r = Boolean.TRUE;
        aVar.f89164s = Boolean.FALSE;
        aVar.f89159n = uri;
        aVar.f89144I = bundle2;
        C25746y c25746y = new C25746y(aVar);
        C25744w.c.a aVar2 = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        return new C25744w(m14129a(str, idParts), new C25744w.d(aVar2), null, new C25744w.f(new C25744w.f.a()), c25746y, C25744w.h.f89030d);
    }

    /* JADX INFO: renamed from: f */
    public static C25744w m14132f(C9803H c9803h, List idParts, String id2, String str, Integer num, int i10) {
        Uri uri = null;
        if ((i10 & 64) != 0) {
            num = null;
        }
        c9803h.getClass();
        C19981l.m26525g(idParts, "idParts");
        C19981l.m26525g(id2, "id");
        Bundle bundle = new Bundle(4);
        bundle.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", "");
        bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", 2);
        bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", 2);
        bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
        if (num != null && num.intValue() != 0) {
            uri = Uri.parse("android.resource://com.apple.android.music/drawable/" + c9803h.f35687a.getResources().getResourceEntryName(num.intValue()));
        }
        C25746y.a aVar = new C25746y.a();
        aVar.f89146a = str;
        aVar.f89164s = Boolean.TRUE;
        aVar.f89163r = Boolean.FALSE;
        aVar.f89159n = uri;
        aVar.f89144I = bundle;
        C25746y c25746y = new C25746y(aVar);
        C25744w.c.a aVar2 = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        return new C25744w(m14129a(id2, idParts), new C25744w.d(aVar2), null, new C25744w.f(new C25744w.f.a()), c25746y, C25744w.h.f89030d);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[PHI: r0
      0x0036: PHI (r0v17 java.lang.String) = (r0v3 java.lang.String), (r0v4 java.lang.String), (r0v18 java.lang.String) binds: [B:26:0x004b, B:23:0x0044, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: i */
    public static String m14133i(MediaEntity mediaEntity) {
        String id2;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.CATALOG_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        String type = mediaEntity.getType();
        if (type == null) {
            type = TypesKt.NO_RELATIONSHIP_TYPE;
        }
        String str = "";
        if (m14134j(type)) {
            id2 = mediaEntity.getId();
            if (id2 != null) {
                str = id2;
            }
        } else {
            if ((mediaEntity2 != null ? mediaEntity2.getId() : null) == null ? (id2 = mediaEntity.getId()) != null : (id2 = mediaEntity2.getId()) != null) {
                str = id2;
            }
        }
        if (!m14134j(type)) {
            return mediaEntity.getContentType() + "-" + str;
        }
        if (type.equals(Type.LIBRARY_PLAYLISTS.getType())) {
            return "non_catalog_library_playlists-".concat(str);
        }
        if (type.equals(Type.LIBRARY_ALBUM.getType())) {
            return "non_catalog_library_albums-".concat(str);
        }
        if (type.equals(Type.LIBRARY_SONGS.getType())) {
            return "non_catalog_library_songs-".concat(str);
        }
        return mediaEntity.getContentType() + "-" + str;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m14134j(String type) {
        C19981l.m26525g(type, "type");
        return type.equals(Type.LIBRARY_PLAYLISTS.getType()) || type.equals("non_catalog_library_playlists") || type.equals(Type.LIBRARY_ALBUM.getType()) || type.equals("non_catalog_library_albums") || type.equals(Type.LIBRARY_SONGS.getType()) || type.equals("non_catalog_library_songs");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m14135k(String str) {
        if (C19981l.m26521c(str, "non_catalog_library_playlists")) {
            return true;
        }
        Type type = Type.LIBRARY_PLAYLISTS;
        return C19981l.m26521c(str, String.valueOf(type.ordinal())) || C19981l.m26521c(str, type.getType());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007d -> B:21:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final java.io.Serializable m14136c(java.util.ArrayList r7, android.os.Bundle r8, java.util.List r9, gi.AbstractC18775c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p565b7.C9798C
            if (r0 == 0) goto L13
            r0 = r10
            b7.C r0 = (p565b7.C9798C) r0
            int r1 = r0.f35668h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35668h = r1
            goto L18
        L13:
            b7.C r0 = new b7.C
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f35666f
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f35668h
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.util.Iterator r6 = r0.f35665e
            java.util.ArrayList r7 = r0.f35664d
            java.util.List r8 = r0.f35663c
            java.util.List r8 = (java.util.List) r8
            android.os.Bundle r9 = r0.f35662b
            b7.H r2 = r0.f35661a
            ai.C8541r.m11034b(r10)
            r5 = r0
            r0 = r7
            r7 = r2
            r2 = r5
            r5 = r9
            r9 = r8
            r8 = r5
            goto L81
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            ai.C8541r.m11034b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r7.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.C19981l.m26524f(r7, r2)
            r5 = r7
            r7 = r6
            r6 = r5
        L56:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r6.next()
            java.lang.String r4 = "next(...)"
            kotlin.jvm.internal.C19981l.m26524f(r2, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.f35661a = r7
            r0.f35662b = r8
            r4 = r9
            java.util.List r4 = (java.util.List) r4
            r0.f35663c = r4
            r0.f35664d = r10
            r0.f35665e = r6
            r0.f35668h = r3
            java.lang.Object r2 = r7.m14137d(r2, r8, r9, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r0
            r0 = r10
            r10 = r2
            r2 = r5
        L81:
            z3.w r10 = (p987z3.C25744w) r10
            if (r10 == 0) goto L88
            r0.add(r10)
        L88:
            r10 = r0
            r0 = r2
            goto L56
        L8b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9803H.m14136c(java.util.ArrayList, android.os.Bundle, java.util.List, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: d */
    public final Object m14137d(MediaEntity mediaEntity, Bundle bundle, List list, AbstractC18775c abstractC18775c) throws Exception {
        C9799D c9799d;
        String imageUrl;
        Bundle bundle2;
        String str;
        List list2;
        Object obj;
        MediaLibrary mediaLibraryM15114d0;
        Object objM19376a;
        Bundle bundle3;
        MediaEntity mediaEntity2;
        List list3;
        C9803H c9803h;
        String str2;
        C9803H c9803h2 = this;
        MediaEntity mediaEntity3 = mediaEntity;
        if (abstractC18775c instanceof C9799D) {
            c9799d = (C9799D) abstractC18775c;
            int i10 = c9799d.f35676h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9799d.f35676h = i10 - Integer.MIN_VALUE;
            } else {
                c9799d = new C9799D(c9803h2, abstractC18775c);
            }
        } else {
            c9799d = new C9799D(c9803h2, abstractC18775c);
        }
        Object obj2 = c9799d.f35674f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9799d.f35676h;
        if (i11 != 0) {
            if (i11 == 1) {
                String str3 = c9799d.f35673e;
                List list4 = c9799d.f35672d;
                bundle2 = c9799d.f35671c;
                MediaEntity mediaEntity4 = c9799d.f35670b;
                C9803H c9803h3 = c9799d.f35669a;
                C8541r.m11034b(obj2);
                str = str3;
                c9803h2 = c9803h3;
                obj = obj2;
                list2 = list4;
                mediaEntity3 = mediaEntity4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = c9799d.f35673e;
                list3 = c9799d.f35672d;
                bundle3 = c9799d.f35671c;
                mediaEntity2 = c9799d.f35670b;
                c9803h = c9799d.f35669a;
                C8541r.m11034b(obj2);
            }
            Boolean bool = (Boolean) obj2;
            boolean zBooleanValue = bool.booleanValue();
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            bundle4.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            C25746y.a aVar = new C25746y.a();
            aVar.f89146a = mediaEntity2.getTitle();
            aVar.f89163r = bool;
            aVar.f89164s = Boolean.valueOf(!zBooleanValue);
            aVar.f89143H = new Integer(zBooleanValue ? 20 : 1);
            c9803h.getClass();
            aVar.f89159n = m14130b(256, 256, str2);
            aVar.f89144I = bundle4;
            C25746y c25746y = new C25746y(aVar);
            C25744w.c.a aVar2 = new C25744w.c.a();
            C6811m0 c6811m0 = C6811m0.f23115g;
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            C6809l0 c6809l0 = C6809l0.f23112e;
            List list5 = Collections.EMPTY_LIST;
            C6809l0 c6809l1 = C6809l0.f23112e;
            return new C25744w(m14129a(m14133i(mediaEntity2), list3), new C25744w.d(aVar2), null, new C25744w.f(new C25744w.f.a()), c25746y, C25744w.h.f89030d);
        }
        C8541r.m11034b(obj2);
        if (mediaEntity3 == null) {
            return null;
        }
        String type = mediaEntity3.getType();
        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
        if (mediaLibraryM15114d1 == null || !((C10503a) mediaLibraryM15114d1).isReady() || type == null || !m14134j(type)) {
            imageUrl = mediaEntity3.getImageUrl();
            bundle2 = bundle;
            str = type;
            list2 = list;
            String id2 = mediaEntity3.getId();
            c9799d.f35669a = c9803h2;
            c9799d.f35670b = mediaEntity3;
            c9799d.f35671c = bundle2;
            c9799d.f35672d = list2;
            c9799d.f35673e = imageUrl;
            c9799d.f35676h = 2;
            c9803h2.getClass();
            objM19376a = (m14135k(str) || (mediaLibraryM15114d0 = C10503a.m15114d0()) == null) ? Boolean.FALSE : C15515P0.m19376a(((C10503a) mediaLibraryM15114d0).mo15063C(C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, id2), null).m32293h(C9802G.f35685a), c9799d);
            if (objM19376a != enumC18475a) {
                bundle3 = bundle2;
                mediaEntity2 = mediaEntity3;
                list3 = list2;
                obj2 = objM19376a;
                c9803h = c9803h2;
                str2 = imageUrl;
                Boolean bool2 = (Boolean) obj2;
                boolean zBooleanValue2 = bool2.booleanValue();
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                Bundle bundle5 = new Bundle(bundle3);
                bundle5.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
                C25746y.a aVar3 = new C25746y.a();
                aVar3.f89146a = mediaEntity2.getTitle();
                aVar3.f89163r = bool2;
                aVar3.f89164s = Boolean.valueOf(!zBooleanValue2);
                aVar3.f89143H = new Integer(zBooleanValue2 ? 20 : 1);
                c9803h.getClass();
                aVar3.f89159n = m14130b(256, 256, str2);
                aVar3.f89144I = bundle5;
                C25746y c25746y2 = new C25746y(aVar3);
                C25744w.c.a aVar4 = new C25744w.c.a();
                C6811m0 c6811m1 = C6811m0.f23115g;
                AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                C6809l0 c6809l2 = C6809l0.f23112e;
                List list6 = Collections.EMPTY_LIST;
                C6809l0 c6809l3 = C6809l0.f23112e;
                return new C25744w(m14129a(m14133i(mediaEntity2), list3), new C25744w.d(aVar4), null, new C25744w.f(new C25744w.f.a()), c25746y2, C25744w.h.f89030d);
            }
        } else {
            c9799d.f35669a = c9803h2;
            c9799d.f35670b = mediaEntity3;
            c9799d.f35671c = bundle;
            c9799d.f35672d = list;
            c9799d.f35673e = type;
            c9799d.f35676h = 1;
            Object objM14139h = c9803h2.m14139h(mediaLibraryM15114d1, mediaEntity3, c9799d);
            if (objM14139h != enumC18475a) {
                obj = objM14139h;
                bundle2 = bundle;
                str = type;
                list2 = list;
            }
        }
        return enumC18475a;
        imageUrl = (String) obj;
        if (imageUrl == null) {
            imageUrl = mediaEntity3.getImageUrl();
        }
        String id3 = mediaEntity3.getId();
        c9799d.f35669a = c9803h2;
        c9799d.f35670b = mediaEntity3;
        c9799d.f35671c = bundle2;
        c9799d.f35672d = list2;
        c9799d.f35673e = imageUrl;
        c9799d.f35676h = 2;
        c9803h2.getClass();
        if (m14135k(str)) {
            objM19376a = Boolean.FALSE;
        }
        if (objM19376a != enumC18475a) {
            bundle3 = bundle2;
            mediaEntity2 = mediaEntity3;
            list3 = list2;
            obj2 = objM19376a;
            c9803h = c9803h2;
            str2 = imageUrl;
            Boolean bool3 = (Boolean) obj2;
            boolean zBooleanValue3 = bool3.booleanValue();
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle3);
            bundle6.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            C25746y.a aVar5 = new C25746y.a();
            aVar5.f89146a = mediaEntity2.getTitle();
            aVar5.f89163r = bool3;
            aVar5.f89164s = Boolean.valueOf(!zBooleanValue3);
            aVar5.f89143H = new Integer(zBooleanValue3 ? 20 : 1);
            c9803h.getClass();
            aVar5.f89159n = m14130b(256, 256, str2);
            aVar5.f89144I = bundle6;
            C25746y c25746y3 = new C25746y(aVar5);
            C25744w.c.a aVar6 = new C25744w.c.a();
            C6811m0 c6811m2 = C6811m0.f23115g;
            AbstractC6765E.b bVar3 = AbstractC6765E.f22962b;
            C6809l0 c6809l4 = C6809l0.f23112e;
            List list7 = Collections.EMPTY_LIST;
            C6809l0 c6809l5 = C6809l0.f23112e;
            return new C25744w(m14129a(m14133i(mediaEntity2), list3), new C25744w.d(aVar6), null, new C25744w.f(new C25744w.f.a()), c25746y3, C25744w.h.f89030d);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Serializable m14138g(String str, AbstractC18775c abstractC18775c) {
        C9800E c9800e;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9800E) {
            c9800e = (C9800E) abstractC18775c;
            int i10 = c9800e.f35680d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9800e.f35680d = i10 - Integer.MIN_VALUE;
            } else {
                c9800e = new C9800E(this, abstractC18775c);
            }
        } else {
            c9800e = new C9800E(this, abstractC18775c);
        }
        Object objMo30598a = c9800e.f35678b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9800e.f35680d;
        if (i11 == 0) {
            C8541r.m11034b(objMo30598a);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c9800e.f35677a = this;
            c9800e.f35680d = 1;
            objMo30598a = this.f35688b.mo30598a(str, "auto", linkedHashMap, c9800e);
            if (objMo30598a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c9800e.f35677a;
            C8541r.m11034b(objMo30598a);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30598a;
        MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
        this.getClass();
        ArrayList arrayList = new ArrayList();
        if (mediaEntity2 != null && (relationships = mediaEntity2.getRelationships()) != null && (relationship = relationships.get(Grouping.Relationship.TABS)) != null && (entities = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) != null && (relationships2 = mediaEntity.getRelationships()) != null && (relationship2 = relationships2.get("children")) != null && (entities2 = relationship2.getEntities()) != null) {
            for (MediaEntity mediaEntity3 : entities2) {
                if (mediaEntity3 instanceof EditorialElement) {
                    arrayList.add(mediaEntity3);
                } else {
                    C19965G.f64588a.mo26494b(EditorialElement.class).mo26515i();
                    Objects.toString(mediaEntity3);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m14139h(MediaLibrary mediaLibrary, MediaEntity mediaEntity, AbstractC18775c abstractC18775c) throws Exception {
        C9801F c9801f;
        C3651d c3651d;
        if (abstractC18775c instanceof C9801F) {
            c9801f = (C9801F) abstractC18775c;
            int i10 = c9801f.f35684d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9801f.f35684d = i10 - Integer.MIN_VALUE;
            } else {
                c9801f = new C9801F(this, abstractC18775c);
            }
        } else {
            c9801f = new C9801F(this, abstractC18775c);
        }
        Object obj = c9801f.f35682b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9801f.f35684d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C3651d c3651dM5647b = C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, mediaEntity.getId());
            AbstractC25927m<C23670a> abstractC25927mMo15093q = mediaLibrary.mo15093q(C0354c.m568l(c3651dM5647b));
            c9801f.f35681a = c3651dM5647b;
            c9801f.f35684d = 1;
            Object objM19376a = C15515P0.m19376a(abstractC25927mMo15093q, c9801f);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
            c3651d = c3651dM5647b;
            obj = objM19376a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3651d = c9801f.f35681a;
            C8541r.m11034b(obj);
        }
        C19981l.m26524f(obj, "toSuspendable(...)");
        Vector<C23670a.a> vectorM30043a = ((C23670a) obj).m30043a(c3651d);
        C19981l.m26524f(vectorM30043a, "artworkForItemInfo(...)");
        C23670a.a aVar = (C23670a.a) C10083v.m14448d0(vectorM30043a);
        if (aVar != null) {
            return aVar.f79153b;
        }
        return null;
    }
}
