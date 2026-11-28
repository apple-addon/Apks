package p853rc;

import ai.C8541r;
import bi.C10077p;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.common.C11422B;
import com.apple.android.music.data.emoji.p584db.dao.C12327d;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.widget.PinsWidgetReceiver;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20638m;
import mc.C20609F;
import mc.C20634i;
import p053C9.C0589e;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p149Gj.C1708A;
import p292Nj.C4076S0;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p520Z2.AbstractC8116f0;

/* JADX INFO: renamed from: rc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22953k extends AbstractC20638m {

    /* JADX INFO: renamed from: c */
    public static final C22953k f76661c = new C22953k();

    /* JADX INFO: renamed from: d */
    public static final String f76662d = C22953k.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f76663e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f76664f;

    /* JADX INFO: renamed from: g */
    public static final Class<?> f76665g;

    /* JADX INFO: renamed from: h */
    public static volatile Object f76666h;

    static {
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d("pins-widget-cache");
        f76663e = aVarM6545d;
        f76664f = aVarM6545d;
        f76665g = PinsWidgetReceiver.class;
        C11422B c11422b = new C11422B();
        f76666h = C10086y.f36820a;
        c11422b.m15741b(new C12327d(5));
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: a */
    public final AbstractC4310e.a<String> mo27199a() {
        return f76664f;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: b */
    public final Class<?> mo27200b() {
        return f76665g;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: d */
    public final String mo27202d() {
        return f76662d;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: e */
    public final AbstractC8116f0 mo27203e() {
        return C22946d.f76633c;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: f */
    public final Object mo27204f(boolean z10, C20634i c20634i) {
        return m29269l(c20634i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r7 == r1) goto L31;
     */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m29266i(String str, AbstractC18775c abstractC18775c) {
        C22948f c22948f;
        if (abstractC18775c instanceof C22948f) {
            c22948f = (C22948f) abstractC18775c;
            int i10 = c22948f.f76644e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22948f.f76644e = i10 - Integer.MIN_VALUE;
            } else {
                c22948f = new C22948f(this, abstractC18775c);
            }
        } else {
            c22948f = new C22948f(this, abstractC18775c);
        }
        Object obj = c22948f.f76642c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22948f.f76644e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    str = c22948f.f76641b;
                    this = c22948f.f76640a;
                    C8541r.m11034b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c22948f.f76641b;
                    C22953k c22953k = c22948f.f76640a;
                    C8541r.m11034b(obj);
                }
                return f76666h.get(str);
            }
            C8541r.m11034b(obj);
            CollectionItemView collectionItemView = (CollectionItemView) f76666h.get(str);
            if (collectionItemView != null) {
                return collectionItemView;
            }
            C22949g c22949g = new C22949g(2, null);
            c22948f.f76640a = this;
            c22948f.f76641b = str;
            c22948f.f76644e = 1;
            if (C4076S0.m6185d(30000L, c22949g, c22948f) == enumC18475a) {
            }
            return enumC18475a;
            c22948f.f76640a = this;
            c22948f.f76641b = str;
            c22948f.f76644e = 2;
            Object objM29268k = this.m29268k(c22948f);
            if (objM29268k != enumC18475a) {
                objM29268k = Unit.f64582a;
            }
        } catch (Exception unused) {
            getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: j */
    public final ArrayList m29267j(List list) {
        String title;
        String collectionId;
        C20609F c20609f;
        String cloudId;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            f76661c.getClass();
            mediaEntity.getId();
            mediaEntity.getId();
            mediaEntity.getTitle();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                c20609f = null;
            } else {
                String str = !C1708A.m2860Q(title) ? title : null;
                if (str == null) {
                    c20609f = null;
                } else {
                    if (!(mediaEntity instanceof Song) || (cloudId = mediaEntity.getCloudId()) == null) {
                        collectionId = null;
                    } else {
                        CollectionItemView collectionItemView = (CollectionItemView) f76666h.get(cloudId);
                        collectionId = collectionItemView != null ? collectionItemView.getCollectionId() : null;
                    }
                    String id3 = mediaEntity.getId();
                    String imageUrl = mediaEntity.getImageUrl();
                    LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                    c20609f = new C20609F(id2, str, imageUrl, mediaEntity, false, mediaEntity.isExplicit(), id3, libraryAttributes != null ? Integer.valueOf(libraryAttributes.getPinAction()) : null, collectionId);
                }
            }
            if (c20609f != null) {
                arrayList.add(c20609f);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: k */
    public final Object m29268k(AbstractC18775c abstractC18775c) throws Exception {
        C22950h c22950h;
        C22953k c22953k;
        ArrayList<CollectionItemView> arrayList;
        LinkedHashMap linkedHashMap;
        String cloudId;
        if (abstractC18775c instanceof C22950h) {
            c22950h = (C22950h) abstractC18775c;
            int i10 = c22950h.f76650e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22950h.f76650e = i10 - Integer.MIN_VALUE;
            } else {
                c22950h = new C22950h(this, abstractC18775c);
            }
        } else {
            c22950h = new C22950h(this, abstractC18775c);
        }
        Object objM19376a = c22950h.f76648c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22950h.f76650e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC25927m<AbstractC10525l> libraryPins = new LibraryQueryHelper(false).getLibraryPins();
            c22950h.f76646a = this;
            c22950h.f76650e = 1;
            objM19376a = C15515P0.m19376a(libraryPins, c22950h);
            if (objM19376a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c22950h.f76646a;
            C8541r.m11034b(objM19376a);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = c22950h.f76647b;
            c22953k = c22950h.f76646a;
            C8541r.m11034b(objM19376a);
        }
        linkedHashMap = new LinkedHashMap();
        for (CollectionItemView collectionItemView : arrayList) {
            cloudId = C0589e.m1173i(collectionItemView).getCloudId();
            if (cloudId != null) {
                linkedHashMap.put(cloudId, collectionItemView);
            }
        }
        f76666h = linkedHashMap;
        c22953k.getClass();
        f76666h.size();
        return arrayList;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
        ArrayList arrayList2 = new ArrayList();
        int itemCount = abstractC10525l.getItemCount();
        for (int i12 = 0; i12 < itemCount; i12++) {
            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i12);
            C19981l.m26522d(itemAtIndex);
            arrayList2.add(itemAtIndex);
        }
        c22950h.f76646a = this;
        c22950h.f76647b = arrayList2;
        c22950h.f76650e = 2;
        if (this.m29270m(arrayList2, c22950h) != enumC18475a) {
            c22953k = this;
            arrayList = arrayList2;
            linkedHashMap = new LinkedHashMap();
            while (r1.hasNext()) {
                cloudId = C0589e.m1173i(collectionItemView).getCloudId();
                if (cloudId != null) {
                    linkedHashMap.put(cloudId, collectionItemView);
                }
            }
            f76666h = linkedHashMap;
            c22953k.getClass();
            f76666h.size();
            return arrayList;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: l */
    public final Serializable m29269l(AbstractC18775c abstractC18775c) {
        C22951i c22951i;
        Attributes attributes;
        if (abstractC18775c instanceof C22951i) {
            c22951i = (C22951i) abstractC18775c;
            int i10 = c22951i.f76653c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22951i.f76653c = i10 - Integer.MIN_VALUE;
            } else {
                c22951i = new C22951i(this, abstractC18775c);
            }
        } else {
            c22951i = new C22951i(this, abstractC18775c);
        }
        Object objM29268k = c22951i.f76651a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22951i.f76653c;
        if (i11 == 0) {
            C8541r.m11034b(objM29268k);
            if (!C1369o.m2323t()) {
                return C10085x.f36819a;
            }
            c22951i.f76653c = 1;
            objM29268k = m29268k(c22951i);
            if (objM29268k == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29268k);
        }
        List<CollectionItemView> list = (List) objM29268k;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (CollectionItemView collectionItemView : list) {
            f76661c.getClass();
            collectionItemView.getId();
            collectionItemView.getCollectionId();
            collectionItemView.getTitle();
            MediaEntity mediaEntityM1173i = C0589e.m1173i(collectionItemView);
            if (collectionItemView.getContentType() == 6 && collectionItemView.getImageUrl() != null && mediaEntityM1173i.getImageUrl() == null && (attributes = mediaEntityM1173i.getAttributes()) != null) {
                attributes.setArtwork(new Artwork((Integer) null, (Integer) null, collectionItemView.getImageUrl(), (String) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32763, (C19976g) null));
            }
            mediaEntityM1173i.setId(collectionItemView.getId());
            arrayList.add(mediaEntityM1173i);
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
    /* JADX INFO: renamed from: m */
    public final java.lang.Object m29270m(java.util.ArrayList r7, gi.AbstractC18775c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p853rc.C22952j
            if (r0 == 0) goto L13
            r0 = r8
            rc.j r0 = (p853rc.C22952j) r0
            int r1 = r0.f76660g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76660g = r1
            goto L18
        L13:
            rc.j r0 = new rc.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f76658e
            fi.a r8 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r0.f76660g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            M6.d r7 = r0.f76657d
            com.apple.android.music.model.CollectionItemView r1 = r0.f76656c
            java.util.Iterator r3 = r0.f76655b
            com.apple.android.medialibrary.library.MediaLibrary r4 = r0.f76654a
            ai.C8541r.m11034b(r6)
            goto L78
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            ai.C8541r.m11034b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.C10503a.m15114d0()
            if (r6 != 0) goto L46
            r7.size()
            kotlin.Unit r6 = kotlin.Unit.f64582a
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
            M6.d r7 = p259M6.C3651d.m5646a(r1)
            if (r7 == 0) goto L4c
            java.util.List r6 = p035Bd.C0354c.m568l(r7)
            zh.m r6 = r4.mo15093q(r6)
            r0.f76654a = r4
            r0.f76655b = r3
            r0.f76656c = r1
            r0.f76657d = r7
            r0.f76660g = r2
            java.lang.Object r6 = com.apple.android.music.utils.C15515P0.m19376a(r6, r0)
            if (r6 != r8) goto L78
            return r8
        L78:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.C19981l.m26524f(r6, r5)
            v6.a r6 = (p911v6.C23670a) r6
            java.util.Vector r6 = r6.m30043a(r7)
            if (r6 == 0) goto L4c
            r7 = 0
            java.lang.Object r6 = bi.C10083v.m14449e0(r7, r6)
            v6.a$a r6 = (p911v6.C23670a.a) r6
            if (r6 == 0) goto L4c
            java.lang.String r6 = r6.f79153b
            if (r6 == 0) goto L4c
            r1.setImageUrl(r6)
            goto L4c
        L96:
            kotlin.Unit r6 = kotlin.Unit.f64582a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p853rc.C22953k.m29270m(java.util.ArrayList, gi.c):java.lang.Object");
    }
}
