package p362rc;

import C9.C1012e;
import F9.o;
import Gj.A;
import O2.e;
import O2.h;
import Z2.AbstractC2753f0;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.common.B;
import com.apple.android.music.data.emoji.db.dao.d;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.P0;
import com.apple.android.music.widget.PinsWidgetReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p042bi.p;
import p042bi.x;
import p042bi.y;
import p129fi.a;
import p150gi.c;
import p263mc.AbstractC5494m;
import p263mc.C5490i;
import p263mc.F;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f74939c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f74940d = k.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f74941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f74942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f74943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Object f74944h;

    static {
        e.a<String> aVarD = h.d("pins-widget-cache");
        f74941e = aVarD;
        f74942f = aVarD;
        f74943g = PinsWidgetReceiver.class;
        B b10 = new B();
        f74944h = y.f36259a;
        b10.b(new d(5));
    }

    @Override // p263mc.AbstractC5494m
    public final e.a<String> a() {
        return f74942f;
    }

    @Override // p263mc.AbstractC5494m
    public final Class<?> b() {
        return f74943g;
    }

    @Override // p263mc.AbstractC5494m
    public final String d() {
        return f74940d;
    }

    @Override // p263mc.AbstractC5494m
    public final AbstractC2753f0 e() {
        return d.f74911c;
    }

    @Override // p263mc.AbstractC5494m
    public final Object f(boolean z10, C5490i c5490i) {
        return l(c5490i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r7 == r1) goto L31;
     */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r6, p150gi.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p362rc.f
            if (r0 == 0) goto L13
            r0 = r7
            rc.f r0 = (p362rc.f) r0
            int r1 = r0.f74922e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74922e = r1
            goto L18
        L13:
            rc.f r0 = new rc.f
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f74920c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f74922e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            java.lang.String r6 = r0.f74919b
            rc.k r5 = r0.f74918a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L73
            goto L76
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.String r6 = r0.f74919b
            rc.k r5 = r0.f74918a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L73
            goto L61
        L3e:
            p020ai.r.b(r7)
            java.lang.Object r7 = p362rc.k.f74944h
            java.lang.Object r7 = r7.get(r6)
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            if (r7 == 0) goto L4c
            return r7
        L4c:
            rc.g r7 = new rc.g     // Catch: java.lang.Exception -> L73
            r2 = 0
            r7.<init>(r4, r2)     // Catch: java.lang.Exception -> L73
            r0.f74918a = r5     // Catch: java.lang.Exception -> L73
            r0.f74919b = r6     // Catch: java.lang.Exception -> L73
            r0.f74922e = r3     // Catch: java.lang.Exception -> L73
            r2 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r7 = Nj.S0.d(r2, r7, r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L61
            goto L72
        L61:
            r0.f74918a = r5     // Catch: java.lang.Exception -> L73
            r0.f74919b = r6     // Catch: java.lang.Exception -> L73
            r0.f74922e = r4     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r5.k(r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L6e
            goto L70
        L6e:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L73
        L70:
            if (r7 != r1) goto L76
        L72:
            return r1
        L73:
            r5.getClass()
        L76:
            java.lang.Object r5 = p362rc.k.f74944h
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p362rc.k.i(java.lang.String, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    public final ArrayList j(List list) {
        String title;
        String collectionId;
        F f10;
        String cloudId;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            f74939c.getClass();
            mediaEntity.getId();
            mediaEntity.getId();
            mediaEntity.getTitle();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                f10 = null;
            } else {
                String str = !A.Q(title) ? title : null;
                if (str == null) {
                    f10 = null;
                } else {
                    if (!(mediaEntity instanceof Song) || (cloudId = mediaEntity.getCloudId()) == null) {
                        collectionId = null;
                    } else {
                        CollectionItemView collectionItemView = (CollectionItemView) f74944h.get(cloudId);
                        collectionId = collectionItemView != null ? collectionItemView.getCollectionId() : null;
                    }
                    String id3 = mediaEntity.getId();
                    String imageUrl = mediaEntity.getImageUrl();
                    LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                    f10 = new F(id2, str, imageUrl, mediaEntity, false, mediaEntity.isExplicit(), id3, libraryAttributes != null ? Integer.valueOf(libraryAttributes.getPinAction()) : null, collectionId);
                }
            }
            if (f10 != null) {
                arrayList.add(f10);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.Map] */
    public final Object k(c cVar) throws Exception {
        h hVar;
        k kVar;
        ArrayList<CollectionItemView> arrayList;
        LinkedHashMap linkedHashMap;
        String cloudId;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f74928e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f74928e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objA = hVar.f74926c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = hVar.f74928e;
        if (i11 == 0) {
            r.b(objA);
            m<l> libraryPins = new LibraryQueryHelper(false).getLibraryPins();
            hVar.f74924a = this;
            hVar.f74928e = 1;
            objA = P0.a(libraryPins, hVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            this = hVar.f74924a;
            r.b(objA);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = hVar.f74925b;
            kVar = hVar.f74924a;
            r.b(objA);
        }
        linkedHashMap = new LinkedHashMap();
        for (CollectionItemView collectionItemView : arrayList) {
            cloudId = C1012e.i(collectionItemView).getCloudId();
            if (cloudId != null) {
                linkedHashMap.put(cloudId, collectionItemView);
            }
        }
        f74944h = linkedHashMap;
        kVar.getClass();
        f74944h.size();
        return arrayList;
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        l lVar = (l) objA;
        ArrayList arrayList2 = new ArrayList();
        int itemCount = lVar.getItemCount();
        for (int i12 = 0; i12 < itemCount; i12++) {
            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i12);
            kotlin.jvm.internal.l.d(itemAtIndex);
            arrayList2.add(itemAtIndex);
        }
        hVar.f74924a = this;
        hVar.f74925b = arrayList2;
        hVar.f74928e = 2;
        if (this.m(arrayList2, hVar) != aVar) {
            kVar = this;
            arrayList = arrayList2;
            linkedHashMap = new LinkedHashMap();
            while (r1.hasNext()) {
                cloudId = C1012e.i(collectionItemView).getCloudId();
                if (cloudId != null) {
                    linkedHashMap.put(cloudId, collectionItemView);
                }
            }
            f74944h = linkedHashMap;
            kVar.getClass();
            f74944h.size();
            return arrayList;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable l(c cVar) {
        i iVar;
        Attributes attributes;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f74931c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f74931c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objK = iVar.f74929a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = iVar.f74931c;
        if (i11 == 0) {
            r.b(objK);
            if (!o.t()) {
                return x.f36258a;
            }
            iVar.f74931c = 1;
            objK = k(iVar);
            if (objK == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objK);
        }
        List<CollectionItemView> list = (List) objK;
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        for (CollectionItemView collectionItemView : list) {
            f74939c.getClass();
            collectionItemView.getId();
            collectionItemView.getCollectionId();
            collectionItemView.getTitle();
            MediaEntity mediaEntityI = C1012e.i(collectionItemView);
            if (collectionItemView.getContentType() == 6 && collectionItemView.getImageUrl() != null && mediaEntityI.getImageUrl() == null && (attributes = mediaEntityI.getAttributes()) != null) {
                attributes.setArtwork(new Artwork((Integer) null, (Integer) null, collectionItemView.getImageUrl(), (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32763, (C5263g) null));
            }
            mediaEntityI.setId(collectionItemView.getId());
            arrayList.add(mediaEntityI);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[LOOP:0: B:19:0x004c->B:38:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0075 -> B:26:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.util.ArrayList r7, p150gi.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p362rc.j
            if (r0 == 0) goto L13
            r0 = r8
            rc.j r0 = (p362rc.j) r0
            int r1 = r0.f74938g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74938g = r1
            goto L18
        L13:
            rc.j r0 = new rc.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f74936e
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f74938g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            M6.d r7 = r0.f74935d
            com.apple.android.music.model.CollectionItemView r1 = r0.f74934c
            java.util.Iterator r3 = r0.f74933b
            com.apple.android.medialibrary.library.MediaLibrary r4 = r0.f74932a
            p020ai.r.b(r6)
            goto L78
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 != 0) goto L46
            r7.size()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L46:
            java.util.Iterator r7 = r7.iterator()
            r4 = r6
            r3 = r7
        L4c:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r3.next()
            r1 = r6
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            M6.d r7 = M6.d.a(r1)
            if (r7 == 0) goto L4c
            java.util.List r6 = Bd.c.l(r7)
            zh.m r6 = r4.q(r6)
            r0.f74932a = r4
            r0.f74933b = r3
            r0.f74934c = r1
            r0.f74935d = r7
            r0.f74938g = r2
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r6 != r8) goto L78
            return r8
        L78:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r6, r5)
            v6.a r6 = (p434v6.a) r6
            java.util.Vector r6 = r6.a(r7)
            if (r6 == 0) goto L4c
            r7 = 0
            java.lang.Object r6 = p042bi.v.e0(r7, r6)
            v6.a$a r6 = (p434v6.a.C0853a) r6
            if (r6 == 0) goto L4c
            java.lang.String r6 = r6.f77396b
            if (r6 == 0) goto L4c
            r1.setImageUrl(r6)
            goto L4c
        L96:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p362rc.k.m(java.util.ArrayList, gi.c):java.lang.Object");
    }
}
