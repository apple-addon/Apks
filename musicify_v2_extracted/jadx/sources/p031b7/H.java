package p031b7;

import Gj.w;
import M6.d;
import Uf.E;
import Uf.l0;
import Uf.m0;
import android.net.Uri;
import android.os.Bundle;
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
import com.apple.android.music.utils.P0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p455w9.InterfaceC6589a;
import p509z3.C7059w;
import p509z3.y;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35139c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPlaybackService f35140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC6589a f35141b;

    public H(MediaPlaybackService mediaPlaybackService, InterfaceC6589a mediaApi) {
        l.g(mediaApi, "mediaApi");
        this.f35140a = mediaPlaybackService;
        this.f35141b = mediaApi;
    }

    public static String a(String str, List ids) {
        l.g(ids, "ids");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("/");
        }
        sb2.append(str);
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static Uri b(int i10, int i11, String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String string = Integer.toString(i10);
        l.f(string, "toString(...)");
        String strB = w.B(str, "{w}", string);
        String string2 = Integer.toString(i11);
        l.f(string2, "toString(...)");
        return Uri.parse(w.B(w.B(w.B(strB, "{h}", string2), "{c}", "cc"), "{f}", "jpg"));
    }

    public static C7059w e(Bundle bundle, List idParts, String str, String str2, int i10, int i11, int i12, String str3) {
        Uri uri;
        l.g(idParts, "idParts");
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
        y.a aVar = new y.a();
        aVar.f87203a = str2;
        aVar.f87200H = 20;
        aVar.f87219r = Boolean.TRUE;
        aVar.f87220s = Boolean.FALSE;
        aVar.f87215n = uri;
        aVar.f87201I = bundle2;
        y yVar = new y(aVar);
        C7059w.c.a aVar2 = new C7059w.c.a();
        m0 m0Var = m0.f22823g;
        E.b bVar = E.f22670b;
        l0 l0Var = l0.f22820e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f22820e;
        return new C7059w(a(str, idParts), new C7059w.d(aVar2), null, new C7059w.f(new C7059w.f.a()), yVar, C7059w.h.f87090d);
    }

    public static C7059w f(H h3, List idParts, String id2, String str, Integer num, int i10) {
        Uri uri = null;
        if ((i10 & 64) != 0) {
            num = null;
        }
        h3.getClass();
        l.g(idParts, "idParts");
        l.g(id2, "id");
        Bundle bundle = new Bundle(4);
        bundle.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", "");
        bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", 2);
        bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", 2);
        bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
        if (num != null && num.intValue() != 0) {
            uri = Uri.parse("android.resource://com.apple.android.music/drawable/" + h3.f35140a.getResources().getResourceEntryName(num.intValue()));
        }
        y.a aVar = new y.a();
        aVar.f87203a = str;
        aVar.f87220s = Boolean.TRUE;
        aVar.f87219r = Boolean.FALSE;
        aVar.f87215n = uri;
        aVar.f87201I = bundle;
        y yVar = new y(aVar);
        C7059w.c.a aVar2 = new C7059w.c.a();
        m0 m0Var = m0.f22823g;
        E.b bVar = E.f22670b;
        l0 l0Var = l0.f22820e;
        List list = Collections.EMPTY_LIST;
        return new C7059w(a(id2, idParts), new C7059w.d(aVar2), null, new C7059w.f(new C7059w.f.a()), yVar, C7059w.h.f87090d);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[PHI: r0
      0x0036: PHI (r0v17 java.lang.String) = (r0v3 java.lang.String), (r0v4 java.lang.String), (r0v18 java.lang.String) binds: [B:26:0x004b, B:23:0x0044, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    public static String i(MediaEntity mediaEntity) {
        String id2;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity mediaEntity2 = (relationships == null || (relationship = relationships.get(Relationship.CATALOG_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) n.S(entities);
        String type = mediaEntity.getType();
        if (type == null) {
            type = TypesKt.NO_RELATIONSHIP_TYPE;
        }
        String str = "";
        if (j(type)) {
            id2 = mediaEntity.getId();
            if (id2 != null) {
                str = id2;
            }
        } else {
            if ((mediaEntity2 != null ? mediaEntity2.getId() : null) == null ? (id2 = mediaEntity.getId()) != null : (id2 = mediaEntity2.getId()) != null) {
                str = id2;
            }
        }
        if (!j(type)) {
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

    public static boolean j(String type) {
        l.g(type, "type");
        return type.equals(Type.LIBRARY_PLAYLISTS.getType()) || type.equals("non_catalog_library_playlists") || type.equals(Type.LIBRARY_ALBUM.getType()) || type.equals("non_catalog_library_albums") || type.equals(Type.LIBRARY_SONGS.getType()) || type.equals("non_catalog_library_songs");
    }

    public static boolean k(String str) {
        if (l.c(str, "non_catalog_library_playlists")) {
            return true;
        }
        Type type = Type.LIBRARY_PLAYLISTS;
        return l.c(str, String.valueOf(type.ordinal())) || l.c(str, type.getType());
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
    public final java.io.Serializable c(java.util.ArrayList r7, android.os.Bundle r8, java.util.List r9, p150gi.c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p031b7.C
            if (r0 == 0) goto L13
            r0 = r10
            b7.C r0 = (p031b7.C) r0
            int r1 = r0.f35121h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35121h = r1
            goto L18
        L13:
            b7.C r0 = new b7.C
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f35119f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35121h
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.util.Iterator r6 = r0.f35118e
            java.util.ArrayList r7 = r0.f35117d
            java.util.List r8 = r0.f35116c
            java.util.List r8 = (java.util.List) r8
            android.os.Bundle r9 = r0.f35115b
            b7.H r2 = r0.f35114a
            p020ai.r.b(r10)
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
            p020ai.r.b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r7.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.l.f(r7, r2)
            r5 = r7
            r7 = r6
            r6 = r5
        L56:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r6.next()
            java.lang.String r4 = "next(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.f35114a = r7
            r0.f35115b = r8
            r4 = r9
            java.util.List r4 = (java.util.List) r4
            r0.f35116c = r4
            r0.f35117d = r10
            r0.f35118e = r6
            r0.f35121h = r3
            java.lang.Object r2 = r7.d(r2, r8, r9, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r0
            r0 = r10
            r10 = r2
            r2 = r5
        L81:
            z3.w r10 = (p509z3.C7059w) r10
            if (r10 == 0) goto L88
            r0.add(r10)
        L88:
            r10 = r0
            r0 = r2
            goto L56
        L8b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.H.c(java.util.ArrayList, android.os.Bundle, java.util.List, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object d(MediaEntity mediaEntity, Bundle bundle, List list, c cVar) throws Exception {
        D d10;
        String imageUrl;
        Bundle bundle2;
        String str;
        List list2;
        Object obj;
        MediaLibrary mediaLibraryD0;
        Object objA;
        Bundle bundle3;
        MediaEntity mediaEntity2;
        List list3;
        H h3;
        String str2;
        H h10 = this;
        MediaEntity mediaEntity3 = mediaEntity;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i10 = d10.f35129h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f35129h = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D(h10, cVar);
            }
        } else {
            d10 = new D(h10, cVar);
        }
        Object obj2 = d10.f35127f;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = d10.f35129h;
        if (i11 != 0) {
            if (i11 == 1) {
                String str3 = d10.f35126e;
                List list4 = d10.f35125d;
                bundle2 = d10.f35124c;
                MediaEntity mediaEntity4 = d10.f35123b;
                H h11 = d10.f35122a;
                r.b(obj2);
                str = str3;
                h10 = h11;
                obj = obj2;
                list2 = list4;
                mediaEntity3 = mediaEntity4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = d10.f35126e;
                list3 = d10.f35125d;
                bundle3 = d10.f35124c;
                mediaEntity2 = d10.f35123b;
                h3 = d10.f35122a;
                r.b(obj2);
            }
            Boolean bool = (Boolean) obj2;
            boolean zBooleanValue = bool.booleanValue();
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            bundle4.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            y.a aVar2 = new y.a();
            aVar2.f87203a = mediaEntity2.getTitle();
            aVar2.f87219r = bool;
            aVar2.f87220s = Boolean.valueOf(!zBooleanValue);
            aVar2.f87200H = new Integer(zBooleanValue ? 20 : 1);
            h3.getClass();
            aVar2.f87215n = b(256, 256, str2);
            aVar2.f87201I = bundle4;
            y yVar = new y(aVar2);
            C7059w.c.a aVar3 = new C7059w.c.a();
            m0 m0Var = m0.f22823g;
            E.b bVar = E.f22670b;
            l0 l0Var = l0.f22820e;
            List list5 = Collections.EMPTY_LIST;
            l0 l0Var2 = l0.f22820e;
            return new C7059w(a(i(mediaEntity2), list3), new C7059w.d(aVar3), null, new C7059w.f(new C7059w.f.a()), yVar, C7059w.h.f87090d);
        }
        r.b(obj2);
        if (mediaEntity3 == null) {
            return null;
        }
        String type = mediaEntity3.getType();
        MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD1 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD1).isReady() || type == null || !j(type)) {
            imageUrl = mediaEntity3.getImageUrl();
            bundle2 = bundle;
            str = type;
            list2 = list;
            String id2 = mediaEntity3.getId();
            d10.f35122a = h10;
            d10.f35123b = mediaEntity3;
            d10.f35124c = bundle2;
            d10.f35125d = list2;
            d10.f35126e = imageUrl;
            d10.f35129h = 2;
            h10.getClass();
            objA = (k(str) || (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) == null) ? Boolean.FALSE : P0.a(((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(d.b(MediaLibrary.e.EntityTypeContainer, id2), null).h(G.f35138a), d10);
            if (objA != aVar) {
                bundle3 = bundle2;
                mediaEntity2 = mediaEntity3;
                list3 = list2;
                obj2 = objA;
                h3 = h10;
                str2 = imageUrl;
                Boolean bool2 = (Boolean) obj2;
                boolean zBooleanValue2 = bool2.booleanValue();
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                Bundle bundle5 = new Bundle(bundle3);
                bundle5.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
                y.a aVar4 = new y.a();
                aVar4.f87203a = mediaEntity2.getTitle();
                aVar4.f87219r = bool2;
                aVar4.f87220s = Boolean.valueOf(!zBooleanValue2);
                aVar4.f87200H = new Integer(zBooleanValue2 ? 20 : 1);
                h3.getClass();
                aVar4.f87215n = b(256, 256, str2);
                aVar4.f87201I = bundle5;
                y yVar2 = new y(aVar4);
                C7059w.c.a aVar5 = new C7059w.c.a();
                m0 m0Var2 = m0.f22823g;
                E.b bVar2 = E.f22670b;
                l0 l0Var3 = l0.f22820e;
                List list6 = Collections.EMPTY_LIST;
                l0 l0Var4 = l0.f22820e;
                return new C7059w(a(i(mediaEntity2), list3), new C7059w.d(aVar5), null, new C7059w.f(new C7059w.f.a()), yVar2, C7059w.h.f87090d);
            }
        } else {
            d10.f35122a = h10;
            d10.f35123b = mediaEntity3;
            d10.f35124c = bundle;
            d10.f35125d = list;
            d10.f35126e = type;
            d10.f35129h = 1;
            Object objH = h10.h(mediaLibraryD1, mediaEntity3, d10);
            if (objH != aVar) {
                obj = objH;
                bundle2 = bundle;
                str = type;
                list2 = list;
            }
        }
        return aVar;
        imageUrl = (String) obj;
        if (imageUrl == null) {
            imageUrl = mediaEntity3.getImageUrl();
        }
        String id3 = mediaEntity3.getId();
        d10.f35122a = h10;
        d10.f35123b = mediaEntity3;
        d10.f35124c = bundle2;
        d10.f35125d = list2;
        d10.f35126e = imageUrl;
        d10.f35129h = 2;
        h10.getClass();
        if (k(str)) {
            objA = Boolean.FALSE;
        }
        if (objA != aVar) {
            bundle3 = bundle2;
            mediaEntity2 = mediaEntity3;
            list3 = list2;
            obj2 = objA;
            h3 = h10;
            str2 = imageUrl;
            Boolean bool3 = (Boolean) obj2;
            boolean zBooleanValue3 = bool3.booleanValue();
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle3);
            bundle6.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            y.a aVar6 = new y.a();
            aVar6.f87203a = mediaEntity2.getTitle();
            aVar6.f87219r = bool3;
            aVar6.f87220s = Boolean.valueOf(!zBooleanValue3);
            aVar6.f87200H = new Integer(zBooleanValue3 ? 20 : 1);
            h3.getClass();
            aVar6.f87215n = b(256, 256, str2);
            aVar6.f87201I = bundle6;
            y yVar3 = new y(aVar6);
            C7059w.c.a aVar7 = new C7059w.c.a();
            m0 m0Var3 = m0.f22823g;
            E.b bVar3 = E.f22670b;
            l0 l0Var5 = l0.f22820e;
            List list7 = Collections.EMPTY_LIST;
            l0 l0Var6 = l0.f22820e;
            return new C7059w(a(i(mediaEntity2), list3), new C7059w.d(aVar7), null, new C7059w.f(new C7059w.f.a()), yVar3, C7059w.h.f87090d);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable g(String str, c cVar) {
        E e10;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity[] data;
        if (cVar instanceof E) {
            e10 = (E) cVar;
            int i10 = e10.f35133d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                e10.f35133d = i10 - Integer.MIN_VALUE;
            } else {
                e10 = new E(this, cVar);
            }
        } else {
            e10 = new E(this, cVar);
        }
        Object objA = e10.f35131b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = e10.f35133d;
        if (i11 == 0) {
            r.b(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            e10.f35130a = this;
            e10.f35133d = 1;
            objA = this.f35141b.a(str, "auto", linkedHashMap, e10);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = e10.f35130a;
            r.b(objA);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objA;
        MediaEntity mediaEntity2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data);
        this.getClass();
        ArrayList arrayList = new ArrayList();
        if (mediaEntity2 != null && (relationships = mediaEntity2.getRelationships()) != null && (relationship = relationships.get(Grouping.Relationship.TABS)) != null && (entities = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) n.S(entities)) != null && (relationships2 = mediaEntity.getRelationships()) != null && (relationship2 = relationships2.get("children")) != null && (entities2 = relationship2.getEntities()) != null) {
            for (MediaEntity mediaEntity3 : entities2) {
                if (mediaEntity3 instanceof EditorialElement) {
                    arrayList.add(mediaEntity3);
                } else {
                    G.f62970a.b(EditorialElement.class).i();
                    Objects.toString(mediaEntity3);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(MediaLibrary mediaLibrary, MediaEntity mediaEntity, c cVar) throws Exception {
        F f10;
        d dVar;
        if (cVar instanceof F) {
            f10 = (F) cVar;
            int i10 = f10.f35137d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f10.f35137d = i10 - Integer.MIN_VALUE;
            } else {
                f10 = new F(this, cVar);
            }
        } else {
            f10 = new F(this, cVar);
        }
        Object obj = f10.f35135b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = f10.f35137d;
        if (i11 == 0) {
            r.b(obj);
            d dVarB = d.b(MediaLibrary.e.EntityTypeContainer, mediaEntity.getId());
            m<p434v6.a> mVarQ = mediaLibrary.q(Bd.c.l(dVarB));
            f10.f35134a = dVarB;
            f10.f35137d = 1;
            Object objA = P0.a(mVarQ, f10);
            if (objA == aVar) {
                return aVar;
            }
            dVar = dVarB;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = f10.f35134a;
            r.b(obj);
        }
        l.f(obj, "toSuspendable(...)");
        Vector<p434v6.a.C0853a> vectorA = ((p434v6.a) obj).a(dVar);
        l.f(vectorA, "artworkForItemInfo(...)");
        p434v6.a.C0853a c0853a = (p434v6.a.C0853a) v.d0(vectorA);
        if (c0853a != null) {
            return c0853a.f77396b;
        }
        return null;
    }
}
