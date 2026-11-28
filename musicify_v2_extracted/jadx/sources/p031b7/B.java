package p031b7;

import F.C1093a;
import F9.o;
import Gj.n;
import N6.b;
import N6.d;
import N6.f;
import N6.g;
import N6.i;
import N6.j;
import Uf.E;
import Uf.l0;
import Uf.m0;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.utils.P0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p202ja.U;
import p509z3.C7059w;
import p509z3.y;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f35111c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPlaybackService f35112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f35113b;

    public B(MediaPlaybackService mediaPlaybackService, H mediaItemGenerator) {
        l.g(mediaItemGenerator, "mediaItemGenerator");
        this.f35112a = mediaPlaybackService;
        this.f35113b = mediaItemGenerator;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MediaLibrary mediaLibrary, c cVar) throws Exception {
        C3072j c3072j;
        if (cVar instanceof C3072j) {
            c3072j = (C3072j) cVar;
            int i10 = c3072j.f35294c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3072j.f35294c = i10 - Integer.MIN_VALUE;
            } else {
                c3072j = new C3072j(this, cVar);
            }
        } else {
            c3072j = new C3072j(this, cVar);
        }
        Object objA = c3072j.f35292a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3072j.f35294c;
        if (i11 == 0) {
            r.b(objA);
            f.a aVar2 = new f.a();
            aVar2.f13178c = g.a.Downloaded;
            aVar2.f13181f = false;
            m<Boolean> mVarP = mediaLibrary.p(new f(aVar2));
            c3072j.f35294c = 1;
            objA = P0.a(mVarP, c3072j);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        l.f(objA, "toSuspendable(...)");
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3073k c3073k;
        if (cVar instanceof C3073k) {
            c3073k = (C3073k) cVar;
            int i10 = c3073k.f35297c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3073k.f35297c = i10 - Integer.MIN_VALUE;
            } else {
                c3073k = new C3073k(this, cVar);
            }
        } else {
            c3073k = new C3073k(this, cVar);
        }
        Object objA = c3073k.f35295a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3073k.f35297c;
        if (i11 == 0) {
            r.b(objA);
            i.a aVar2 = new i.a();
            if (z10) {
                aVar2.f13178c = g.a.Downloaded;
            }
            m<Boolean> mVarP = mediaLibrary.p(aVar2.a());
            c3073k.f35297c = 1;
            objA = P0.a(mVarP, c3073k);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        l.f(objA, "toSuspendable(...)");
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3074l c3074l;
        if (cVar instanceof C3074l) {
            c3074l = (C3074l) cVar;
            int i10 = c3074l.f35300c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3074l.f35300c = i10 - Integer.MIN_VALUE;
            } else {
                c3074l = new C3074l(this, cVar);
            }
        } else {
            c3074l = new C3074l(this, cVar);
        }
        Object objA = c3074l.f35298a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3074l.f35300c;
        if (i11 == 0) {
            r.b(objA);
            f.a aVar2 = new f.a();
            if (z10) {
                aVar2.f13178c = g.a.Downloaded;
            }
            m<Boolean> mVarP = mediaLibrary.p(new f(aVar2));
            c3074l.f35300c = 1;
            objA = P0.a(mVarP, c3074l);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        l.f(objA, "toSuspendable(...)");
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Serializable d(com.apple.android.medialibrary.results.l lVar, String str, int i10, List list, c cVar) throws Exception {
        C3075m c3075m;
        ArrayList arrayList;
        Object obj;
        y.a aVar;
        ArrayList arrayList2;
        List list2;
        Uri uri;
        B b10 = this;
        com.apple.android.medialibrary.results.l lVar2 = lVar;
        boolean z10 = true;
        if (cVar instanceof C3075m) {
            c3075m = (C3075m) cVar;
            int i11 = c3075m.f35309j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3075m.f35309j = i11 - Integer.MIN_VALUE;
            } else {
                c3075m = new C3075m(b10, cVar);
            }
        } else {
            c3075m = new C3075m(b10, cVar);
        }
        Object obj2 = c3075m.f35307g;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i12 = c3075m.f35309j;
        int i13 = 0;
        if (i12 == 0) {
            r.b(obj2);
            if (lVar2 == null || lVar2.getItemCount() == 0) {
                return new ArrayList();
            }
            y.a aVar3 = new y.a();
            Bundle bundle = new Bundle(4);
            bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", i10);
            bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", i10);
            if (str != null) {
                bundle.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", str);
            }
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            aVar3.f87201I = bundle;
            ArrayList arrayList3 = new ArrayList(lVar2.getItemCount());
            LinkedHashMap linkedHashMap = C3064b.f35243g;
            arrayList = new ArrayList();
            int itemCount = lVar2.getItemCount();
            for (int i14 = 0; i14 < itemCount; i14++) {
                arrayList.add(lVar2.getItemAtIndex(i14));
            }
            CollectionItemView[] collectionItemViewArr = (CollectionItemView[]) arrayList.toArray(new CollectionItemView[0]);
            c3075m.f35301a = b10;
            c3075m.f35302b = lVar2;
            c3075m.f35303c = list;
            c3075m.f35304d = aVar3;
            c3075m.f35305e = arrayList3;
            c3075m.f35306f = arrayList;
            c3075m.f35309j = 1;
            Object objG = b10.g(collectionItemViewArr, c3075m);
            if (objG == aVar2) {
                return aVar2;
            }
            obj = objG;
            aVar = aVar3;
            arrayList2 = arrayList3;
            list2 = list;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList4 = c3075m.f35306f;
            ArrayList arrayList5 = c3075m.f35305e;
            y.a aVar4 = c3075m.f35304d;
            list2 = c3075m.f35303c;
            com.apple.android.medialibrary.results.l lVar3 = c3075m.f35302b;
            B b11 = c3075m.f35301a;
            r.b(obj2);
            arrayList = arrayList4;
            b10 = b11;
            aVar = aVar4;
            arrayList2 = arrayList5;
            lVar2 = lVar3;
            obj = obj2;
        }
        List list3 = (List) obj;
        int size = arrayList.size();
        while (i13 < size) {
            CollectionItemView collectionItemView = (CollectionItemView) arrayList.get(i13);
            int contentType = collectionItemView.getContentType();
            boolean zIsFolder = collectionItemView.isFolder();
            H h3 = b10.f35113b;
            boolean z11 = z10;
            String str2 = collectionItemView.getContentType() + "-" + collectionItemView.getPersistentId();
            h3.getClass();
            String strA = H.a(str2, list2);
            aVar = aVar;
            aVar.f87203a = collectionItemView.getTitle();
            aVar.f87208f = collectionItemView.getSubTitle();
            aVar.f87219r = Boolean.valueOf(zIsFolder);
            aVar.f87220s = Boolean.TRUE;
            if (contentType != 6) {
                String str3 = (String) list3.get(i13);
                if (str3 == null) {
                    str3 = "";
                }
                uri = Uri.parse(str3);
            } else {
                uri = null;
            }
            aVar.f87215n = uri;
            y yVar = new y(aVar);
            C7059w.c.a aVar5 = new C7059w.c.a();
            m0 m0Var = m0.f22823g;
            E.b bVar = E.f22670b;
            l0 l0Var = l0.f22820e;
            List list4 = Collections.EMPTY_LIST;
            l0 l0Var2 = l0.f22820e;
            arrayList2.add(new C7059w(strA, new C7059w.d(aVar5), null, new C7059w.f(new C7059w.f.a()), yVar, C7059w.h.f87090d));
            i13++;
            z10 = z11;
        }
        lVar2.release();
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(String str, String str2, boolean z10, Continuation continuation) throws Exception {
        C3076n c3076n;
        if (continuation instanceof C3076n) {
            c3076n = (C3076n) continuation;
            int i10 = c3076n.f35314e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3076n.f35314e = i10 - Integer.MIN_VALUE;
            } else {
                c3076n = new C3076n(this, continuation);
            }
        } else {
            c3076n = new C3076n(this, continuation);
        }
        Object objA = c3076n.f35312c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3076n.f35314e;
        try {
            if (i11 == 0) {
                r.b(objA);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    if ("songs".equals(str)) {
                        return new LibraryCollectionPlaybackQueueItemProvider.Builder(1, 0L).shuffleMode(1).playActivityFeatureName(str2).build();
                    }
                    if ("downloaded_music".equals(str)) {
                        return new LibraryCollectionPlaybackQueueItemProvider.Builder(1, 0L).shuffleMode(1).filterOfflineContent(true).playActivityFeatureName(str2).build();
                    }
                    String[] strArr = (String[]) new n("-").h(2, str).toArray(new String[0]);
                    String str3 = strArr[0];
                    String str4 = strArr[1];
                    if (strArr.length >= 2) {
                        int i12 = Integer.parseInt(str3);
                        long j10 = Long.parseLong(strArr[1]);
                        if (i12 == 6) {
                            return new LibraryCollectionPlaybackQueueItemProvider.Builder(i12, j10).filterSubType(1).shuffleMode(1).filterOfflineContent(z10).playActivityFeatureName(str2).build();
                        }
                        m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(o.h(i12, j10), null);
                        c3076n.f35310a = str2;
                        c3076n.f35311b = z10;
                        c3076n.f35314e = 1;
                        objA = P0.a(mVarC, c3076n);
                        if (objA == aVar) {
                            return aVar;
                        }
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c3076n.f35311b;
            str2 = c3076n.f35310a;
            r.b(objA);
            l.f(objA, "toSuspendable(...)");
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
            try {
                if (lVar.getItemCount() <= 0 || lVar.getItemAtIndex(0) == null) {
                    return null;
                }
                return new LibraryItemPlaybackQueueItemProvider.Builder(lVar.getItemAtIndex(0)).filterOfflineContent(z10).playActivityFeatureName(str2).build();
            } finally {
                lVar.release();
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(MediaLibrary mediaLibrary, int i10, c cVar) throws Exception {
        C3077o c3077o;
        if (cVar instanceof C3077o) {
            c3077o = (C3077o) cVar;
            int i11 = c3077o.f35317c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3077o.f35317c = i11 - Integer.MIN_VALUE;
            } else {
                c3077o = new C3077o(this, cVar);
            }
        } else {
            c3077o = new C3077o(this, cVar);
        }
        Object objA = c3077o.f35315a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i12 = c3077o.f35317c;
        if (i12 == 0) {
            r.b(objA);
            N6.a.b bVar = new N6.a.b();
            bVar.b(N6.a.EnumC0127a.ALBUM);
            bVar.b(N6.a.EnumC0127a.COMPILATION);
            bVar.e(g.c.MediaTypeSong);
            N6.l.a aVar2 = N6.l.a.BY_RECENTLY_ADDED;
            N6.l.b bVar2 = N6.l.b.DESCENDING_ORDER;
            bVar.f13176a = new N6.l(aVar2, bVar2);
            bVar.f13177b = new j(i10);
            i.a aVar3 = new i.a();
            aVar3.f13176a = new N6.l(aVar2, bVar2);
            aVar3.f13177b = new j(i10);
            aVar3.f13197p = true;
            aVar3.f13195n = true;
            C1093a c1093a = new C1093a(2);
            c1093a.put(MediaLibrary.e.EntityTypeAlbum, bVar.a());
            c1093a.put(MediaLibrary.e.EntityTypeContainer, aVar3.a());
            m<com.apple.android.medialibrary.results.l> mVarJ = mediaLibrary.j(c1093a);
            c3077o.f35317c = 1;
            objA = P0.a(mVarJ, c3077o);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        l.f(objA, "toSuspendable(...)");
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0126  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f0 -> B:61:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0112 -> B:55:0x0113). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(com.apple.android.music.model.CollectionItemView[] r9, p150gi.c r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.B.g(com.apple.android.music.model.CollectionItemView[], gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ba, code lost:
    
        if (r10 == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable h(java.util.List r8, com.apple.android.medialibrary.library.MediaLibrary r9, p150gi.c r10) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p031b7.C3079q
            if (r0 == 0) goto L14
            r0 = r10
            b7.q r0 = (p031b7.C3079q) r0
            int r1 = r0.f35331e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f35331e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            b7.q r0 = new b7.q
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f35329c
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35331e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            p020ai.r.b(r10)     // Catch: java.lang.NumberFormatException -> Lc0
            goto Lbd
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            b7.B r7 = r6.f35328b
            java.util.List r8 = r6.f35327a
            java.util.List r8 = (java.util.List) r8
            p020ai.r.b(r10)     // Catch: java.lang.NumberFormatException -> Lc0
        L3e:
            r1 = r7
            r5 = r8
            goto La5
        L41:
            p020ai.r.b(r10)
            int r10 = r8.size()
            int r10 = r10 - r3
            java.lang.Object r10 = r8.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            Gj.n r1 = new Gj.n
            java.lang.String r4 = "-"
            r1.<init>(r4)
            java.util.List r10 = r1.h(r2, r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.Object[] r10 = r10.toArray(r1)
            java.lang.String[] r10 = (java.lang.String[]) r10
            int r1 = r10.length
            if (r1 >= r2) goto L6e
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L6e:
            r10 = r10[r3]     // Catch: java.lang.NumberFormatException -> Lc0
            long r4 = java.lang.Long.parseLong(r10)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$b r10 = new N6.a$b     // Catch: java.lang.NumberFormatException -> Lc0
            r10.<init>()     // Catch: java.lang.NumberFormatException -> Lc0
            N6.g$c r1 = N6.g.c.MediaTypeSong     // Catch: java.lang.NumberFormatException -> Lc0
            r10.e(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$a r1 = N6.a.EnumC0127a.ALBUM     // Catch: java.lang.NumberFormatException -> Lc0
            r10.d(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION     // Catch: java.lang.NumberFormatException -> Lc0
            r10.b(r1)     // Catch: java.lang.NumberFormatException -> Lc0
            r1 = 6
            M6.d r1 = F9.o.h(r1, r4)     // Catch: java.lang.NumberFormatException -> Lc0
            N6.g r10 = r10.a()     // Catch: java.lang.NumberFormatException -> Lc0
            zh.m r9 = r9.t(r1, r10)     // Catch: java.lang.NumberFormatException -> Lc0
            r10 = r8
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35327a = r10     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35328b = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35331e = r3     // Catch: java.lang.NumberFormatException -> Lc0
            java.lang.Object r10 = com.apple.android.music.utils.P0.a(r9, r6)     // Catch: java.lang.NumberFormatException -> Lc0
            if (r10 != r0) goto L3e
            goto Lbc
        La5:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r10, r7)     // Catch: java.lang.NumberFormatException -> Lc0
            com.apple.android.medialibrary.results.l r10 = (com.apple.android.medialibrary.results.l) r10     // Catch: java.lang.NumberFormatException -> Lc0
            r7 = 0
            r6.f35327a = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35328b = r7     // Catch: java.lang.NumberFormatException -> Lc0
            r6.f35331e = r2     // Catch: java.lang.NumberFormatException -> Lc0
            r3 = 0
            r4 = 2
            r2 = r10
            java.io.Serializable r10 = r1.d(r2, r3, r4, r5, r6)     // Catch: java.lang.NumberFormatException -> Lc0
            if (r10 != r0) goto Lbd
        Lbc:
            return r0
        Lbd:
            java.util.ArrayList r10 = (java.util.ArrayList) r10     // Catch: java.lang.NumberFormatException -> Lc0
            return r10
        Lc0:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.B.h(java.util.List, com.apple.android.medialibrary.library.MediaLibrary, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x011d  */
    /* JADX WARN: Code duplicated, block: B:38:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object i(List list, int i10, MediaLibrary mediaLibrary, c cVar) throws Exception {
        r rVar;
        int i11;
        Object obj;
        List list2;
        List list3;
        MediaLibrary mediaLibrary2;
        int i12;
        B b10;
        boolean z10;
        boolean zBooleanValue;
        Serializable serializableJ;
        ArrayList arrayList;
        B b11 = this;
        MediaLibrary mediaLibrary3 = mediaLibrary;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i13 = rVar.f35339h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                rVar.f35339h = i13 - Integer.MIN_VALUE;
            } else {
                rVar = new r(b11, cVar);
            }
        } else {
            rVar = new r(b11, cVar);
        }
        Object obj2 = rVar.f35337f;
        a aVar = a.COROUTINE_SUSPENDED;
        int i14 = rVar.f35339h;
        if (i14 == 0) {
            r.b(obj2);
            Objects.toString(list);
            rVar.f35332a = b11;
            rVar.f35333b = list;
            rVar.f35334c = mediaLibrary3;
            i11 = i10;
            rVar.f35335d = i11;
            rVar.f35339h = 1;
            Object objC = b11.c(mediaLibrary3, true, rVar);
            if (objC != aVar) {
                obj = objC;
                list2 = list;
            }
            return aVar;
        }
        if (i14 == 1) {
            int i15 = rVar.f35335d;
            mediaLibrary3 = rVar.f35334c;
            list2 = rVar.f35333b;
            B b12 = rVar.f35332a;
            r.b(obj2);
            i11 = i15;
            b11 = b12;
            obj = obj2;
        } else {
            if (i14 != 2) {
                if (i14 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj2);
                return obj2;
            }
            z10 = rVar.f35336e;
            i12 = rVar.f35335d;
            mediaLibrary2 = rVar.f35334c;
            List list4 = rVar.f35333b;
            B b13 = rVar.f35332a;
            r.b(obj2);
            list3 = list4;
            b10 = b13;
        }
        zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list3.size() > i12) {
            rVar.f35332a = null;
            rVar.f35333b = null;
            rVar.f35334c = null;
            rVar.f35339h = 3;
            serializableJ = b10.j(list3, i12 + 1, mediaLibrary2, rVar);
            if (serializableJ != aVar) {
                return aVar;
            }
            return serializableJ;
        }
        arrayList = new ArrayList();
        if (!zBooleanValue) {
            H h3 = b10.f35113b;
            String string = b10.f35112a.getString(R.string.playlists);
            h3.getClass();
            arrayList.add(H.e(null, list3, "playlists", string, 1, 1, 0, null));
        }
        if (!z10) {
            H h10 = b10.f35113b;
            MediaPlaybackService mediaPlaybackService = b10.f35112a;
            String string2 = mediaPlaybackService.getString(R.string.artists);
            h10.getClass();
            arrayList.add(H.e(null, list3, Relationship.ARTISTS_RELATIONSHIP_KEY, string2, 1, 1, 0, null));
            String string3 = mediaPlaybackService.getString(R.string.albums);
            H h11 = b10.f35113b;
            h11.getClass();
            arrayList.add(H.e(null, list3, Relationship.ALBUMS_RELATIONSHIP_KEY, string3, 1, 1, 0, null));
            String string4 = mediaPlaybackService.getString(R.string.songs);
            h11.getClass();
            arrayList.add(H.e(null, list3, "songs", string4, 1, 1, 0, null));
        }
        return arrayList;
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        rVar.f35332a = b11;
        rVar.f35333b = list2;
        rVar.f35334c = mediaLibrary3;
        rVar.f35335d = i11;
        rVar.f35336e = zBooleanValue2;
        rVar.f35339h = 2;
        Object objB = b11.b(mediaLibrary3, true, rVar);
        if (objB != aVar) {
            list3 = list2;
            mediaLibrary2 = mediaLibrary3;
            i12 = i11;
            obj2 = objB;
            b10 = b11;
            z10 = zBooleanValue2;
            zBooleanValue = ((Boolean) obj2).booleanValue();
            if (list3.size() > i12) {
                arrayList = new ArrayList();
                if (!zBooleanValue) {
                    H h12 = b10.f35113b;
                    String string5 = b10.f35112a.getString(R.string.playlists);
                    h12.getClass();
                    arrayList.add(H.e(null, list3, "playlists", string5, 1, 1, 0, null));
                }
                if (!z10) {
                    H h13 = b10.f35113b;
                    MediaPlaybackService mediaPlaybackService2 = b10.f35112a;
                    String string6 = mediaPlaybackService2.getString(R.string.artists);
                    h13.getClass();
                    arrayList.add(H.e(null, list3, Relationship.ARTISTS_RELATIONSHIP_KEY, string6, 1, 1, 0, null));
                    String string7 = mediaPlaybackService2.getString(R.string.albums);
                    H h14 = b10.f35113b;
                    h14.getClass();
                    arrayList.add(H.e(null, list3, Relationship.ALBUMS_RELATIONSHIP_KEY, string7, 1, 1, 0, null));
                    String string8 = mediaPlaybackService2.getString(R.string.songs);
                    h14.getClass();
                    arrayList.add(H.e(null, list3, "songs", string8, 1, 1, 0, null));
                }
                return arrayList;
            }
            rVar.f35332a = null;
            rVar.f35333b = null;
            rVar.f35334c = null;
            rVar.f35339h = 3;
            serializableJ = b10.j(list3, i12 + 1, mediaLibrary2, rVar);
            if (serializableJ != aVar) {
                return serializableJ;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fd A[PHI: r1 r4
      0x00fd: PHI (r1v3 b7.B) = (r1v2 b7.B), (r1v4 b7.B), (r1v10 b7.B) binds: [B:46:0x00e2, B:38:0x00be, B:27:0x0088] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r4v2 com.apple.android.medialibrary.library.MediaLibrary) = 
      (r4v1 com.apple.android.medialibrary.library.MediaLibrary)
      (r4v3 com.apple.android.medialibrary.library.MediaLibrary)
      (r4v5 com.apple.android.medialibrary.library.MediaLibrary)
     binds: [B:46:0x00e2, B:38:0x00be, B:27:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable j(List list, int i10, MediaLibrary mediaLibrary, c cVar) throws Exception {
        C3080s c3080s;
        B b10;
        MediaLibrary mediaLibrary2;
        String str;
        B b11;
        Object objP;
        ArrayList arrayList;
        if (cVar instanceof C3080s) {
            c3080s = (C3080s) cVar;
            int i11 = c3080s.f35345f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3080s.f35345f = i11 - Integer.MIN_VALUE;
            } else {
                c3080s = new C3080s(this, cVar);
            }
        } else {
            c3080s = new C3080s(this, cVar);
        }
        C3080s c3080s2 = c3080s;
        Object obj = c3080s2.f35343d;
        a aVar = a.COROUTINE_SUSPENDED;
        int i12 = c3080s2.f35345f;
        if (i12 == 0) {
            r.b(obj);
            String str2 = (String) v.l0(list);
            list.toString();
            int iHashCode = str2.hashCode();
            if (iHashCode == -1865828127) {
                b10 = this;
                mediaLibrary2 = mediaLibrary;
                if (str2.equals("playlists")) {
                    c3080s2.f35340a = b10;
                    c3080s2.f35341b = list;
                    c3080s2.f35342c = str2;
                    c3080s2.f35345f = 1;
                    Object objN = b10.n(list, mediaLibrary2, true, c3080s2);
                    if (objN != aVar) {
                        obj = objN;
                        str = str2;
                        b11 = b10;
                        arrayList = (ArrayList) obj;
                    }
                } else {
                    c3080s2.f35340a = b10;
                    c3080s2.f35341b = list;
                    c3080s2.f35342c = str2;
                    c3080s2.f35345f = 4;
                    objP = b10.p(list, mediaLibrary2, true, c3080s2);
                    if (objP != aVar) {
                        obj = objP;
                        str = str2;
                        b11 = b10;
                        arrayList = (ArrayList) obj;
                    }
                }
            } else if (iHashCode == -1415163932) {
                b10 = this;
                mediaLibrary2 = mediaLibrary;
                if (str2.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) {
                    c3080s2.f35340a = b10;
                    c3080s2.f35341b = list;
                    c3080s2.f35342c = str2;
                    c3080s2.f35345f = 3;
                    Object objL = b10.l(list, mediaLibrary2, true, c3080s2);
                    if (objL != aVar) {
                        obj = objL;
                        str = str2;
                        b11 = b10;
                        arrayList = (ArrayList) obj;
                    }
                } else {
                    c3080s2.f35340a = b10;
                    c3080s2.f35341b = list;
                    c3080s2.f35342c = str2;
                    c3080s2.f35345f = 4;
                    objP = b10.p(list, mediaLibrary2, true, c3080s2);
                    if (objP != aVar) {
                        obj = objP;
                        str = str2;
                        b11 = b10;
                        arrayList = (ArrayList) obj;
                    }
                }
            } else if (iHashCode == -732362228 && str2.equals(Relationship.ARTISTS_RELATIONSHIP_KEY)) {
                c3080s2.f35340a = this;
                c3080s2.f35341b = list;
                c3080s2.f35342c = str2;
                c3080s2.f35345f = 2;
                Object objM = m(list, i10, mediaLibrary, true, c3080s2);
                if (objM != aVar) {
                    obj = objM;
                    str = str2;
                    b11 = this;
                    arrayList = (ArrayList) obj;
                }
            } else {
                b10 = this;
                mediaLibrary2 = mediaLibrary;
                c3080s2.f35340a = b10;
                c3080s2.f35341b = list;
                c3080s2.f35342c = str2;
                c3080s2.f35345f = 4;
                objP = b10.p(list, mediaLibrary2, true, c3080s2);
                if (objP != aVar) {
                    obj = objP;
                    str = str2;
                    b11 = b10;
                    arrayList = (ArrayList) obj;
                }
            }
            return aVar;
        }
        if (i12 == 1) {
            str = c3080s2.f35342c;
            list = c3080s2.f35341b;
            b11 = c3080s2.f35340a;
            r.b(obj);
            arrayList = (ArrayList) obj;
        } else if (i12 == 2) {
            str = c3080s2.f35342c;
            list = c3080s2.f35341b;
            b11 = c3080s2.f35340a;
            r.b(obj);
            arrayList = (ArrayList) obj;
        } else if (i12 == 3) {
            str = c3080s2.f35342c;
            list = c3080s2.f35341b;
            b11 = c3080s2.f35340a;
            r.b(obj);
            arrayList = (ArrayList) obj;
        } else {
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3080s2.f35342c;
            list = c3080s2.f35341b;
            b11 = c3080s2.f35340a;
            r.b(obj);
            arrayList = (ArrayList) obj;
        }
        List list2 = list;
        if (!l.c(str, "songs")) {
            return arrayList;
        }
        H h3 = b11.f35113b;
        String string = b11.f35112a.getString(R.string.library_filter_all_songs);
        l.f(string, "getString(...)");
        ArrayList arrayListP = p042bi.o.p(H.f(h3, list2, "downloaded_music", string, new Integer(R.drawable.button_icon_shuffle), BR.hasVariation));
        arrayListP.addAll(arrayList);
        return arrayListP;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object k(int i10, c cVar, List list) {
        C3081t c3081t;
        ArrayList arrayList;
        List list2;
        MediaLibrary mediaLibrary;
        boolean zBooleanValue;
        Object objA;
        B b10;
        ArrayList arrayList2;
        boolean z10;
        boolean zBooleanValue2;
        Object objB;
        ArrayList arrayList3;
        boolean z11;
        B b11;
        boolean zBooleanValue3;
        MediaPlaybackService mediaPlaybackService;
        H h3;
        if (cVar instanceof C3081t) {
            c3081t = (C3081t) cVar;
            int i11 = c3081t.f35354j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3081t.f35354j = i11 - Integer.MIN_VALUE;
            } else {
                c3081t = new C3081t(this, cVar);
            }
        } else {
            c3081t = new C3081t(this, cVar);
        }
        C3081t c3081t2 = c3081t;
        Object objC = c3081t2.f35352g;
        a aVar = a.COROUTINE_SUSPENDED;
        switch (c3081t2.f35354j) {
            case 0:
                r.b(objC);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
                    return new ArrayList();
                }
                if (i10 < list.size()) {
                    String str = (String) list.get(i10);
                    switch (str.hashCode()) {
                        case -1991616995:
                            if (str.equals("offline_content")) {
                                c3081t2.f35354j = 8;
                                Object objI = i(list, i10 + 1, mediaLibraryD0, c3081t2);
                                if (objI != aVar) {
                                    return objI;
                                }
                            }
                            return new ArrayList();
                        case -1865828127:
                            if (str.equals("playlists")) {
                                c3081t2.f35354j = 4;
                                Object objN = n(list, mediaLibraryD0, false, c3081t2);
                                if (objN != aVar) {
                                    return objN;
                                }
                            }
                            return new ArrayList();
                        case -1415163932:
                            if (str.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) {
                                c3081t2.f35354j = 6;
                                Object objL = l(list, mediaLibraryD0, false, c3081t2);
                                if (objL != aVar) {
                                    return objL;
                                }
                            }
                            return new ArrayList();
                        case -732362228:
                            if (str.equals(Relationship.ARTISTS_RELATIONSHIP_KEY)) {
                                c3081t2.f35354j = 5;
                                Object objM = m(list, i10 + 1, mediaLibraryD0, false, c3081t2);
                                if (objM != aVar) {
                                    return objM;
                                }
                            }
                            return new ArrayList();
                        case 140963625:
                            if (str.equals("recently_added")) {
                                c3081t2.f35354j = 7;
                                Object objO = o(list, mediaLibraryD0, c3081t2);
                                if (objO != aVar) {
                                    return objO;
                                }
                            }
                            return new ArrayList();
                        default:
                            return new ArrayList();
                    }
                }
                arrayList = new ArrayList();
                c3081t2.f35346a = this;
                c3081t2.f35347b = list;
                c3081t2.f35348c = mediaLibraryD0;
                c3081t2.f35349d = arrayList;
                c3081t2.f35354j = 1;
                objC = c(mediaLibraryD0, false, c3081t2);
                if (objC != aVar) {
                    list2 = list;
                    mediaLibrary = mediaLibraryD0;
                    zBooleanValue = ((Boolean) objC).booleanValue();
                    c3081t2.f35346a = this;
                    c3081t2.f35347b = list2;
                    c3081t2.f35348c = mediaLibrary;
                    c3081t2.f35349d = arrayList;
                    c3081t2.f35350e = zBooleanValue;
                    c3081t2.f35354j = 2;
                    objA = this.a(mediaLibrary, c3081t2);
                    if (objA != aVar) {
                        b10 = this;
                        arrayList2 = arrayList;
                        z10 = zBooleanValue;
                        objC = objA;
                        zBooleanValue2 = ((Boolean) objC).booleanValue();
                        c3081t2.f35346a = b10;
                        c3081t2.f35347b = list2;
                        c3081t2.f35348c = arrayList2;
                        c3081t2.f35349d = null;
                        c3081t2.f35350e = z10;
                        c3081t2.f35351f = zBooleanValue2;
                        c3081t2.f35354j = 3;
                        objB = b10.b(mediaLibrary, false, c3081t2);
                        if (objB != aVar) {
                            arrayList3 = arrayList2;
                            z11 = zBooleanValue2;
                            objC = objB;
                            b11 = b10;
                            zBooleanValue3 = ((Boolean) objC).booleanValue();
                            H h10 = b11.f35113b;
                            mediaPlaybackService = b11.f35112a;
                            String string = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                            l.f(string, "getString(...)");
                            arrayList3.add(H.f(h10, list2, "songs", string, null, 224));
                            String string2 = mediaPlaybackService.getString(R.string.recently_added);
                            h3 = b11.f35113b;
                            h3.getClass();
                            arrayList3.add(H.e(null, list2, "recently_added", string2, 2, 2, 0, null));
                            if (!zBooleanValue3) {
                                String string3 = mediaPlaybackService.getString(R.string.playlists);
                                h3.getClass();
                                arrayList3.add(H.e(null, list2, "playlists", string3, 1, 1, 0, null));
                            }
                            if (!z10) {
                                String string4 = mediaPlaybackService.getString(R.string.artists);
                                h3.getClass();
                                arrayList3.add(H.e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string4, 1, 1, 0, null));
                                String string5 = mediaPlaybackService.getString(R.string.albums);
                                h3.getClass();
                                arrayList3.add(H.e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string5, 1, 1, 0, null));
                            }
                            if (!z11) {
                                String string6 = mediaPlaybackService.getString(R.string.downloaded_music);
                                h3.getClass();
                                arrayList3.add(H.e(null, list2, "offline_content", string6, 1, 1, 0, null));
                            }
                            return arrayList3;
                        }
                    }
                }
                return aVar;
            case 1:
                ArrayList arrayList4 = c3081t2.f35349d;
                MediaLibrary mediaLibrary2 = (MediaLibrary) c3081t2.f35348c;
                List list3 = c3081t2.f35347b;
                B b12 = c3081t2.f35346a;
                r.b(objC);
                arrayList = arrayList4;
                this = b12;
                list2 = list3;
                mediaLibrary = mediaLibrary2;
                zBooleanValue = ((Boolean) objC).booleanValue();
                c3081t2.f35346a = this;
                c3081t2.f35347b = list2;
                c3081t2.f35348c = mediaLibrary;
                c3081t2.f35349d = arrayList;
                c3081t2.f35350e = zBooleanValue;
                c3081t2.f35354j = 2;
                objA = this.a(mediaLibrary, c3081t2);
                if (objA != aVar) {
                    b10 = this;
                    arrayList2 = arrayList;
                    z10 = zBooleanValue;
                    objC = objA;
                    zBooleanValue2 = ((Boolean) objC).booleanValue();
                    c3081t2.f35346a = b10;
                    c3081t2.f35347b = list2;
                    c3081t2.f35348c = arrayList2;
                    c3081t2.f35349d = null;
                    c3081t2.f35350e = z10;
                    c3081t2.f35351f = zBooleanValue2;
                    c3081t2.f35354j = 3;
                    objB = b10.b(mediaLibrary, false, c3081t2);
                    if (objB != aVar) {
                        arrayList3 = arrayList2;
                        z11 = zBooleanValue2;
                        objC = objB;
                        b11 = b10;
                        zBooleanValue3 = ((Boolean) objC).booleanValue();
                        H h11 = b11.f35113b;
                        mediaPlaybackService = b11.f35112a;
                        String string7 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                        l.f(string7, "getString(...)");
                        arrayList3.add(H.f(h11, list2, "songs", string7, null, 224));
                        String string8 = mediaPlaybackService.getString(R.string.recently_added);
                        h3 = b11.f35113b;
                        h3.getClass();
                        arrayList3.add(H.e(null, list2, "recently_added", string8, 2, 2, 0, null));
                        if (!zBooleanValue3) {
                            String string9 = mediaPlaybackService.getString(R.string.playlists);
                            h3.getClass();
                            arrayList3.add(H.e(null, list2, "playlists", string9, 1, 1, 0, null));
                        }
                        if (!z10) {
                            String string10 = mediaPlaybackService.getString(R.string.artists);
                            h3.getClass();
                            arrayList3.add(H.e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string10, 1, 1, 0, null));
                            String string11 = mediaPlaybackService.getString(R.string.albums);
                            h3.getClass();
                            arrayList3.add(H.e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string11, 1, 1, 0, null));
                        }
                        if (!z11) {
                            String string12 = mediaPlaybackService.getString(R.string.downloaded_music);
                            h3.getClass();
                            arrayList3.add(H.e(null, list2, "offline_content", string12, 1, 1, 0, null));
                        }
                        return arrayList3;
                    }
                }
                return aVar;
            case 2:
                boolean z12 = c3081t2.f35350e;
                ArrayList arrayList5 = c3081t2.f35349d;
                mediaLibrary = (MediaLibrary) c3081t2.f35348c;
                list2 = c3081t2.f35347b;
                b10 = c3081t2.f35346a;
                r.b(objC);
                z10 = z12;
                arrayList2 = arrayList5;
                zBooleanValue2 = ((Boolean) objC).booleanValue();
                c3081t2.f35346a = b10;
                c3081t2.f35347b = list2;
                c3081t2.f35348c = arrayList2;
                c3081t2.f35349d = null;
                c3081t2.f35350e = z10;
                c3081t2.f35351f = zBooleanValue2;
                c3081t2.f35354j = 3;
                objB = b10.b(mediaLibrary, false, c3081t2);
                if (objB != aVar) {
                    arrayList3 = arrayList2;
                    z11 = zBooleanValue2;
                    objC = objB;
                    b11 = b10;
                    zBooleanValue3 = ((Boolean) objC).booleanValue();
                    H h12 = b11.f35113b;
                    mediaPlaybackService = b11.f35112a;
                    String string13 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                    l.f(string13, "getString(...)");
                    arrayList3.add(H.f(h12, list2, "songs", string13, null, 224));
                    String string14 = mediaPlaybackService.getString(R.string.recently_added);
                    h3 = b11.f35113b;
                    h3.getClass();
                    arrayList3.add(H.e(null, list2, "recently_added", string14, 2, 2, 0, null));
                    if (!zBooleanValue3) {
                        String string15 = mediaPlaybackService.getString(R.string.playlists);
                        h3.getClass();
                        arrayList3.add(H.e(null, list2, "playlists", string15, 1, 1, 0, null));
                    }
                    if (!z10) {
                        String string16 = mediaPlaybackService.getString(R.string.artists);
                        h3.getClass();
                        arrayList3.add(H.e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string16, 1, 1, 0, null));
                        String string17 = mediaPlaybackService.getString(R.string.albums);
                        h3.getClass();
                        arrayList3.add(H.e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string17, 1, 1, 0, null));
                    }
                    if (!z11) {
                        String string18 = mediaPlaybackService.getString(R.string.downloaded_music);
                        h3.getClass();
                        arrayList3.add(H.e(null, list2, "offline_content", string18, 1, 1, 0, null));
                    }
                    return arrayList3;
                }
                return aVar;
            case 3:
                z11 = c3081t2.f35351f;
                z10 = c3081t2.f35350e;
                arrayList3 = (ArrayList) c3081t2.f35348c;
                List list4 = c3081t2.f35347b;
                B b13 = c3081t2.f35346a;
                r.b(objC);
                b11 = b13;
                list2 = list4;
                zBooleanValue3 = ((Boolean) objC).booleanValue();
                H h13 = b11.f35113b;
                mediaPlaybackService = b11.f35112a;
                String string19 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                l.f(string19, "getString(...)");
                arrayList3.add(H.f(h13, list2, "songs", string19, null, 224));
                String string110 = mediaPlaybackService.getString(R.string.recently_added);
                h3 = b11.f35113b;
                h3.getClass();
                arrayList3.add(H.e(null, list2, "recently_added", string110, 2, 2, 0, null));
                if (!zBooleanValue3) {
                    String string111 = mediaPlaybackService.getString(R.string.playlists);
                    h3.getClass();
                    arrayList3.add(H.e(null, list2, "playlists", string111, 1, 1, 0, null));
                }
                if (!z10) {
                    String string112 = mediaPlaybackService.getString(R.string.artists);
                    h3.getClass();
                    arrayList3.add(H.e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string112, 1, 1, 0, null));
                    String string113 = mediaPlaybackService.getString(R.string.albums);
                    h3.getClass();
                    arrayList3.add(H.e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string113, 1, 1, 0, null));
                }
                if (!z11) {
                    String string114 = mediaPlaybackService.getString(R.string.downloaded_music);
                    h3.getClass();
                    arrayList3.add(H.e(null, list2, "offline_content", string114, 1, 1, 0, null));
                }
                return arrayList3;
            case 4:
                r.b(objC);
                return objC;
            case 5:
                r.b(objC);
                return objC;
            case 6:
                r.b(objC);
                return objC;
            case 7:
                r.b(objC);
                return objC;
            case 8:
                r.b(objC);
                return objC;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(List list, MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3082u c3082u;
        if (cVar instanceof C3082u) {
            c3082u = (C3082u) cVar;
            int i10 = c3082u.f35359e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3082u.f35359e = i10 - Integer.MIN_VALUE;
            } else {
                c3082u = new C3082u(this, cVar);
            }
        } else {
            c3082u = new C3082u(this, cVar);
        }
        C3082u c3082u2 = c3082u;
        Object objA = c3082u2.f35357c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3082u2.f35359e;
        if (i11 == 0) {
            r.b(objA);
            Objects.toString(list);
            N6.a.b bVar = new N6.a.b();
            bVar.d(N6.a.EnumC0127a.ALBUM);
            bVar.b(N6.a.EnumC0127a.COMPILATION);
            bVar.e(g.c.MediaTypeSong);
            bVar.f13139p = false;
            bVar.f13181f = true;
            bVar.f13176a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.ALBUMS);
            bVar.f13177b = new j(500);
            if (z10) {
                g.a aVar2 = g.a.Downloaded;
                bVar.f13178c = aVar2;
                bVar.f13138o = aVar2;
            }
            m<com.apple.android.medialibrary.results.l> mVarV = mediaLibrary.v(bVar.a());
            c3082u2.f35355a = list;
            c3082u2.f35356b = this;
            c3082u2.f35359e = 1;
            objA = P0.a(mVarV, c3082u2);
            if (objA != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        this = c3082u2.f35356b;
        list = c3082u2.f35355a;
        r.b(objA);
        B b10 = this;
        List list2 = list;
        l.f(objA, "toSuspendable(...)");
        c3082u2.f35355a = null;
        c3082u2.f35356b = null;
        c3082u2.f35359e = 2;
        Serializable serializableD = b10.d((com.apple.android.medialibrary.results.l) objA, null, 1, list2, c3082u2);
        return serializableD == aVar ? aVar : serializableD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(List list, int i10, MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3083v c3083v;
        if (cVar instanceof C3083v) {
            c3083v = (C3083v) cVar;
            int i11 = c3083v.f35364e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3083v.f35364e = i11 - Integer.MIN_VALUE;
            } else {
                c3083v = new C3083v(this, cVar);
            }
        } else {
            c3083v = new C3083v(this, cVar);
        }
        C3083v c3083v2 = c3083v;
        Object objA = c3083v2.f35362c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i12 = c3083v2.f35364e;
        if (i12 == 0) {
            r.b(objA);
            Objects.toString(list);
            if (i10 >= list.size()) {
                b.a aVar2 = new b.a();
                aVar2.f13176a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
                aVar2.f13177b = new j(500);
                if (z10) {
                    aVar2.f13178c = g.a.Downloaded;
                }
                m<com.apple.android.medialibrary.results.l> mVarH = mediaLibrary.h(new b(aVar2));
                c3083v2.f35360a = list;
                c3083v2.f35361b = this;
                c3083v2.f35364e = 1;
                objA = P0.a(mVarH, c3083v2);
                if (objA != aVar) {
                }
            } else {
                c3083v2.f35364e = 3;
                Serializable serializableH = h(list, mediaLibrary, c3083v2);
                if (serializableH != aVar) {
                    return serializableH;
                }
            }
        }
        if (i12 != 1) {
            if (i12 == 2) {
                r.b(objA);
                return objA;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        this = c3083v2.f35361b;
        list = c3083v2.f35360a;
        r.b(objA);
        List list2 = list;
        l.f(objA, "toSuspendable(...)");
        c3083v2.f35360a = null;
        c3083v2.f35361b = null;
        c3083v2.f35364e = 2;
        Serializable serializableD = this.d((com.apple.android.medialibrary.results.l) objA, null, 2, list2, c3083v2);
        return serializableD == aVar ? aVar : serializableD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object n(List list, MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3084w c3084w;
        if (cVar instanceof C3084w) {
            c3084w = (C3084w) cVar;
            int i10 = c3084w.f35369e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3084w.f35369e = i10 - Integer.MIN_VALUE;
            } else {
                c3084w = new C3084w(this, cVar);
            }
        } else {
            c3084w = new C3084w(this, cVar);
        }
        C3084w c3084w2 = c3084w;
        Object objA = c3084w2.f35367c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3084w2.f35369e;
        if (i11 == 0) {
            r.b(objA);
            Objects.toString(list);
            i.a aVar2 = new i.a();
            aVar2.f13176a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.PLAYLISTS);
            aVar2.f13177b = new j(500);
            if (z10) {
                aVar2.f13178c = g.a.Downloaded;
            }
            m<com.apple.android.medialibrary.results.l> mVarR = mediaLibrary.R(aVar2.a());
            c3084w2.f35365a = list;
            c3084w2.f35366b = this;
            c3084w2.f35369e = 1;
            objA = P0.a(mVarR, c3084w2);
            if (objA != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        this = c3084w2.f35366b;
        list = c3084w2.f35365a;
        r.b(objA);
        B b10 = this;
        List list2 = list;
        l.f(objA, "toSuspendable(...)");
        c3084w2.f35365a = null;
        c3084w2.f35366b = null;
        c3084w2.f35369e = 2;
        Serializable serializableD = b10.d((com.apple.android.medialibrary.results.l) objA, null, 1, list2, c3084w2);
        return serializableD == aVar ? aVar : serializableD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object o(List list, MediaLibrary mediaLibrary, c cVar) throws Exception {
        C3085x c3085x;
        B b10;
        if (cVar instanceof C3085x) {
            c3085x = (C3085x) cVar;
            int i10 = c3085x.f35375f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3085x.f35375f = i10 - Integer.MIN_VALUE;
            } else {
                c3085x = new C3085x(this, cVar);
            }
        } else {
            c3085x = new C3085x(this, cVar);
        }
        C3085x c3085x2 = c3085x;
        Object objF = c3085x2.f35373d;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3085x2.f35375f;
        if (i11 == 0) {
            r.b(objF);
            Objects.toString(list);
            c3085x2.f35370a = this;
            c3085x2.f35371b = list;
            c3085x2.f35372c = this;
            c3085x2.f35375f = 1;
            objF = f(mediaLibrary, 12, c3085x2);
            if (objF != aVar) {
                b10 = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objF);
            return objF;
        }
        B b11 = c3085x2.f35372c;
        list = c3085x2.f35371b;
        B b12 = c3085x2.f35370a;
        r.b(objF);
        b10 = b11;
        this = b12;
        List list2 = list;
        String string = this.f35112a.getString(R.string.recently_added);
        c3085x2.f35370a = null;
        c3085x2.f35371b = null;
        c3085x2.f35372c = null;
        c3085x2.f35375f = 2;
        Serializable serializableD = b10.d((com.apple.android.medialibrary.results.l) objF, string, 2, list2, c3085x2);
        return serializableD == aVar ? aVar : serializableD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object p(List list, MediaLibrary mediaLibrary, boolean z10, c cVar) throws Exception {
        C3086y c3086y;
        if (cVar instanceof C3086y) {
            c3086y = (C3086y) cVar;
            int i10 = c3086y.f35380e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3086y.f35380e = i10 - Integer.MIN_VALUE;
            } else {
                c3086y = new C3086y(this, cVar);
            }
        } else {
            c3086y = new C3086y(this, cVar);
        }
        C3086y c3086y2 = c3086y;
        Object objA = c3086y2.f35378c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3086y2.f35380e;
        if (i11 == 0) {
            r.b(objA);
            Objects.toString(list);
            f.a aVar2 = new f.a();
            d dVar = new d();
            dVar.f13147a.setRestrictExplicitLyrics(!U.c());
            aVar2.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
            aVar2.f13177b = new j(500);
            aVar2.f13180e = dVar;
            aVar2.c(g.c.MediaTypeSong);
            aVar2.f13181f = true;
            aVar2.f13156n = true;
            aVar2.f13178c = g.a.None;
            if (z10) {
                aVar2.f13178c = g.a.Downloaded;
            }
            m<com.apple.android.medialibrary.results.l> mVarG = mediaLibrary.g(new f(aVar2));
            c3086y2.f35376a = list;
            c3086y2.f35377b = this;
            c3086y2.f35380e = 1;
            objA = P0.a(mVarG, c3086y2);
            if (objA != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        this = c3086y2.f35377b;
        list = c3086y2.f35376a;
        r.b(objA);
        B b10 = this;
        List list2 = list;
        l.f(objA, "toSuspendable(...)");
        c3086y2.f35376a = null;
        c3086y2.f35377b = null;
        c3086y2.f35380e = 2;
        Serializable serializableD = b10.d((com.apple.android.medialibrary.results.l) objA, null, 1, list2, c3086y2);
        return serializableD == aVar ? aVar : serializableD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object q(List list, c cVar) {
        z zVar;
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i10 = zVar.f35385e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zVar.f35385e = i10 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, cVar);
            }
        } else {
            zVar = new z(this, cVar);
        }
        z zVar2 = zVar;
        Object objA = zVar2.f35383c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = zVar2.f35385e;
        if (i11 == 0) {
            r.b(objA);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return new ArrayList();
            }
            String[] strArr = (String[]) new n("-").h(2, (CharSequence) v.l0(list)).toArray(new String[0]);
            String str = strArr[0];
            String str2 = strArr[1];
            i.a aVar2 = new i.a();
            if (l.c(str, "non_catalog_library_playlists")) {
                LinkedHashMap linkedHashMap = C3064b.f35243g;
                R rD = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(C3064b.a.b(str2, str), aVar2.a()).h(A.f35110a).d();
                l.e(rD, "null cannot be cast to non-null type kotlin.Long");
                aVar2.f13194m = ((Long) rD).longValue();
            } else {
                aVar2.f13194m = Long.parseLong(str2);
            }
            m<com.apple.android.medialibrary.results.l> mVarR = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(aVar2.a());
            zVar2.f35381a = list;
            zVar2.f35382b = this;
            zVar2.f35385e = 1;
            objA = P0.a(mVarR, zVar2);
            if (objA != aVar) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
            return objA;
        }
        this = zVar2.f35382b;
        list = zVar2.f35381a;
        r.b(objA);
        B b10 = this;
        List list2 = list;
        l.f(objA, "toSuspendable(...)");
        zVar2.f35381a = null;
        zVar2.f35382b = null;
        zVar2.f35385e = 2;
        Serializable serializableD = b10.d((com.apple.android.medialibrary.results.l) objA, null, 1, list2, zVar2);
        return serializableD == aVar ? aVar : serializableD;
    }
}
