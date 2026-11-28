package p031b7;

import F9.f;
import Gj.n;
import J3.C1366x;
import Uf.E;
import Uf.l0;
import Uf.m0;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.G;
import p042bi.s;
import p042bi.x;
import p042bi.y;
import p129fi.a;
import p150gi.c;
import p455w9.InterfaceC6589a;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f35236e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPlaybackService f35237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f35238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC6589a f35239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<? extends MediaEntity> f35240d;

    public Y(MediaPlaybackService mediaPlaybackService, H mediaItemGenerator, InterfaceC6589a mediaApi) {
        l.g(mediaItemGenerator, "mediaItemGenerator");
        l.g(mediaApi, "mediaApi");
        this.f35237a = mediaPlaybackService;
        this.f35238b = mediaItemGenerator;
        this.f35239c = mediaApi;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00dd -> B:39:0x00e1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(com.apple.android.music.mediaapi.models.MediaEntity r9, java.util.List r10, p150gi.c r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.a(com.apple.android.music.mediaapi.models.MediaEntity, java.util.List, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r10 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b6, code lost:
    
        if (r10 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b6 -> B:27:0x00b9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.util.List r9, p150gi.c r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.b(java.util.List, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Serializable c(String str, String str2, Continuation continuation) {
        K k10;
        String str3;
        if (continuation instanceof K) {
            k10 = (K) continuation;
            int i10 = k10.f35163f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                k10.f35163f = i10 - Integer.MIN_VALUE;
            } else {
                k10 = new K(this, continuation);
            }
        } else {
            k10 = new K(this, continuation);
        }
        Object obj = k10.f35161d;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = k10.f35163f;
        try {
            if (i11 == 0) {
                r.b(obj);
                String[] strArr = (String[]) new n("-").h(2, str).toArray(new String[0]);
                if (strArr.length < 2) {
                    return null;
                }
                if (Integer.parseInt(strArr[0]) != 9) {
                    return new StorePlaybackQueueItemProvider.Builder(strArr[1]).playActivityFeatureName(str2).build();
                }
                String str4 = strArr[1];
                k10.f35158a = str2;
                k10.f35159b = strArr;
                k10.f35160c = str4;
                k10.f35163f = 1;
                Serializable serializableJ = j(str4, k10);
                if (serializableJ == aVar) {
                    return aVar;
                }
                obj = serializableJ;
                str3 = str4;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = k10.f35160c;
                String[] strArr2 = k10.f35159b;
                str2 = k10.f35158a;
                r.b(obj);
            }
            RadioStation radioStation = (RadioStation) obj;
            if (radioStation == null) {
                radioStation = new RadioStation();
                radioStation.setId(str3);
            }
            return new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation).playActivityFeatureName(str2).build();
        } catch (NumberFormatException unused) {
            Object[] objArr = str[0];
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[LOOP:0: B:22:0x0060->B:32:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(String title, c cVar) {
        L l;
        List<? extends MediaEntity> response;
        H h3;
        H h10;
        Iterator<T> it;
        Object next;
        if (cVar instanceof L) {
            l = (L) cVar;
            int i10 = l.f35168e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l.f35168e = i10 - Integer.MIN_VALUE;
            } else {
                l = new L(this, cVar);
            }
        } else {
            l = new L(this, cVar);
        }
        Object objG = l.f35166c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = l.f35168e;
        if (i11 == 0) {
            r.b(objG);
            response = this.f35240d;
            h3 = this.f35238b;
            if (response == null) {
                l.f35164a = h3;
                l.f35165b = title;
                l.f35168e = 1;
                objG = g(l);
                if (objG == aVar) {
                    return aVar;
                }
                h10 = h3;
            }
            h3.getClass();
            l.g(title, "title");
            l.g(response, "response");
            it = response.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (l.c(((MediaEntity) next).getTitle(), title)) {
                    return (MediaEntity) next;
                }
            }
            next = null;
            return (MediaEntity) next;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        title = l.f35165b;
        h10 = l.f35164a;
        r.b(objG);
        response = (List) objG;
        h3 = h10;
        h3.getClass();
        l.g(title, "title");
        l.g(response, "response");
        it = response.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (l.c(((MediaEntity) next).getTitle(), title)) {
                return (MediaEntity) next;
            }
        }
        next = null;
        return (MediaEntity) next;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x010a -> B:56:0x010e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable e(p150gi.c r12, java.lang.String r13, java.util.List r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.e(gi.c, java.lang.String, java.util.List):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0209  */
    /* JADX WARN: Code duplicated, block: B:104:0x022a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0239  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176 A[PHI: r0 r4 r6 r7 r8 r9 r13 r14 r15
      0x0176: PHI (r0v4 int) = (r0v6 int), (r0v6 int), (r0v7 int) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r4v8 int) = (r4v10 int), (r4v10 int), (r4v11 int) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r6v29 java.util.ArrayList) = (r6v32 java.util.ArrayList), (r6v32 java.util.ArrayList), (r6v33 java.util.ArrayList) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r7v5 com.apple.android.music.mediaapi.models.MediaEntity[]) = 
      (r7v9 com.apple.android.music.mediaapi.models.MediaEntity[])
      (r7v9 com.apple.android.music.mediaapi.models.MediaEntity[])
      (r7v11 com.apple.android.music.mediaapi.models.MediaEntity[])
     binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r8v1 java.lang.String) = (r8v11 java.lang.String), (r8v11 java.lang.String), (r8v12 java.lang.String) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r9v1 java.lang.String) = (r9v19 java.lang.String), (r9v19 java.lang.String), (r9v20 java.lang.String) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r13v5 java.util.ArrayList) = (r13v9 java.util.ArrayList), (r13v9 java.util.ArrayList), (r13v11 java.util.ArrayList) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r14v2 java.util.List) = (r14v5 java.util.List), (r14v5 java.util.List), (r14v6 java.util.List) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r15v1 b7.Y) = (r15v4 b7.Y), (r15v4 b7.Y), (r15v5 b7.Y) binds: [B:60:0x0162, B:62:0x0168, B:55:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v9, types: [T, android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x022a -> B:105:0x022d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0239 -> B:106:0x0236). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable f(java.util.List r21, p150gi.c r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.f(java.util.List, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(c cVar) {
        O o10;
        Y y10;
        List<? extends MediaEntity> list;
        if (cVar instanceof O) {
            o10 = (O) cVar;
            int i10 = o10.f35193e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o10.f35193e = i10 - Integer.MIN_VALUE;
            } else {
                o10 = new O(this, cVar);
            }
        } else {
            o10 = new O(this, cVar);
        }
        Object objG = o10.f35191c;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = o10.f35193e;
        if (i11 == 0) {
            r.b(objG);
            List<? extends MediaEntity> list2 = this.f35240d;
            if (list2 == null || list2.isEmpty()) {
                o10.f35189a = this;
                o10.f35190b = this;
                o10.f35193e = 1;
                objG = this.f35238b.g("radio", o10);
                if (objG == obj) {
                    return obj;
                }
                y10 = this;
            }
            list = this.f35240d;
            if (list == null) {
                return x.f36258a;
            }
            return list;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = o10.f35190b;
        y10 = o10.f35189a;
        r.b(objG);
        this.f35240d = (List) objG;
        this = y10;
        list = this.f35240d;
        if (list == null) {
            return x.f36258a;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.apple.android.music.mediaapi.models.Link[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.apple.android.music.mediaapi.models.Link[], java.io.Serializable] */
    public final Serializable h(c cVar) {
        P p8;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity3;
        Attributes attributes;
        ?? links;
        if (cVar instanceof P) {
            p8 = (P) cVar;
            int i10 = p8.f35196c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                p8.f35196c = i10 - Integer.MIN_VALUE;
            } else {
                p8 = new P(this, cVar);
            }
        } else {
            p8 = new P(this, cVar);
        }
        Object objW = p8.f35194a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = p8.f35196c;
        if (i11 == 0) {
            r.b(objW);
            Map mapO = G.o(new Pair("platform", "auto"));
            p8.f35196c = 1;
            objW = this.f35239c.w(p8, "radio", mapO);
            if (objW == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objW);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objW;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) p042bi.n.W(0, data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Grouping.Relationship.TABS)) != null && (entities = relationship.getEntities()) != null && (mediaEntity2 = (MediaEntity) p042bi.n.W(0, entities)) != null && (relationships2 = mediaEntity2.getRelationships()) != null && (relationship2 = relationships2.get("children")) != null && (entities2 = relationship2.getEntities()) != null) {
            int length = entities2.length;
            int i12 = 0;
            while (true) {
                mediaEntity3 = null;
                if (i12 >= length) {
                    break;
                }
                MediaEntity mediaEntity4 = entities2[i12];
                Attributes attributes2 = mediaEntity4.getAttributes();
                if (l.c(attributes2 != null ? attributes2.getEditorialElementKind() : null, "391")) {
                    mediaEntity3 = mediaEntity4;
                    break;
                }
                i12++;
            }
            if (mediaEntity3 != null && (attributes = mediaEntity3.getAttributes()) != null && (links = attributes.getLinks()) != 0) {
                return links;
            }
        }
        return new Link[0];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.apple.android.music.mediaapi.models.MediaEntity[], java.io.Serializable] */
    public final Serializable i(c cVar) {
        Q q2;
        MediaEntity[] data;
        if (cVar instanceof Q) {
            q2 = (Q) cVar;
            int i10 = q2.f35199c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q2.f35199c = i10 - Integer.MIN_VALUE;
            } else {
                q2 = new Q(this, cVar);
            }
        } else {
            q2 = new Q(this, cVar);
        }
        Object objD = q2.f35197a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = q2.f35199c;
        if (i11 == 0) {
            r.b(objD);
            q2.f35199c = 1;
            objD = this.f35239c.d(y.f36259a, q2);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objD);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objD;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            new Integer(data.length);
        }
        if (mediaApiResponse != null) {
            return mediaApiResponse.getData();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable j(String str, c cVar) {
        S s10;
        MediaEntity[] data;
        if (cVar instanceof S) {
            s10 = (S) cVar;
            int i10 = s10.f35202c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s10.f35202c = i10 - Integer.MIN_VALUE;
            } else {
                s10 = new S(this, cVar);
            }
        } else {
            s10 = new S(this, cVar);
        }
        Object objB0 = s10.f35200a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = s10.f35202c;
        try {
            if (i11 == 0) {
                r.b(objB0);
                InterfaceC6589a interfaceC6589a = this.f35239c;
                s10.f35202c = 1;
                objB0 = interfaceC6589a.b0(s10, "stations", str, y.f36259a);
                if (objB0 == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB0);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objB0;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
            if (collectionItemView instanceof RadioStation) {
                return (RadioStation) collectionItemView;
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable k(MediaEntity mediaEntity, c cVar) {
        T t9;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        ArrayList arrayList;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity[] data;
        if (cVar instanceof T) {
            t9 = (T) cVar;
            int i10 = t9.f35206d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                t9.f35206d = i10 - Integer.MIN_VALUE;
            } else {
                t9 = new T(this, cVar);
            }
        } else {
            t9 = new T(this, cVar);
        }
        Object obj = t9.f35204b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = t9.f35206d;
        MediaEntity mediaEntity2 = null;
        if (i11 == 0) {
            r.b(obj);
            ArrayList arrayList2 = new ArrayList();
            if (mediaEntity != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(EditorialElement.Relationship.ROOM)) != null && (entities = relationship.getEntities()) != null) {
                MediaEntity mediaEntity3 = (MediaEntity) p042bi.n.S(entities);
                String id2 = mediaEntity3 != null ? mediaEntity3.getId() : null;
                if (id2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    t9.f35203a = arrayList2;
                    t9.f35206d = 1;
                    Object objR = this.f35239c.R(id2, "auto", linkedHashMap, t9);
                    if (objR == aVar) {
                        return aVar;
                    }
                    obj = objR;
                    arrayList = arrayList2;
                }
            }
            return arrayList2;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        arrayList = t9.f35203a;
        r.b(obj);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity2 = (MediaEntity) p042bi.n.S(data);
        }
        if (mediaEntity2 != null && (relationships2 = mediaEntity2.getRelationships()) != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null) {
            s.E(arrayList, entities2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[LOOP:0: B:34:0x00a3->B:36:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(List list, int i10, String str, c cVar) throws Exception {
        U u9;
        Bundle bundle;
        Y y10;
        List list2;
        ArrayList arrayList;
        if (cVar instanceof U) {
            u9 = (U) cVar;
            int i11 = u9.f35213g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                u9.f35213g = i11 - Integer.MIN_VALUE;
            } else {
                u9 = new U(this, cVar);
            }
        } else {
            u9 = new U(this, cVar);
        }
        Object objD = u9.f35211e;
        Object obj = a.COROUTINE_SUSPENDED;
        int i12 = u9.f35213g;
        if (i12 == 0) {
            r.b(objD);
            Objects.toString(list);
            if (list.size() <= i10 + 1) {
                u9.f35207a = this;
                u9.f35208b = list;
                u9.f35209c = str;
                u9.f35213g = 1;
                objD = d(str, u9);
                if (objD != obj) {
                }
            } else {
                u9.f35213g = 3;
                Object objF = f(list, u9);
                if (objF != obj) {
                    return objF;
                }
            }
            return obj;
        }
        if (i12 == 1) {
            str = u9.f35209c;
            list = u9.f35208b;
            this = u9.f35207a;
            r.b(objD);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objD);
                return objD;
            }
            Bundle bundle2 = u9.f35210d;
            list = u9.f35208b;
            y10 = u9.f35207a;
            r.b(objD);
            bundle = bundle2;
        }
        list2 = list;
        arrayList = new ArrayList();
        for (MediaEntity mediaEntity : (ArrayList) objD) {
            bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", mediaEntity.getUrl());
            H h3 = y10.f35238b;
            String id2 = mediaEntity.getId();
            String title = mediaEntity.getTitle();
            String imageUrl = mediaEntity.getImageUrl();
            y10.f35238b.getClass();
            String strValueOf = String.valueOf(H.b(BR.friendsSetting, BR.friendsSetting, imageUrl));
            h3.getClass();
            arrayList.add(H.e(bundle, list2, id2, title, 2, 2, 0, strValueOf));
        }
        arrayList.size();
        return arrayList;
        MediaEntity mediaEntity2 = (MediaEntity) objD;
        Bundle bundleB = f.b(5, MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE);
        if (mediaEntity2 == null) {
            return new ArrayList();
        }
        u9.f35207a = this;
        u9.f35208b = list;
        u9.f35209c = str;
        u9.f35210d = bundleB;
        u9.f35213g = 2;
        objD = this.k(mediaEntity2, u9);
        if (objD != obj) {
            bundle = bundleB;
            y10 = this;
            list2 = list;
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", mediaEntity.getUrl());
                H h10 = y10.f35238b;
                String id3 = mediaEntity.getId();
                String title2 = mediaEntity.getTitle();
                String imageUrl2 = mediaEntity.getImageUrl();
                y10.f35238b.getClass();
                String strValueOf2 = String.valueOf(H.b(BR.friendsSetting, BR.friendsSetting, imageUrl2));
                h10.getClass();
                arrayList.add(H.e(bundle, list2, id3, title2, 2, 2, 0, strValueOf2));
            }
            arrayList.size();
            return arrayList;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (r9 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m(p150gi.c r9, java.lang.String r10, java.util.List r11) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p031b7.V
            if (r0 == 0) goto L13
            r0 = r9
            b7.V r0 = (p031b7.V) r0
            int r1 = r0.f35220g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35220g = r1
            goto L18
        L13:
            b7.V r0 = new b7.V
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f35218e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35220g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L59
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.f35214a
            java.lang.String r8 = (java.lang.String) r8
            p020ai.r.b(r9)
            goto Lb3
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            android.os.Bundle r8 = r0.f35217d
            java.lang.String r10 = r0.f35216c
            java.util.List r11 = r0.f35215b
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r2 = r0.f35214a
            b7.Y r2 = (p031b7.Y) r2
            p020ai.r.b(r9)
            goto L9d
        L4a:
            java.lang.String r10 = r0.f35216c
            java.util.List r8 = r0.f35215b
            r11 = r8
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r8 = r0.f35214a
            b7.Y r8 = (p031b7.Y) r8
            p020ai.r.b(r9)
            goto L6e
        L59:
            p020ai.r.b(r9)
            r0.f35214a = r8
            r9 = r11
            java.util.List r9 = (java.util.List) r9
            r0.f35215b = r9
            r0.f35216c = r10
            r0.f35220g = r5
            java.io.Serializable r9 = r8.d(r10, r0)
            if (r9 != r1) goto L6e
            goto Lb2
        L6e:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            java.util.Objects.toString(r9)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r5 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"
            r6 = 5
            r2.putInt(r5, r6)
            if (r9 != 0) goto L86
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            return r8
        L86:
            r0.f35214a = r8
            r5 = r11
            java.util.List r5 = (java.util.List) r5
            r0.f35215b = r5
            r0.f35216c = r10
            r0.f35217d = r2
            r0.f35220g = r4
            java.io.Serializable r9 = r8.k(r9, r0)
            if (r9 != r1) goto L9a
            goto Lb2
        L9a:
            r7 = r2
            r2 = r8
            r8 = r7
        L9d:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            b7.H r2 = r2.f35238b
            r0.f35214a = r10
            r10 = 0
            r0.f35215b = r10
            r0.f35216c = r10
            r0.f35217d = r10
            r0.f35220g = r3
            java.io.Serializable r9 = r2.c(r9, r8, r11, r0)
            if (r9 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r9.size()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.m(gi.c, java.lang.String, java.util.List):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0126  */
    /* JADX WARN: Code duplicated, block: B:44:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0153 -> B:59:0x0156). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(int r22, p150gi.c r23, java.util.List r24) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.Y.n(int, gi.c, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object o(int i10, c cVar, List list) throws Exception {
        X x10;
        int i11;
        Object obj;
        List list2;
        String url;
        C7059w c7059w;
        Y y10 = this;
        int i12 = 1;
        if (cVar instanceof X) {
            x10 = (X) cVar;
            int i13 = x10.f35235f;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                x10.f35235f = i13 - Integer.MIN_VALUE;
            } else {
                x10 = new X(y10, cVar);
            }
        } else {
            x10 = new X(y10, cVar);
        }
        Object obj2 = x10.f35233d;
        a aVar = a.COROUTINE_SUSPENDED;
        int i14 = x10.f35235f;
        int i15 = 2;
        if (i14 == 0) {
            r.b(obj2);
            x10.f35230a = y10;
            x10.f35231b = list;
            i11 = i10;
            x10.f35232c = i11;
            x10.f35235f = 1;
            Serializable serializableH = y10.h(x10);
            if (serializableH != aVar) {
                obj = serializableH;
                list2 = list;
            }
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj2);
            return obj2;
        }
        int i16 = x10.f35232c;
        list2 = x10.f35231b;
        Y y11 = x10.f35230a;
        r.b(obj2);
        i11 = i16;
        y10 = y11;
        obj = obj2;
        Link[] linkArr = (Link[]) obj;
        int length = linkArr.length;
        Objects.toString(list2);
        String str = list2.size() > i11 + 1 ? (String) C1366x.b(1, list2) : null;
        Bundle bundleB = f.b(1, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT");
        ArrayList arrayList = new ArrayList();
        int length2 = linkArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length2) {
                url = null;
                break;
            }
            Link link = linkArr[i17];
            y10.f35238b.getClass();
            if (link == null) {
                c7059w = null;
            } else {
                Bundle bundle = new Bundle(bundleB);
                bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", i12);
                bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", i15);
                bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", link.getUrl());
                String label = link.getLabel();
                if (label == null) {
                    label = "";
                }
                z3.y.a aVar2 = new z3.y.a();
                aVar2.f87203a = label;
                String str2 = label;
                aVar2.f87219r = Boolean.TRUE;
                aVar2.f87220s = Boolean.FALSE;
                aVar2.f87201I = bundle;
                p509z3.y yVar = new p509z3.y(aVar2);
                C7059w.c.a aVar3 = new C7059w.c.a();
                m0 m0Var = m0.f22823g;
                E.b bVar = E.f22670b;
                l0 l0Var = l0.f22820e;
                List list3 = Collections.EMPTY_LIST;
                C7059w.f.a aVar4 = new C7059w.f.a();
                C7059w.h hVar = C7059w.h.f87090d;
                LinkedHashMap linkedHashMap = C3064b.f35243g;
                c7059w = new C7059w(H.a(C3064b.a.c(str2), list2), new C7059w.d(aVar3), null, new C7059w.f(aVar4), yVar, hVar);
            }
            if (c7059w != null) {
                arrayList.add(c7059w);
            }
            LinkedHashMap linkedHashMap2 = C3064b.f35243g;
            String label2 = link.getLabel();
            if (l.c(str, C3064b.a.c(label2 != null ? label2 : ""))) {
                url = link.getUrl();
                break;
            }
            i17++;
            i12 = i12;
            i15 = 2;
        }
        if (url == null) {
            return arrayList;
        }
        x10.f35230a = null;
        x10.f35231b = null;
        x10.f35235f = 2;
        Serializable serializableE = y10.e(x10, url, list2);
        return serializableE == aVar ? aVar : serializableE;
    }
}
