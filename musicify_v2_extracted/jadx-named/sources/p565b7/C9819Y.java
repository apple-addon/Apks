package p565b7;

import ai.C8541r;
import android.os.Bundle;
import bi.C10055G;
import bi.C10075n;
import bi.C10080s;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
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
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p118F9.C1360f;
import p149Gj.C1723n;
import p195J3.C2533x;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p929w9.InterfaceC24474a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: b7.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9819Y {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f35783e = 0;

    /* JADX INFO: renamed from: a */
    public final MediaPlaybackService f35784a;

    /* JADX INFO: renamed from: b */
    public final C9803H f35785b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24474a f35786c;

    /* JADX INFO: renamed from: d */
    public List<? extends MediaEntity> f35787d;

    public C9819Y(MediaPlaybackService mediaPlaybackService, C9803H mediaItemGenerator, InterfaceC24474a mediaApi) {
        C19981l.m26525g(mediaItemGenerator, "mediaItemGenerator");
        C19981l.m26525g(mediaApi, "mediaApi");
        this.f35784a = mediaPlaybackService;
        this.f35785b = mediaItemGenerator;
        this.f35786c = mediaApi;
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
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m14140a(com.apple.android.music.mediaapi.models.MediaEntity r9, java.util.List r10, gi.AbstractC18775c r11) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9819Y.m14140a(com.apple.android.music.mediaapi.models.MediaEntity, java.util.List, gi.c):java.lang.Object");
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14141b(List list, AbstractC18775c abstractC18775c) throws Exception {
        C9805J c9805j;
        List arrayList;
        C9819Y c9819y;
        Bundle bundle;
        List list2;
        Iterator itM1378s;
        if (abstractC18775c instanceof C9805J) {
            c9805j = (C9805J) abstractC18775c;
            int i10 = c9805j.f35704h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9805j.f35704h = i10 - Integer.MIN_VALUE;
            } else {
                c9805j = new C9805J(this, abstractC18775c);
            }
        } else {
            c9805j = new C9805J(this, abstractC18775c);
        }
        Object objM14148i = c9805j.f35702f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9805j.f35704h;
        if (i11 != 0) {
            if (i11 == 1) {
                list = c9805j.f35698b;
                this = c9805j.f35697a;
                C8541r.m11034b(objM14148i);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bundle = c9805j.f35701e;
                itM1378s = c9805j.f35700d;
                arrayList = c9805j.f35699c;
                list2 = c9805j.f35698b;
                c9819y = c9805j.f35697a;
                C8541r.m11034b(objM14148i);
            }
            C25744w c25744w = (C25744w) objM14148i;
            if (c25744w != null) {
                arrayList.add(c25744w);
            }
            if (arrayList.size() != 6) {
                if (itM1378s.hasNext()) {
                    MediaEntity mediaEntity = (MediaEntity) itM1378s.next();
                    C9803H c9803h = c9819y.f35785b;
                    c9805j.f35697a = c9819y;
                    c9805j.f35698b = list2;
                    c9805j.f35699c = arrayList;
                    c9805j.f35700d = itM1378s;
                    c9805j.f35701e = bundle;
                    c9805j.f35704h = 2;
                    objM14148i = c9803h.m14137d(mediaEntity, bundle, list2, c9805j);
                }
            }
            arrayList.size();
            return arrayList;
        }
        C8541r.m11034b(objM14148i);
        Objects.toString(list);
        c9805j.f35697a = this;
        c9805j.f35698b = list;
        c9805j.f35704h = 1;
        objM14148i = m14148i(c9805j);
        MediaEntity[] mediaEntityArr = (MediaEntity[]) objM14148i;
        arrayList = new ArrayList();
        if (mediaEntityArr != null) {
            Bundle bundle2 = new Bundle(3);
            bundle2.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", 2);
            bundle2.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", this.f35784a.getString(R.string.recently_played));
            bundle2.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            c9819y = this;
            bundle = bundle2;
            list2 = list;
            itM1378s = C0748c.m1378s(mediaEntityArr);
            if (itM1378s.hasNext()) {
                MediaEntity mediaEntity2 = (MediaEntity) itM1378s.next();
                C9803H c9803h2 = c9819y.f35785b;
                c9805j.f35697a = c9819y;
                c9805j.f35698b = list2;
                c9805j.f35699c = arrayList;
                c9805j.f35700d = itM1378s;
                c9805j.f35701e = bundle;
                c9805j.f35704h = 2;
                objM14148i = c9803h2.m14137d(mediaEntity2, bundle, list2, c9805j);
            }
        }
        arrayList.size();
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final Serializable m14142c(String str, String str2, Continuation continuation) {
        C9806K c9806k;
        String str3;
        if (continuation instanceof C9806K) {
            c9806k = (C9806K) continuation;
            int i10 = c9806k.f35710f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9806k.f35710f = i10 - Integer.MIN_VALUE;
            } else {
                c9806k = new C9806K(this, continuation);
            }
        } else {
            c9806k = new C9806K(this, continuation);
        }
        Object obj = c9806k.f35708d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9806k.f35710f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                String[] strArr = (String[]) new C1723n("-").m2941h(2, str).toArray(new String[0]);
                if (strArr.length < 2) {
                    return null;
                }
                if (Integer.parseInt(strArr[0]) != 9) {
                    return new StorePlaybackQueueItemProvider.Builder(strArr[1]).playActivityFeatureName(str2).build();
                }
                String str4 = strArr[1];
                c9806k.f35705a = str2;
                c9806k.f35706b = strArr;
                c9806k.f35707c = str4;
                c9806k.f35710f = 1;
                Serializable serializableM14149j = m14149j(str4, c9806k);
                if (serializableM14149j == enumC18475a) {
                    return enumC18475a;
                }
                obj = serializableM14149j;
                str3 = str4;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = c9806k.f35707c;
                String[] strArr2 = c9806k.f35706b;
                str2 = c9806k.f35705a;
                C8541r.m11034b(obj);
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
    /* JADX INFO: renamed from: d */
    public final Serializable m14143d(String title, AbstractC18775c abstractC18775c) {
        C9807L c9807l;
        List<? extends MediaEntity> response;
        C9803H c9803h;
        C9803H c9803h2;
        Iterator<T> it;
        Object next;
        if (abstractC18775c instanceof C9807L) {
            c9807l = (C9807L) abstractC18775c;
            int i10 = c9807l.f35715e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9807l.f35715e = i10 - Integer.MIN_VALUE;
            } else {
                c9807l = new C9807L(this, abstractC18775c);
            }
        } else {
            c9807l = new C9807L(this, abstractC18775c);
        }
        Object objM14146g = c9807l.f35713c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9807l.f35715e;
        if (i11 == 0) {
            C8541r.m11034b(objM14146g);
            response = this.f35787d;
            c9803h = this.f35785b;
            if (response == null) {
                c9807l.f35711a = c9803h;
                c9807l.f35712b = title;
                c9807l.f35715e = 1;
                objM14146g = m14146g(c9807l);
                if (objM14146g == enumC18475a) {
                    return enumC18475a;
                }
                c9803h2 = c9803h;
            }
            c9803h.getClass();
            C19981l.m26525g(title, "title");
            C19981l.m26525g(response, "response");
            it = response.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (C19981l.m26521c(((MediaEntity) next).getTitle(), title)) {
                    return (MediaEntity) next;
                }
            }
            next = null;
            return (MediaEntity) next;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        title = c9807l.f35712b;
        c9803h2 = c9807l.f35711a;
        C8541r.m11034b(objM14146g);
        response = (List) objM14146g;
        c9803h = c9803h2;
        c9803h.getClass();
        C19981l.m26525g(title, "title");
        C19981l.m26525g(response, "response");
        it = response.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (C19981l.m26521c(((MediaEntity) next).getTitle(), title)) {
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
    /* JADX INFO: renamed from: e */
    public final java.io.Serializable m14144e(gi.AbstractC18775c r12, java.lang.String r13, java.util.List r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9819Y.m14144e(gi.c, java.lang.String, java.util.List):java.io.Serializable");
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
    /* JADX INFO: renamed from: f */
    public final java.io.Serializable m14145f(java.util.List r21, gi.AbstractC18775c r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9819Y.m14145f(java.util.List, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m14146g(AbstractC18775c abstractC18775c) {
        C9810O c9810o;
        C9819Y c9819y;
        List<? extends MediaEntity> list;
        if (abstractC18775c instanceof C9810O) {
            c9810o = (C9810O) abstractC18775c;
            int i10 = c9810o.f35740e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9810o.f35740e = i10 - Integer.MIN_VALUE;
            } else {
                c9810o = new C9810O(this, abstractC18775c);
            }
        } else {
            c9810o = new C9810O(this, abstractC18775c);
        }
        Object objM14138g = c9810o.f35738c;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9810o.f35740e;
        if (i11 == 0) {
            C8541r.m11034b(objM14138g);
            List<? extends MediaEntity> list2 = this.f35787d;
            if (list2 == null || list2.isEmpty()) {
                c9810o.f35736a = this;
                c9810o.f35737b = this;
                c9810o.f35740e = 1;
                objM14138g = this.f35785b.m14138g("radio", c9810o);
                if (objM14138g == obj) {
                    return obj;
                }
                c9819y = this;
            }
            list = this.f35787d;
            if (list == null) {
                return C10085x.f36819a;
            }
            return list;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c9810o.f35737b;
        c9819y = c9810o.f35736a;
        C8541r.m11034b(objM14138g);
        this.f35787d = (List) objM14138g;
        this = c9819y;
        list = this.f35787d;
        if (list == null) {
            return C10085x.f36819a;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.apple.android.music.mediaapi.models.Link[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.apple.android.music.mediaapi.models.Link[], java.io.Serializable] */
    /* JADX INFO: renamed from: h */
    public final Serializable m14147h(AbstractC18775c abstractC18775c) {
        C9811P c9811p;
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
        if (abstractC18775c instanceof C9811P) {
            c9811p = (C9811P) abstractC18775c;
            int i10 = c9811p.f35743c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9811p.f35743c = i10 - Integer.MIN_VALUE;
            } else {
                c9811p = new C9811P(this, abstractC18775c);
            }
        } else {
            c9811p = new C9811P(this, abstractC18775c);
        }
        Object objMo30640w = c9811p.f35741a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9811p.f35743c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30640w);
            Map mapM14318o = C10055G.m14318o(new Pair("platform", "auto"));
            c9811p.f35743c = 1;
            objMo30640w = this.f35786c.mo30640w(c9811p, "radio", mapM14318o);
            if (objMo30640w == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30640w);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30640w;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(Grouping.Relationship.TABS)) != null && (entities = relationship.getEntities()) != null && (mediaEntity2 = (MediaEntity) C10075n.m14363W(0, entities)) != null && (relationships2 = mediaEntity2.getRelationships()) != null && (relationship2 = relationships2.get("children")) != null && (entities2 = relationship2.getEntities()) != null) {
            int length = entities2.length;
            int i12 = 0;
            while (true) {
                mediaEntity3 = null;
                if (i12 >= length) {
                    break;
                }
                MediaEntity mediaEntity4 = entities2[i12];
                Attributes attributes2 = mediaEntity4.getAttributes();
                if (C19981l.m26521c(attributes2 != null ? attributes2.getEditorialElementKind() : null, "391")) {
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
    /* JADX INFO: renamed from: i */
    public final Serializable m14148i(AbstractC18775c abstractC18775c) {
        C9812Q c9812q;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9812Q) {
            c9812q = (C9812Q) abstractC18775c;
            int i10 = c9812q.f35746c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9812q.f35746c = i10 - Integer.MIN_VALUE;
            } else {
                c9812q = new C9812Q(this, abstractC18775c);
            }
        } else {
            c9812q = new C9812Q(this, abstractC18775c);
        }
        Object objMo30604d = c9812q.f35744a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9812q.f35746c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30604d);
            c9812q.f35746c = 1;
            objMo30604d = this.f35786c.mo30604d(C10086y.f36820a, c9812q);
            if (objMo30604d == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30604d);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30604d;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            new Integer(data.length);
        }
        if (mediaApiResponse != null) {
            return mediaApiResponse.getData();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Serializable m14149j(String str, AbstractC18775c abstractC18775c) {
        C9813S c9813s;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9813S) {
            c9813s = (C9813S) abstractC18775c;
            int i10 = c9813s.f35749c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9813s.f35749c = i10 - Integer.MIN_VALUE;
            } else {
                c9813s = new C9813S(this, abstractC18775c);
            }
        } else {
            c9813s = new C9813S(this, abstractC18775c);
        }
        Object objMo30601b0 = c9813s.f35747a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9813s.f35749c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objMo30601b0);
                InterfaceC24474a interfaceC24474a = this.f35786c;
                c9813s.f35749c = 1;
                objMo30601b0 = interfaceC24474a.mo30601b0(c9813s, "stations", str, C10086y.f36820a);
                if (objMo30601b0 == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objMo30601b0);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30601b0;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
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
    /* JADX INFO: renamed from: k */
    public final Serializable m14150k(MediaEntity mediaEntity, AbstractC18775c abstractC18775c) {
        C9814T c9814t;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        ArrayList arrayList;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9814T) {
            c9814t = (C9814T) abstractC18775c;
            int i10 = c9814t.f35753d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9814t.f35753d = i10 - Integer.MIN_VALUE;
            } else {
                c9814t = new C9814T(this, abstractC18775c);
            }
        } else {
            c9814t = new C9814T(this, abstractC18775c);
        }
        Object obj = c9814t.f35751b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9814t.f35753d;
        MediaEntity mediaEntity2 = null;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            ArrayList arrayList2 = new ArrayList();
            if (mediaEntity != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get(EditorialElement.Relationship.ROOM)) != null && (entities = relationship.getEntities()) != null) {
                MediaEntity mediaEntity3 = (MediaEntity) C10075n.m14359S(entities);
                String id2 = mediaEntity3 != null ? mediaEntity3.getId() : null;
                if (id2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c9814t.f35750a = arrayList2;
                    c9814t.f35753d = 1;
                    Object objMo30589R = this.f35786c.mo30589R(id2, "auto", linkedHashMap, c9814t);
                    if (objMo30589R == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objMo30589R;
                    arrayList = arrayList2;
                }
            }
            return arrayList2;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        arrayList = c9814t.f35750a;
        C8541r.m11034b(obj);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
            mediaEntity2 = (MediaEntity) C10075n.m14359S(data);
        }
        if (mediaEntity2 != null && (relationships2 = mediaEntity2.getRelationships()) != null && (relationship2 = relationships2.get("contents")) != null && (entities2 = relationship2.getEntities()) != null) {
            C10080s.m14401E(arrayList, entities2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[LOOP:0: B:34:0x00a3->B:36:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m14151l(List list, int i10, String str, AbstractC18775c abstractC18775c) throws Exception {
        C9815U c9815u;
        Bundle bundle;
        C9819Y c9819y;
        List list2;
        ArrayList arrayList;
        if (abstractC18775c instanceof C9815U) {
            c9815u = (C9815U) abstractC18775c;
            int i11 = c9815u.f35760g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9815u.f35760g = i11 - Integer.MIN_VALUE;
            } else {
                c9815u = new C9815U(this, abstractC18775c);
            }
        } else {
            c9815u = new C9815U(this, abstractC18775c);
        }
        Object objM14143d = c9815u.f35758e;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9815u.f35760g;
        if (i12 == 0) {
            C8541r.m11034b(objM14143d);
            Objects.toString(list);
            if (list.size() <= i10 + 1) {
                c9815u.f35754a = this;
                c9815u.f35755b = list;
                c9815u.f35756c = str;
                c9815u.f35760g = 1;
                objM14143d = m14143d(str, c9815u);
                if (objM14143d != obj) {
                }
            } else {
                c9815u.f35760g = 3;
                Object objM14145f = m14145f(list, c9815u);
                if (objM14145f != obj) {
                    return objM14145f;
                }
            }
            return obj;
        }
        if (i12 == 1) {
            str = c9815u.f35756c;
            list = c9815u.f35755b;
            this = c9815u.f35754a;
            C8541r.m11034b(objM14143d);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM14143d);
                return objM14143d;
            }
            Bundle bundle2 = c9815u.f35757d;
            list = c9815u.f35755b;
            c9819y = c9815u.f35754a;
            C8541r.m11034b(objM14143d);
            bundle = bundle2;
        }
        list2 = list;
        arrayList = new ArrayList();
        for (MediaEntity mediaEntity : (ArrayList) objM14143d) {
            bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", mediaEntity.getUrl());
            C9803H c9803h = c9819y.f35785b;
            String id2 = mediaEntity.getId();
            String title = mediaEntity.getTitle();
            String imageUrl = mediaEntity.getImageUrl();
            c9819y.f35785b.getClass();
            String strValueOf = String.valueOf(C9803H.m14130b(C13449BR.friendsSetting, C13449BR.friendsSetting, imageUrl));
            c9803h.getClass();
            arrayList.add(C9803H.m14131e(bundle, list2, id2, title, 2, 2, 0, strValueOf));
        }
        arrayList.size();
        return arrayList;
        MediaEntity mediaEntity2 = (MediaEntity) objM14143d;
        Bundle bundleM2287b = C1360f.m2287b(5, MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE);
        if (mediaEntity2 == null) {
            return new ArrayList();
        }
        c9815u.f35754a = this;
        c9815u.f35755b = list;
        c9815u.f35756c = str;
        c9815u.f35757d = bundleM2287b;
        c9815u.f35760g = 2;
        objM14143d = this.m14150k(mediaEntity2, c9815u);
        if (objM14143d != obj) {
            bundle = bundleM2287b;
            c9819y = this;
            list2 = list;
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", mediaEntity.getUrl());
                C9803H c9803h2 = c9819y.f35785b;
                String id3 = mediaEntity.getId();
                String title2 = mediaEntity.getTitle();
                String imageUrl2 = mediaEntity.getImageUrl();
                c9819y.f35785b.getClass();
                String strValueOf2 = String.valueOf(C9803H.m14130b(C13449BR.friendsSetting, C13449BR.friendsSetting, imageUrl2));
                c9803h2.getClass();
                arrayList.add(C9803H.m14131e(bundle, list2, id3, title2, 2, 2, 0, strValueOf2));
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
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m14152m(AbstractC18775c abstractC18775c, String str, List list) throws Exception {
        C9816V c9816v;
        C9819Y c9819y;
        Bundle bundle;
        if (abstractC18775c instanceof C9816V) {
            c9816v = (C9816V) abstractC18775c;
            int i10 = c9816v.f35767g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9816v.f35767g = i10 - Integer.MIN_VALUE;
            } else {
                c9816v = new C9816V(this, abstractC18775c);
            }
        } else {
            c9816v = new C9816V(this, abstractC18775c);
        }
        Object objM14143d = c9816v.f35765e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9816v.f35767g;
        if (i11 == 0) {
            C8541r.m11034b(objM14143d);
            c9816v.f35761a = this;
            c9816v.f35762b = list;
            c9816v.f35763c = str;
            c9816v.f35767g = 1;
            objM14143d = m14143d(str, c9816v);
            if (objM14143d != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            str = c9816v.f35763c;
            list = c9816v.f35762b;
            this = (C9819Y) c9816v.f35761a;
            C8541r.m11034b(objM14143d);
        } else if (i11 == 2) {
            bundle = c9816v.f35764d;
            str = c9816v.f35763c;
            list = c9816v.f35762b;
            c9819y = (C9819Y) c9816v.f35761a;
            C8541r.m11034b(objM14143d);
            C9803H c9803h = c9819y.f35785b;
            c9816v.f35761a = str;
            c9816v.f35762b = null;
            c9816v.f35763c = null;
            c9816v.f35764d = null;
            c9816v.f35767g = 3;
            objM14143d = c9803h.m14136c((ArrayList) objM14143d, bundle, list, c9816v);
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM14143d);
        }
        ArrayList arrayList = (ArrayList) objM14143d;
        arrayList.size();
        return arrayList;
        MediaEntity mediaEntity = (MediaEntity) objM14143d;
        Objects.toString(mediaEntity);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
        if (mediaEntity == null) {
            return new ArrayList();
        }
        c9816v.f35761a = this;
        c9816v.f35762b = list;
        c9816v.f35763c = str;
        c9816v.f35764d = bundle2;
        c9816v.f35767g = 2;
        objM14143d = this.m14150k(mediaEntity, c9816v);
        if (objM14143d != enumC18475a) {
            c9819y = this;
            bundle = bundle2;
            C9803H c9803h2 = c9819y.f35785b;
            c9816v.f35761a = str;
            c9816v.f35762b = null;
            c9816v.f35763c = null;
            c9816v.f35764d = null;
            c9816v.f35767g = 3;
            objM14143d = c9803h2.m14136c((ArrayList) objM14143d, bundle, list, c9816v);
        }
        return enumC18475a;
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
    /* JADX INFO: renamed from: n */
    public final java.lang.Object m14153n(int r22, gi.AbstractC18775c r23, java.util.List r24) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9819Y.m14153n(int, gi.c, java.util.List):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: o */
    public final Object m14154o(int i10, AbstractC18775c abstractC18775c, List list) throws Exception {
        C9818X c9818x;
        int i11;
        Object obj;
        List list2;
        String url;
        C25744w c25744w;
        C9819Y c9819y = this;
        int i12 = 1;
        if (abstractC18775c instanceof C9818X) {
            c9818x = (C9818X) abstractC18775c;
            int i13 = c9818x.f35782f;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c9818x.f35782f = i13 - Integer.MIN_VALUE;
            } else {
                c9818x = new C9818X(c9819y, abstractC18775c);
            }
        } else {
            c9818x = new C9818X(c9819y, abstractC18775c);
        }
        Object obj2 = c9818x.f35780d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i14 = c9818x.f35782f;
        int i15 = 2;
        if (i14 == 0) {
            C8541r.m11034b(obj2);
            c9818x.f35777a = c9819y;
            c9818x.f35778b = list;
            i11 = i10;
            c9818x.f35779c = i11;
            c9818x.f35782f = 1;
            Serializable serializableM14147h = c9819y.m14147h(c9818x);
            if (serializableM14147h != enumC18475a) {
                obj = serializableM14147h;
                list2 = list;
            }
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj2);
            return obj2;
        }
        int i16 = c9818x.f35779c;
        list2 = c9818x.f35778b;
        C9819Y c9819y2 = c9818x.f35777a;
        C8541r.m11034b(obj2);
        i11 = i16;
        c9819y = c9819y2;
        obj = obj2;
        Link[] linkArr = (Link[]) obj;
        int length = linkArr.length;
        Objects.toString(list2);
        String str = list2.size() > i11 + 1 ? (String) C2533x.m4042b(1, list2) : null;
        Bundle bundleM2287b = C1360f.m2287b(1, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT");
        ArrayList arrayList = new ArrayList();
        int length2 = linkArr.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length2) {
                url = null;
                break;
            }
            Link link = linkArr[i17];
            c9819y.f35785b.getClass();
            if (link == null) {
                c25744w = null;
            } else {
                Bundle bundle = new Bundle(bundleM2287b);
                bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", i12);
                bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", i15);
                bundle.putString("com.apple.android.music.CONTENT_BROWSABLE_URL", link.getUrl());
                String label = link.getLabel();
                if (label == null) {
                    label = "";
                }
                C25746y.a aVar = new C25746y.a();
                aVar.f89146a = label;
                String str2 = label;
                aVar.f89163r = Boolean.TRUE;
                aVar.f89164s = Boolean.FALSE;
                aVar.f89144I = bundle;
                C25746y c25746y = new C25746y(aVar);
                C25744w.c.a aVar2 = new C25744w.c.a();
                C6811m0 c6811m0 = C6811m0.f23115g;
                AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                C6809l0 c6809l0 = C6809l0.f23112e;
                List list3 = Collections.EMPTY_LIST;
                C25744w.f.a aVar3 = new C25744w.f.a();
                C25744w.h hVar = C25744w.h.f89030d;
                LinkedHashMap linkedHashMap = C9821b.f35790g;
                c25744w = new C25744w(C9803H.m14129a(C9821b.a.m14158c(str2), list2), new C25744w.d(aVar2), null, new C25744w.f(aVar3), c25746y, hVar);
            }
            if (c25744w != null) {
                arrayList.add(c25744w);
            }
            LinkedHashMap linkedHashMap2 = C9821b.f35790g;
            String label2 = link.getLabel();
            if (C19981l.m26521c(str, C9821b.a.m14158c(label2 != null ? label2 : ""))) {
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
        c9818x.f35777a = null;
        c9818x.f35778b = null;
        c9818x.f35782f = 2;
        Serializable serializableM14144e = c9819y.m14144e(c9818x, url, list2);
        return serializableM14144e == enumC18475a ? enumC18475a : serializableM14144e;
    }
}
