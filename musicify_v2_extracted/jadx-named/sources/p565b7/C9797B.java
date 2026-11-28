package p565b7;

import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p108F.C1199a;
import p118F9.C1369o;
import p149Gj.C1723n;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3916d;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.C3922j;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p712ja.C19404U;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: b7.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9797B {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f35658c = 0;

    /* JADX INFO: renamed from: a */
    public final MediaPlaybackService f35659a;

    /* JADX INFO: renamed from: b */
    public final C9803H f35660b;

    public C9797B(MediaPlaybackService mediaPlaybackService, C9803H mediaItemGenerator) {
        C19981l.m26525g(mediaItemGenerator, "mediaItemGenerator");
        this.f35659a = mediaPlaybackService;
        this.f35660b = mediaItemGenerator;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m14112a(MediaLibrary mediaLibrary, AbstractC18775c abstractC18775c) throws Exception {
        C9829j c9829j;
        if (abstractC18775c instanceof C9829j) {
            c9829j = (C9829j) abstractC18775c;
            int i10 = c9829j.f35841c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9829j.f35841c = i10 - Integer.MIN_VALUE;
            } else {
                c9829j = new C9829j(this, abstractC18775c);
            }
        } else {
            c9829j = new C9829j(this, abstractC18775c);
        }
        Object objM19376a = c9829j.f35839a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9829j.f35841c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            C3918f.a aVar = new C3918f.a();
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
            aVar.f13347f = false;
            AbstractC25927m<Boolean> abstractC25927mMo15092p = mediaLibrary.mo15092p(new C3918f(aVar));
            c9829j.f35841c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15092p, c9829j);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m14113b(MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9830k c9830k;
        if (abstractC18775c instanceof C9830k) {
            c9830k = (C9830k) abstractC18775c;
            int i10 = c9830k.f35844c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9830k.f35844c = i10 - Integer.MIN_VALUE;
            } else {
                c9830k = new C9830k(this, abstractC18775c);
            }
        } else {
            c9830k = new C9830k(this, abstractC18775c);
        }
        Object objM19376a = c9830k.f35842a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9830k.f35844c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            C3921i.a aVar = new C3921i.a();
            if (z10) {
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
            }
            AbstractC25927m<Boolean> abstractC25927mMo15092p = mediaLibrary.mo15092p(aVar.mo5990a());
            c9830k.f35844c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15092p, c9830k);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m14114c(MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9831l c9831l;
        if (abstractC18775c instanceof C9831l) {
            c9831l = (C9831l) abstractC18775c;
            int i10 = c9831l.f35847c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9831l.f35847c = i10 - Integer.MIN_VALUE;
            } else {
                c9831l = new C9831l(this, abstractC18775c);
            }
        } else {
            c9831l = new C9831l(this, abstractC18775c);
        }
        Object objM19376a = c9831l.f35845a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9831l.f35847c;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            C3918f.a aVar = new C3918f.a();
            if (z10) {
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
            }
            AbstractC25927m<Boolean> abstractC25927mMo15092p = mediaLibrary.mo15092p(new C3918f(aVar));
            c9831l.f35847c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15092p, c9831l);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX INFO: renamed from: d */
    public final Serializable m14115d(AbstractC10525l abstractC10525l, String str, int i10, List list, AbstractC18775c abstractC18775c) throws Exception {
        C9832m c9832m;
        ArrayList arrayList;
        Object obj;
        C25746y.a aVar;
        ArrayList arrayList2;
        List list2;
        Uri uri;
        C9797B c9797b = this;
        AbstractC10525l abstractC10525l2 = abstractC10525l;
        boolean z10 = true;
        if (abstractC18775c instanceof C9832m) {
            c9832m = (C9832m) abstractC18775c;
            int i11 = c9832m.f35856j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9832m.f35856j = i11 - Integer.MIN_VALUE;
            } else {
                c9832m = new C9832m(c9797b, abstractC18775c);
            }
        } else {
            c9832m = new C9832m(c9797b, abstractC18775c);
        }
        Object obj2 = c9832m.f35854g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9832m.f35856j;
        int i13 = 0;
        if (i12 == 0) {
            C8541r.m11034b(obj2);
            if (abstractC10525l2 == null || abstractC10525l2.getItemCount() == 0) {
                return new ArrayList();
            }
            C25746y.a aVar2 = new C25746y.a();
            Bundle bundle = new Bundle(4);
            bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", i10);
            bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", i10);
            if (str != null) {
                bundle.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", str);
            }
            bundle.putInt(MediaSessionConstants.ACTION_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 5);
            aVar2.f89144I = bundle;
            ArrayList arrayList3 = new ArrayList(abstractC10525l2.getItemCount());
            LinkedHashMap linkedHashMap = C9821b.f35790g;
            arrayList = new ArrayList();
            int itemCount = abstractC10525l2.getItemCount();
            for (int i14 = 0; i14 < itemCount; i14++) {
                arrayList.add(abstractC10525l2.getItemAtIndex(i14));
            }
            CollectionItemView[] collectionItemViewArr = (CollectionItemView[]) arrayList.toArray(new CollectionItemView[0]);
            c9832m.f35848a = c9797b;
            c9832m.f35849b = abstractC10525l2;
            c9832m.f35850c = list;
            c9832m.f35851d = aVar2;
            c9832m.f35852e = arrayList3;
            c9832m.f35853f = arrayList;
            c9832m.f35856j = 1;
            Object objM14118g = c9797b.m14118g(collectionItemViewArr, c9832m);
            if (objM14118g == enumC18475a) {
                return enumC18475a;
            }
            obj = objM14118g;
            aVar = aVar2;
            arrayList2 = arrayList3;
            list2 = list;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList4 = c9832m.f35853f;
            ArrayList arrayList5 = c9832m.f35852e;
            C25746y.a aVar3 = c9832m.f35851d;
            list2 = c9832m.f35850c;
            AbstractC10525l abstractC10525l3 = c9832m.f35849b;
            C9797B c9797b2 = c9832m.f35848a;
            C8541r.m11034b(obj2);
            arrayList = arrayList4;
            c9797b = c9797b2;
            aVar = aVar3;
            arrayList2 = arrayList5;
            abstractC10525l2 = abstractC10525l3;
            obj = obj2;
        }
        List list3 = (List) obj;
        int size = arrayList.size();
        while (i13 < size) {
            CollectionItemView collectionItemView = (CollectionItemView) arrayList.get(i13);
            int contentType = collectionItemView.getContentType();
            boolean zIsFolder = collectionItemView.isFolder();
            C9803H c9803h = c9797b.f35660b;
            boolean z11 = z10;
            String str2 = collectionItemView.getContentType() + "-" + collectionItemView.getPersistentId();
            c9803h.getClass();
            String strM14129a = C9803H.m14129a(str2, list2);
            aVar = aVar;
            aVar.f89146a = collectionItemView.getTitle();
            aVar.f89151f = collectionItemView.getSubTitle();
            aVar.f89163r = Boolean.valueOf(zIsFolder);
            aVar.f89164s = Boolean.TRUE;
            if (contentType != 6) {
                String str3 = (String) list3.get(i13);
                if (str3 == null) {
                    str3 = "";
                }
                uri = Uri.parse(str3);
            } else {
                uri = null;
            }
            aVar.f89159n = uri;
            C25746y c25746y = new C25746y(aVar);
            C25744w.c.a aVar4 = new C25744w.c.a();
            C6811m0 c6811m0 = C6811m0.f23115g;
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            C6809l0 c6809l0 = C6809l0.f23112e;
            List list4 = Collections.EMPTY_LIST;
            C6809l0 c6809l1 = C6809l0.f23112e;
            arrayList2.add(new C25744w(strM14129a, new C25744w.d(aVar4), null, new C25744w.f(new C25744w.f.a()), c25746y, C25744w.h.f89030d));
            i13++;
            z10 = z11;
        }
        abstractC10525l2.release();
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Serializable m14116e(String str, String str2, boolean z10, Continuation continuation) throws Exception {
        C9833n c9833n;
        if (continuation instanceof C9833n) {
            c9833n = (C9833n) continuation;
            int i10 = c9833n.f35861e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9833n.f35861e = i10 - Integer.MIN_VALUE;
            } else {
                c9833n = new C9833n(this, continuation);
            }
        } else {
            c9833n = new C9833n(this, continuation);
        }
        Object objM19376a = c9833n.f35859c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9833n.f35861e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    if ("songs".equals(str)) {
                        return new LibraryCollectionPlaybackQueueItemProvider.Builder(1, 0L).shuffleMode(1).playActivityFeatureName(str2).build();
                    }
                    if ("downloaded_music".equals(str)) {
                        return new LibraryCollectionPlaybackQueueItemProvider.Builder(1, 0L).shuffleMode(1).filterOfflineContent(true).playActivityFeatureName(str2).build();
                    }
                    String[] strArr = (String[]) new C1723n("-").m2941h(2, str).toArray(new String[0]);
                    String str3 = strArr[0];
                    String str4 = strArr[1];
                    if (strArr.length >= 2) {
                        int i12 = Integer.parseInt(str3);
                        long j10 = Long.parseLong(strArr[1]);
                        if (i12 == 6) {
                            return new LibraryCollectionPlaybackQueueItemProvider.Builder(i12, j10).filterSubType(1).shuffleMode(1).filterOfflineContent(z10).playActivityFeatureName(str2).build();
                        }
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d0).mo15063C(C1369o.m2311h(i12, j10), null);
                        c9833n.f35857a = str2;
                        c9833n.f35858b = z10;
                        c9833n.f35861e = 1;
                        objM19376a = C15515P0.m19376a(abstractC25927mMo15063C, c9833n);
                        if (objM19376a == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c9833n.f35858b;
            str2 = c9833n.f35857a;
            C8541r.m11034b(objM19376a);
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
            try {
                if (abstractC10525l.getItemCount() <= 0 || abstractC10525l.getItemAtIndex(0) == null) {
                    return null;
                }
                return new LibraryItemPlaybackQueueItemProvider.Builder(abstractC10525l.getItemAtIndex(0)).filterOfflineContent(z10).playActivityFeatureName(str2).build();
            } finally {
                abstractC10525l.release();
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m14117f(MediaLibrary mediaLibrary, int i10, AbstractC18775c abstractC18775c) throws Exception {
        C9834o c9834o;
        if (abstractC18775c instanceof C9834o) {
            c9834o = (C9834o) abstractC18775c;
            int i11 = c9834o.f35864c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9834o.f35864c = i11 - Integer.MIN_VALUE;
            } else {
                c9834o = new C9834o(this, abstractC18775c);
            }
        } else {
            c9834o = new C9834o(this, abstractC18775c);
        }
        Object objM19376a = c9834o.f35862a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9834o.f35864c;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            C3913a.b bVar = new C3913a.b();
            bVar.m5991b(C3913a.a.ALBUM);
            bVar.m5991b(C3913a.a.COMPILATION);
            bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
            C3924l.a aVar = C3924l.a.BY_RECENTLY_ADDED;
            C3924l.b bVar2 = C3924l.b.DESCENDING_ORDER;
            bVar.f13342a = new C3924l(aVar, bVar2);
            bVar.f13343b = new C3922j(i10);
            C3921i.a aVar2 = new C3921i.a();
            aVar2.f13342a = new C3924l(aVar, bVar2);
            aVar2.f13343b = new C3922j(i10);
            aVar2.f13364p = true;
            aVar2.f13362n = true;
            C1199a c1199a = new C1199a(2);
            c1199a.put(MediaLibrary.EnumC10500e.EntityTypeAlbum, bVar.mo5990a());
            c1199a.put(MediaLibrary.EnumC10500e.EntityTypeContainer, aVar2.mo5990a());
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15087j = mediaLibrary.mo15087j(c1199a);
            c9834o.f35864c = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15087j, c9834o);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        return objM19376a;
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
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m14118g(com.apple.android.music.model.CollectionItemView[] r9, gi.AbstractC18775c r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9797B.m14118g(com.apple.android.music.model.CollectionItemView[], gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ba, code lost:
    
        if (r10 == r0) goto L29;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m14119h(List list, MediaLibrary mediaLibrary, AbstractC18775c abstractC18775c) throws Exception {
        C9836q c9836q;
        if (abstractC18775c instanceof C9836q) {
            c9836q = (C9836q) abstractC18775c;
            int i10 = c9836q.f35878e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9836q.f35878e = i10 - Integer.MIN_VALUE;
            } else {
                c9836q = new C9836q(this, abstractC18775c);
            }
        } else {
            c9836q = new C9836q(this, abstractC18775c);
        }
        C9836q c9836q2 = c9836q;
        Object objM19376a = c9836q2.f35876c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9836q2.f35878e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    this = c9836q2.f35875b;
                    list = c9836q2.f35874a;
                    C8541r.m11034b(objM19376a);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM19376a);
                }
                return (ArrayList) objM19376a;
            }
            C8541r.m11034b(objM19376a);
            String[] strArr = (String[]) new C1723n("-").m2941h(2, (String) list.get(list.size() - 1)).toArray(new String[0]);
            if (strArr.length < 2) {
                return new ArrayList();
            }
            long j10 = Long.parseLong(strArr[1]);
            C3913a.b bVar = new C3913a.b();
            bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
            bVar.m5993d(C3913a.a.ALBUM);
            bVar.m5991b(C3913a.a.COMPILATION);
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15096t = mediaLibrary.mo15096t(C1369o.m2311h(6, j10), bVar.mo5990a());
            c9836q2.f35874a = list;
            c9836q2.f35875b = this;
            c9836q2.f35878e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15096t, c9836q2);
            if (objM19376a == enumC18475a) {
            }
            return enumC18475a;
            C9797B c9797b = this;
            List list2 = list;
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            c9836q2.f35874a = null;
            c9836q2.f35875b = null;
            c9836q2.f35878e = 2;
            objM19376a = c9797b.m14115d((AbstractC10525l) objM19376a, null, 2, list2, c9836q2);
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x011d  */
    /* JADX WARN: Code duplicated, block: B:38:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: i */
    public final Object m14120i(List list, int i10, MediaLibrary mediaLibrary, AbstractC18775c abstractC18775c) throws Exception {
        C9837r c9837r;
        int i11;
        Object obj;
        List list2;
        List list3;
        MediaLibrary mediaLibrary2;
        int i12;
        C9797B c9797b;
        boolean z10;
        boolean zBooleanValue;
        Serializable serializableM14121j;
        ArrayList arrayList;
        C9797B c9797b2 = this;
        MediaLibrary mediaLibrary3 = mediaLibrary;
        if (abstractC18775c instanceof C9837r) {
            c9837r = (C9837r) abstractC18775c;
            int i13 = c9837r.f35886h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c9837r.f35886h = i13 - Integer.MIN_VALUE;
            } else {
                c9837r = new C9837r(c9797b2, abstractC18775c);
            }
        } else {
            c9837r = new C9837r(c9797b2, abstractC18775c);
        }
        Object obj2 = c9837r.f35884f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i14 = c9837r.f35886h;
        if (i14 == 0) {
            C8541r.m11034b(obj2);
            Objects.toString(list);
            c9837r.f35879a = c9797b2;
            c9837r.f35880b = list;
            c9837r.f35881c = mediaLibrary3;
            i11 = i10;
            c9837r.f35882d = i11;
            c9837r.f35886h = 1;
            Object objM14114c = c9797b2.m14114c(mediaLibrary3, true, c9837r);
            if (objM14114c != enumC18475a) {
                obj = objM14114c;
                list2 = list;
            }
            return enumC18475a;
        }
        if (i14 == 1) {
            int i15 = c9837r.f35882d;
            mediaLibrary3 = c9837r.f35881c;
            list2 = c9837r.f35880b;
            C9797B c9797b3 = c9837r.f35879a;
            C8541r.m11034b(obj2);
            i11 = i15;
            c9797b2 = c9797b3;
            obj = obj2;
        } else {
            if (i14 != 2) {
                if (i14 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
                return obj2;
            }
            z10 = c9837r.f35883e;
            i12 = c9837r.f35882d;
            mediaLibrary2 = c9837r.f35881c;
            List list4 = c9837r.f35880b;
            C9797B c9797b4 = c9837r.f35879a;
            C8541r.m11034b(obj2);
            list3 = list4;
            c9797b = c9797b4;
        }
        zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list3.size() > i12) {
            c9837r.f35879a = null;
            c9837r.f35880b = null;
            c9837r.f35881c = null;
            c9837r.f35886h = 3;
            serializableM14121j = c9797b.m14121j(list3, i12 + 1, mediaLibrary2, c9837r);
            if (serializableM14121j != enumC18475a) {
                return enumC18475a;
            }
            return serializableM14121j;
        }
        arrayList = new ArrayList();
        if (!zBooleanValue) {
            C9803H c9803h = c9797b.f35660b;
            String string = c9797b.f35659a.getString(R.string.playlists);
            c9803h.getClass();
            arrayList.add(C9803H.m14131e(null, list3, "playlists", string, 1, 1, 0, null));
        }
        if (!z10) {
            C9803H c9803h2 = c9797b.f35660b;
            MediaPlaybackService mediaPlaybackService = c9797b.f35659a;
            String string2 = mediaPlaybackService.getString(R.string.artists);
            c9803h2.getClass();
            arrayList.add(C9803H.m14131e(null, list3, Relationship.ARTISTS_RELATIONSHIP_KEY, string2, 1, 1, 0, null));
            String string3 = mediaPlaybackService.getString(R.string.albums);
            C9803H c9803h3 = c9797b.f35660b;
            c9803h3.getClass();
            arrayList.add(C9803H.m14131e(null, list3, Relationship.ALBUMS_RELATIONSHIP_KEY, string3, 1, 1, 0, null));
            String string4 = mediaPlaybackService.getString(R.string.songs);
            c9803h3.getClass();
            arrayList.add(C9803H.m14131e(null, list3, "songs", string4, 1, 1, 0, null));
        }
        return arrayList;
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        c9837r.f35879a = c9797b2;
        c9837r.f35880b = list2;
        c9837r.f35881c = mediaLibrary3;
        c9837r.f35882d = i11;
        c9837r.f35883e = zBooleanValue2;
        c9837r.f35886h = 2;
        Object objM14113b = c9797b2.m14113b(mediaLibrary3, true, c9837r);
        if (objM14113b != enumC18475a) {
            list3 = list2;
            mediaLibrary2 = mediaLibrary3;
            i12 = i11;
            obj2 = objM14113b;
            c9797b = c9797b2;
            z10 = zBooleanValue2;
            zBooleanValue = ((Boolean) obj2).booleanValue();
            if (list3.size() > i12) {
                arrayList = new ArrayList();
                if (!zBooleanValue) {
                    C9803H c9803h4 = c9797b.f35660b;
                    String string5 = c9797b.f35659a.getString(R.string.playlists);
                    c9803h4.getClass();
                    arrayList.add(C9803H.m14131e(null, list3, "playlists", string5, 1, 1, 0, null));
                }
                if (!z10) {
                    C9803H c9803h5 = c9797b.f35660b;
                    MediaPlaybackService mediaPlaybackService2 = c9797b.f35659a;
                    String string6 = mediaPlaybackService2.getString(R.string.artists);
                    c9803h5.getClass();
                    arrayList.add(C9803H.m14131e(null, list3, Relationship.ARTISTS_RELATIONSHIP_KEY, string6, 1, 1, 0, null));
                    String string7 = mediaPlaybackService2.getString(R.string.albums);
                    C9803H c9803h6 = c9797b.f35660b;
                    c9803h6.getClass();
                    arrayList.add(C9803H.m14131e(null, list3, Relationship.ALBUMS_RELATIONSHIP_KEY, string7, 1, 1, 0, null));
                    String string8 = mediaPlaybackService2.getString(R.string.songs);
                    c9803h6.getClass();
                    arrayList.add(C9803H.m14131e(null, list3, "songs", string8, 1, 1, 0, null));
                }
                return arrayList;
            }
            c9837r.f35879a = null;
            c9837r.f35880b = null;
            c9837r.f35881c = null;
            c9837r.f35886h = 3;
            serializableM14121j = c9797b.m14121j(list3, i12 + 1, mediaLibrary2, c9837r);
            if (serializableM14121j != enumC18475a) {
                return serializableM14121j;
            }
        }
        return enumC18475a;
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
    /* JADX INFO: renamed from: j */
    public final Serializable m14121j(List list, int i10, MediaLibrary mediaLibrary, AbstractC18775c abstractC18775c) throws Exception {
        C9838s c9838s;
        C9797B c9797b;
        MediaLibrary mediaLibrary2;
        String str;
        C9797B c9797b2;
        Object objM14127p;
        ArrayList arrayList;
        if (abstractC18775c instanceof C9838s) {
            c9838s = (C9838s) abstractC18775c;
            int i11 = c9838s.f35892f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9838s.f35892f = i11 - Integer.MIN_VALUE;
            } else {
                c9838s = new C9838s(this, abstractC18775c);
            }
        } else {
            c9838s = new C9838s(this, abstractC18775c);
        }
        C9838s c9838s2 = c9838s;
        Object obj = c9838s2.f35890d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9838s2.f35892f;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            String str2 = (String) C10083v.m14456l0(list);
            list.toString();
            int iHashCode = str2.hashCode();
            if (iHashCode == -1865828127) {
                c9797b = this;
                mediaLibrary2 = mediaLibrary;
                if (str2.equals("playlists")) {
                    c9838s2.f35887a = c9797b;
                    c9838s2.f35888b = list;
                    c9838s2.f35889c = str2;
                    c9838s2.f35892f = 1;
                    Object objM14125n = c9797b.m14125n(list, mediaLibrary2, true, c9838s2);
                    if (objM14125n != enumC18475a) {
                        obj = objM14125n;
                        str = str2;
                        c9797b2 = c9797b;
                        arrayList = (ArrayList) obj;
                    }
                } else {
                    c9838s2.f35887a = c9797b;
                    c9838s2.f35888b = list;
                    c9838s2.f35889c = str2;
                    c9838s2.f35892f = 4;
                    objM14127p = c9797b.m14127p(list, mediaLibrary2, true, c9838s2);
                    if (objM14127p != enumC18475a) {
                        obj = objM14127p;
                        str = str2;
                        c9797b2 = c9797b;
                        arrayList = (ArrayList) obj;
                    }
                }
            } else if (iHashCode == -1415163932) {
                c9797b = this;
                mediaLibrary2 = mediaLibrary;
                if (str2.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) {
                    c9838s2.f35887a = c9797b;
                    c9838s2.f35888b = list;
                    c9838s2.f35889c = str2;
                    c9838s2.f35892f = 3;
                    Object objM14123l = c9797b.m14123l(list, mediaLibrary2, true, c9838s2);
                    if (objM14123l != enumC18475a) {
                        obj = objM14123l;
                        str = str2;
                        c9797b2 = c9797b;
                        arrayList = (ArrayList) obj;
                    }
                } else {
                    c9838s2.f35887a = c9797b;
                    c9838s2.f35888b = list;
                    c9838s2.f35889c = str2;
                    c9838s2.f35892f = 4;
                    objM14127p = c9797b.m14127p(list, mediaLibrary2, true, c9838s2);
                    if (objM14127p != enumC18475a) {
                        obj = objM14127p;
                        str = str2;
                        c9797b2 = c9797b;
                        arrayList = (ArrayList) obj;
                    }
                }
            } else if (iHashCode == -732362228 && str2.equals(Relationship.ARTISTS_RELATIONSHIP_KEY)) {
                c9838s2.f35887a = this;
                c9838s2.f35888b = list;
                c9838s2.f35889c = str2;
                c9838s2.f35892f = 2;
                Object objM14124m = m14124m(list, i10, mediaLibrary, true, c9838s2);
                if (objM14124m != enumC18475a) {
                    obj = objM14124m;
                    str = str2;
                    c9797b2 = this;
                    arrayList = (ArrayList) obj;
                }
            } else {
                c9797b = this;
                mediaLibrary2 = mediaLibrary;
                c9838s2.f35887a = c9797b;
                c9838s2.f35888b = list;
                c9838s2.f35889c = str2;
                c9838s2.f35892f = 4;
                objM14127p = c9797b.m14127p(list, mediaLibrary2, true, c9838s2);
                if (objM14127p != enumC18475a) {
                    obj = objM14127p;
                    str = str2;
                    c9797b2 = c9797b;
                    arrayList = (ArrayList) obj;
                }
            }
            return enumC18475a;
        }
        if (i12 == 1) {
            str = c9838s2.f35889c;
            list = c9838s2.f35888b;
            c9797b2 = c9838s2.f35887a;
            C8541r.m11034b(obj);
            arrayList = (ArrayList) obj;
        } else if (i12 == 2) {
            str = c9838s2.f35889c;
            list = c9838s2.f35888b;
            c9797b2 = c9838s2.f35887a;
            C8541r.m11034b(obj);
            arrayList = (ArrayList) obj;
        } else if (i12 == 3) {
            str = c9838s2.f35889c;
            list = c9838s2.f35888b;
            c9797b2 = c9838s2.f35887a;
            C8541r.m11034b(obj);
            arrayList = (ArrayList) obj;
        } else {
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c9838s2.f35889c;
            list = c9838s2.f35888b;
            c9797b2 = c9838s2.f35887a;
            C8541r.m11034b(obj);
            arrayList = (ArrayList) obj;
        }
        List list2 = list;
        if (!C19981l.m26521c(str, "songs")) {
            return arrayList;
        }
        C9803H c9803h = c9797b2.f35660b;
        String string = c9797b2.f35659a.getString(R.string.library_filter_all_songs);
        C19981l.m26524f(string, "getString(...)");
        ArrayList arrayListM14386p = C10076o.m14386p(C9803H.m14132f(c9803h, list2, "downloaded_music", string, new Integer(R.drawable.button_icon_shuffle), C13449BR.hasVariation));
        arrayListM14386p.addAll(arrayList);
        return arrayListM14386p;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    public final Object m14122k(int i10, AbstractC18775c abstractC18775c, List list) {
        C9839t c9839t;
        ArrayList arrayList;
        List list2;
        MediaLibrary mediaLibrary;
        boolean zBooleanValue;
        Object objM14112a;
        C9797B c9797b;
        ArrayList arrayList2;
        boolean z10;
        boolean zBooleanValue2;
        Object objM14113b;
        ArrayList arrayList3;
        boolean z11;
        C9797B c9797b2;
        boolean zBooleanValue3;
        MediaPlaybackService mediaPlaybackService;
        C9803H c9803h;
        if (abstractC18775c instanceof C9839t) {
            c9839t = (C9839t) abstractC18775c;
            int i11 = c9839t.f35901j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9839t.f35901j = i11 - Integer.MIN_VALUE;
            } else {
                c9839t = new C9839t(this, abstractC18775c);
            }
        } else {
            c9839t = new C9839t(this, abstractC18775c);
        }
        C9839t c9839t2 = c9839t;
        Object objM14114c = c9839t2.f35899g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c9839t2.f35901j) {
            case 0:
                C8541r.m11034b(objM14114c);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
                    return new ArrayList();
                }
                if (i10 < list.size()) {
                    String str = (String) list.get(i10);
                    switch (str.hashCode()) {
                        case -1991616995:
                            if (str.equals("offline_content")) {
                                c9839t2.f35901j = 8;
                                Object objM14120i = m14120i(list, i10 + 1, mediaLibraryM15114d0, c9839t2);
                                if (objM14120i != enumC18475a) {
                                    return objM14120i;
                                }
                            }
                            return new ArrayList();
                        case -1865828127:
                            if (str.equals("playlists")) {
                                c9839t2.f35901j = 4;
                                Object objM14125n = m14125n(list, mediaLibraryM15114d0, false, c9839t2);
                                if (objM14125n != enumC18475a) {
                                    return objM14125n;
                                }
                            }
                            return new ArrayList();
                        case -1415163932:
                            if (str.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) {
                                c9839t2.f35901j = 6;
                                Object objM14123l = m14123l(list, mediaLibraryM15114d0, false, c9839t2);
                                if (objM14123l != enumC18475a) {
                                    return objM14123l;
                                }
                            }
                            return new ArrayList();
                        case -732362228:
                            if (str.equals(Relationship.ARTISTS_RELATIONSHIP_KEY)) {
                                c9839t2.f35901j = 5;
                                Object objM14124m = m14124m(list, i10 + 1, mediaLibraryM15114d0, false, c9839t2);
                                if (objM14124m != enumC18475a) {
                                    return objM14124m;
                                }
                            }
                            return new ArrayList();
                        case 140963625:
                            if (str.equals("recently_added")) {
                                c9839t2.f35901j = 7;
                                Object objM14126o = m14126o(list, mediaLibraryM15114d0, c9839t2);
                                if (objM14126o != enumC18475a) {
                                    return objM14126o;
                                }
                            }
                            return new ArrayList();
                        default:
                            return new ArrayList();
                    }
                }
                arrayList = new ArrayList();
                c9839t2.f35893a = this;
                c9839t2.f35894b = list;
                c9839t2.f35895c = mediaLibraryM15114d0;
                c9839t2.f35896d = arrayList;
                c9839t2.f35901j = 1;
                objM14114c = m14114c(mediaLibraryM15114d0, false, c9839t2);
                if (objM14114c != enumC18475a) {
                    list2 = list;
                    mediaLibrary = mediaLibraryM15114d0;
                    zBooleanValue = ((Boolean) objM14114c).booleanValue();
                    c9839t2.f35893a = this;
                    c9839t2.f35894b = list2;
                    c9839t2.f35895c = mediaLibrary;
                    c9839t2.f35896d = arrayList;
                    c9839t2.f35897e = zBooleanValue;
                    c9839t2.f35901j = 2;
                    objM14112a = this.m14112a(mediaLibrary, c9839t2);
                    if (objM14112a != enumC18475a) {
                        c9797b = this;
                        arrayList2 = arrayList;
                        z10 = zBooleanValue;
                        objM14114c = objM14112a;
                        zBooleanValue2 = ((Boolean) objM14114c).booleanValue();
                        c9839t2.f35893a = c9797b;
                        c9839t2.f35894b = list2;
                        c9839t2.f35895c = arrayList2;
                        c9839t2.f35896d = null;
                        c9839t2.f35897e = z10;
                        c9839t2.f35898f = zBooleanValue2;
                        c9839t2.f35901j = 3;
                        objM14113b = c9797b.m14113b(mediaLibrary, false, c9839t2);
                        if (objM14113b != enumC18475a) {
                            arrayList3 = arrayList2;
                            z11 = zBooleanValue2;
                            objM14114c = objM14113b;
                            c9797b2 = c9797b;
                            zBooleanValue3 = ((Boolean) objM14114c).booleanValue();
                            C9803H c9803h2 = c9797b2.f35660b;
                            mediaPlaybackService = c9797b2.f35659a;
                            String string = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                            C19981l.m26524f(string, "getString(...)");
                            arrayList3.add(C9803H.m14132f(c9803h2, list2, "songs", string, null, 224));
                            String string2 = mediaPlaybackService.getString(R.string.recently_added);
                            c9803h = c9797b2.f35660b;
                            c9803h.getClass();
                            arrayList3.add(C9803H.m14131e(null, list2, "recently_added", string2, 2, 2, 0, null));
                            if (!zBooleanValue3) {
                                String string3 = mediaPlaybackService.getString(R.string.playlists);
                                c9803h.getClass();
                                arrayList3.add(C9803H.m14131e(null, list2, "playlists", string3, 1, 1, 0, null));
                            }
                            if (!z10) {
                                String string4 = mediaPlaybackService.getString(R.string.artists);
                                c9803h.getClass();
                                arrayList3.add(C9803H.m14131e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string4, 1, 1, 0, null));
                                String string5 = mediaPlaybackService.getString(R.string.albums);
                                c9803h.getClass();
                                arrayList3.add(C9803H.m14131e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string5, 1, 1, 0, null));
                            }
                            if (!z11) {
                                String string6 = mediaPlaybackService.getString(R.string.downloaded_music);
                                c9803h.getClass();
                                arrayList3.add(C9803H.m14131e(null, list2, "offline_content", string6, 1, 1, 0, null));
                            }
                            return arrayList3;
                        }
                    }
                }
                return enumC18475a;
            case 1:
                ArrayList arrayList4 = c9839t2.f35896d;
                MediaLibrary mediaLibrary2 = (MediaLibrary) c9839t2.f35895c;
                List list3 = c9839t2.f35894b;
                C9797B c9797b3 = c9839t2.f35893a;
                C8541r.m11034b(objM14114c);
                arrayList = arrayList4;
                this = c9797b3;
                list2 = list3;
                mediaLibrary = mediaLibrary2;
                zBooleanValue = ((Boolean) objM14114c).booleanValue();
                c9839t2.f35893a = this;
                c9839t2.f35894b = list2;
                c9839t2.f35895c = mediaLibrary;
                c9839t2.f35896d = arrayList;
                c9839t2.f35897e = zBooleanValue;
                c9839t2.f35901j = 2;
                objM14112a = this.m14112a(mediaLibrary, c9839t2);
                if (objM14112a != enumC18475a) {
                    c9797b = this;
                    arrayList2 = arrayList;
                    z10 = zBooleanValue;
                    objM14114c = objM14112a;
                    zBooleanValue2 = ((Boolean) objM14114c).booleanValue();
                    c9839t2.f35893a = c9797b;
                    c9839t2.f35894b = list2;
                    c9839t2.f35895c = arrayList2;
                    c9839t2.f35896d = null;
                    c9839t2.f35897e = z10;
                    c9839t2.f35898f = zBooleanValue2;
                    c9839t2.f35901j = 3;
                    objM14113b = c9797b.m14113b(mediaLibrary, false, c9839t2);
                    if (objM14113b != enumC18475a) {
                        arrayList3 = arrayList2;
                        z11 = zBooleanValue2;
                        objM14114c = objM14113b;
                        c9797b2 = c9797b;
                        zBooleanValue3 = ((Boolean) objM14114c).booleanValue();
                        C9803H c9803h3 = c9797b2.f35660b;
                        mediaPlaybackService = c9797b2.f35659a;
                        String string7 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                        C19981l.m26524f(string7, "getString(...)");
                        arrayList3.add(C9803H.m14132f(c9803h3, list2, "songs", string7, null, 224));
                        String string8 = mediaPlaybackService.getString(R.string.recently_added);
                        c9803h = c9797b2.f35660b;
                        c9803h.getClass();
                        arrayList3.add(C9803H.m14131e(null, list2, "recently_added", string8, 2, 2, 0, null));
                        if (!zBooleanValue3) {
                            String string9 = mediaPlaybackService.getString(R.string.playlists);
                            c9803h.getClass();
                            arrayList3.add(C9803H.m14131e(null, list2, "playlists", string9, 1, 1, 0, null));
                        }
                        if (!z10) {
                            String string10 = mediaPlaybackService.getString(R.string.artists);
                            c9803h.getClass();
                            arrayList3.add(C9803H.m14131e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string10, 1, 1, 0, null));
                            String string11 = mediaPlaybackService.getString(R.string.albums);
                            c9803h.getClass();
                            arrayList3.add(C9803H.m14131e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string11, 1, 1, 0, null));
                        }
                        if (!z11) {
                            String string12 = mediaPlaybackService.getString(R.string.downloaded_music);
                            c9803h.getClass();
                            arrayList3.add(C9803H.m14131e(null, list2, "offline_content", string12, 1, 1, 0, null));
                        }
                        return arrayList3;
                    }
                }
                return enumC18475a;
            case 2:
                boolean z12 = c9839t2.f35897e;
                ArrayList arrayList5 = c9839t2.f35896d;
                mediaLibrary = (MediaLibrary) c9839t2.f35895c;
                list2 = c9839t2.f35894b;
                c9797b = c9839t2.f35893a;
                C8541r.m11034b(objM14114c);
                z10 = z12;
                arrayList2 = arrayList5;
                zBooleanValue2 = ((Boolean) objM14114c).booleanValue();
                c9839t2.f35893a = c9797b;
                c9839t2.f35894b = list2;
                c9839t2.f35895c = arrayList2;
                c9839t2.f35896d = null;
                c9839t2.f35897e = z10;
                c9839t2.f35898f = zBooleanValue2;
                c9839t2.f35901j = 3;
                objM14113b = c9797b.m14113b(mediaLibrary, false, c9839t2);
                if (objM14113b != enumC18475a) {
                    arrayList3 = arrayList2;
                    z11 = zBooleanValue2;
                    objM14114c = objM14113b;
                    c9797b2 = c9797b;
                    zBooleanValue3 = ((Boolean) objM14114c).booleanValue();
                    C9803H c9803h4 = c9797b2.f35660b;
                    mediaPlaybackService = c9797b2.f35659a;
                    String string13 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                    C19981l.m26524f(string13, "getString(...)");
                    arrayList3.add(C9803H.m14132f(c9803h4, list2, "songs", string13, null, 224));
                    String string14 = mediaPlaybackService.getString(R.string.recently_added);
                    c9803h = c9797b2.f35660b;
                    c9803h.getClass();
                    arrayList3.add(C9803H.m14131e(null, list2, "recently_added", string14, 2, 2, 0, null));
                    if (!zBooleanValue3) {
                        String string15 = mediaPlaybackService.getString(R.string.playlists);
                        c9803h.getClass();
                        arrayList3.add(C9803H.m14131e(null, list2, "playlists", string15, 1, 1, 0, null));
                    }
                    if (!z10) {
                        String string16 = mediaPlaybackService.getString(R.string.artists);
                        c9803h.getClass();
                        arrayList3.add(C9803H.m14131e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string16, 1, 1, 0, null));
                        String string17 = mediaPlaybackService.getString(R.string.albums);
                        c9803h.getClass();
                        arrayList3.add(C9803H.m14131e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string17, 1, 1, 0, null));
                    }
                    if (!z11) {
                        String string18 = mediaPlaybackService.getString(R.string.downloaded_music);
                        c9803h.getClass();
                        arrayList3.add(C9803H.m14131e(null, list2, "offline_content", string18, 1, 1, 0, null));
                    }
                    return arrayList3;
                }
                return enumC18475a;
            case 3:
                z11 = c9839t2.f35898f;
                z10 = c9839t2.f35897e;
                arrayList3 = (ArrayList) c9839t2.f35895c;
                List list4 = c9839t2.f35894b;
                C9797B c9797b4 = c9839t2.f35893a;
                C8541r.m11034b(objM14114c);
                c9797b2 = c9797b4;
                list2 = list4;
                zBooleanValue3 = ((Boolean) objM14114c).booleanValue();
                C9803H c9803h5 = c9797b2.f35660b;
                mediaPlaybackService = c9797b2.f35659a;
                String string19 = mediaPlaybackService.getString(R.string.shuffle_all_songs);
                C19981l.m26524f(string19, "getString(...)");
                arrayList3.add(C9803H.m14132f(c9803h5, list2, "songs", string19, null, 224));
                String string110 = mediaPlaybackService.getString(R.string.recently_added);
                c9803h = c9797b2.f35660b;
                c9803h.getClass();
                arrayList3.add(C9803H.m14131e(null, list2, "recently_added", string110, 2, 2, 0, null));
                if (!zBooleanValue3) {
                    String string111 = mediaPlaybackService.getString(R.string.playlists);
                    c9803h.getClass();
                    arrayList3.add(C9803H.m14131e(null, list2, "playlists", string111, 1, 1, 0, null));
                }
                if (!z10) {
                    String string112 = mediaPlaybackService.getString(R.string.artists);
                    c9803h.getClass();
                    arrayList3.add(C9803H.m14131e(null, list2, Relationship.ARTISTS_RELATIONSHIP_KEY, string112, 1, 1, 0, null));
                    String string113 = mediaPlaybackService.getString(R.string.albums);
                    c9803h.getClass();
                    arrayList3.add(C9803H.m14131e(null, list2, Relationship.ALBUMS_RELATIONSHIP_KEY, string113, 1, 1, 0, null));
                }
                if (!z11) {
                    String string114 = mediaPlaybackService.getString(R.string.downloaded_music);
                    c9803h.getClass();
                    arrayList3.add(C9803H.m14131e(null, list2, "offline_content", string114, 1, 1, 0, null));
                }
                return arrayList3;
            case 4:
                C8541r.m11034b(objM14114c);
                return objM14114c;
            case 5:
                C8541r.m11034b(objM14114c);
                return objM14114c;
            case 6:
                C8541r.m11034b(objM14114c);
                return objM14114c;
            case 7:
                C8541r.m11034b(objM14114c);
                return objM14114c;
            case 8:
                C8541r.m11034b(objM14114c);
                return objM14114c;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: l */
    public final Object m14123l(List list, MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9840u c9840u;
        if (abstractC18775c instanceof C9840u) {
            c9840u = (C9840u) abstractC18775c;
            int i10 = c9840u.f35906e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9840u.f35906e = i10 - Integer.MIN_VALUE;
            } else {
                c9840u = new C9840u(this, abstractC18775c);
            }
        } else {
            c9840u = new C9840u(this, abstractC18775c);
        }
        C9840u c9840u2 = c9840u;
        Object objM19376a = c9840u2.f35904c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9840u2.f35906e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            Objects.toString(list);
            C3913a.b bVar = new C3913a.b();
            bVar.m5993d(C3913a.a.ALBUM);
            bVar.m5991b(C3913a.a.COMPILATION);
            bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
            bVar.f13304p = false;
            bVar.f13347f = true;
            bVar.f13342a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.ALBUMS);
            bVar.f13343b = new C3922j(500);
            if (z10) {
                InterfaceC3919g.a aVar = InterfaceC3919g.a.Downloaded;
                bVar.f13344c = aVar;
                bVar.f13303o = aVar;
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v = mediaLibrary.mo15098v(bVar.mo5990a());
            c9840u2.f35902a = list;
            c9840u2.f35903b = this;
            c9840u2.f35906e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15098v, c9840u2);
            if (objM19376a != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            return objM19376a;
        }
        this = c9840u2.f35903b;
        list = c9840u2.f35902a;
        C8541r.m11034b(objM19376a);
        C9797B c9797b = this;
        List list2 = list;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        c9840u2.f35902a = null;
        c9840u2.f35903b = null;
        c9840u2.f35906e = 2;
        Serializable serializableM14115d = c9797b.m14115d((AbstractC10525l) objM19376a, null, 1, list2, c9840u2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m */
    public final Object m14124m(List list, int i10, MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9841v c9841v;
        if (abstractC18775c instanceof C9841v) {
            c9841v = (C9841v) abstractC18775c;
            int i11 = c9841v.f35911e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9841v.f35911e = i11 - Integer.MIN_VALUE;
            } else {
                c9841v = new C9841v(this, abstractC18775c);
            }
        } else {
            c9841v = new C9841v(this, abstractC18775c);
        }
        C9841v c9841v2 = c9841v;
        Object objM19376a = c9841v2.f35909c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9841v2.f35911e;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            Objects.toString(list);
            if (i10 >= list.size()) {
                C3914b.a aVar = new C3914b.a();
                aVar.f13342a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
                aVar.f13343b = new C3922j(500);
                if (z10) {
                    aVar.f13344c = InterfaceC3919g.a.Downloaded;
                }
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h = mediaLibrary.mo15085h(new C3914b(aVar));
                c9841v2.f35907a = list;
                c9841v2.f35908b = this;
                c9841v2.f35911e = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mMo15085h, c9841v2);
                if (objM19376a != enumC18475a) {
                }
            } else {
                c9841v2.f35911e = 3;
                Serializable serializableM14119h = m14119h(list, mediaLibrary, c9841v2);
                if (serializableM14119h != enumC18475a) {
                    return serializableM14119h;
                }
            }
        }
        if (i12 != 1) {
            if (i12 == 2) {
                C8541r.m11034b(objM19376a);
                return objM19376a;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            return objM19376a;
        }
        this = c9841v2.f35908b;
        list = c9841v2.f35907a;
        C8541r.m11034b(objM19376a);
        List list2 = list;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        c9841v2.f35907a = null;
        c9841v2.f35908b = null;
        c9841v2.f35911e = 2;
        Serializable serializableM14115d = this.m14115d((AbstractC10525l) objM19376a, null, 2, list2, c9841v2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: n */
    public final Object m14125n(List list, MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9842w c9842w;
        if (abstractC18775c instanceof C9842w) {
            c9842w = (C9842w) abstractC18775c;
            int i10 = c9842w.f35916e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9842w.f35916e = i10 - Integer.MIN_VALUE;
            } else {
                c9842w = new C9842w(this, abstractC18775c);
            }
        } else {
            c9842w = new C9842w(this, abstractC18775c);
        }
        C9842w c9842w2 = c9842w;
        Object objM19376a = c9842w2.f35914c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9842w2.f35916e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            Objects.toString(list);
            C3921i.a aVar = new C3921i.a();
            aVar.f13342a = LibraryQueryHelper.getLibrarySectionSortDescriptor(LibrarySections.PLAYLISTS);
            aVar.f13343b = new C3922j(500);
            if (z10) {
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R = mediaLibrary.mo15076R(aVar.mo5990a());
            c9842w2.f35912a = list;
            c9842w2.f35913b = this;
            c9842w2.f35916e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15076R, c9842w2);
            if (objM19376a != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            return objM19376a;
        }
        this = c9842w2.f35913b;
        list = c9842w2.f35912a;
        C8541r.m11034b(objM19376a);
        C9797B c9797b = this;
        List list2 = list;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        c9842w2.f35912a = null;
        c9842w2.f35913b = null;
        c9842w2.f35916e = 2;
        Serializable serializableM14115d = c9797b.m14115d((AbstractC10525l) objM19376a, null, 1, list2, c9842w2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: o */
    public final Object m14126o(List list, MediaLibrary mediaLibrary, AbstractC18775c abstractC18775c) throws Exception {
        C9843x c9843x;
        C9797B c9797b;
        if (abstractC18775c instanceof C9843x) {
            c9843x = (C9843x) abstractC18775c;
            int i10 = c9843x.f35922f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9843x.f35922f = i10 - Integer.MIN_VALUE;
            } else {
                c9843x = new C9843x(this, abstractC18775c);
            }
        } else {
            c9843x = new C9843x(this, abstractC18775c);
        }
        C9843x c9843x2 = c9843x;
        Object objM14117f = c9843x2.f35920d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9843x2.f35922f;
        if (i11 == 0) {
            C8541r.m11034b(objM14117f);
            Objects.toString(list);
            c9843x2.f35917a = this;
            c9843x2.f35918b = list;
            c9843x2.f35919c = this;
            c9843x2.f35922f = 1;
            objM14117f = m14117f(mediaLibrary, 12, c9843x2);
            if (objM14117f != enumC18475a) {
                c9797b = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM14117f);
            return objM14117f;
        }
        C9797B c9797b2 = c9843x2.f35919c;
        list = c9843x2.f35918b;
        C9797B c9797b3 = c9843x2.f35917a;
        C8541r.m11034b(objM14117f);
        c9797b = c9797b2;
        this = c9797b3;
        List list2 = list;
        String string = this.f35659a.getString(R.string.recently_added);
        c9843x2.f35917a = null;
        c9843x2.f35918b = null;
        c9843x2.f35919c = null;
        c9843x2.f35922f = 2;
        Serializable serializableM14115d = c9797b.m14115d((AbstractC10525l) objM14117f, string, 2, list2, c9843x2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: p */
    public final Object m14127p(List list, MediaLibrary mediaLibrary, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C9844y c9844y;
        if (abstractC18775c instanceof C9844y) {
            c9844y = (C9844y) abstractC18775c;
            int i10 = c9844y.f35927e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9844y.f35927e = i10 - Integer.MIN_VALUE;
            } else {
                c9844y = new C9844y(this, abstractC18775c);
            }
        } else {
            c9844y = new C9844y(this, abstractC18775c);
        }
        C9844y c9844y2 = c9844y;
        Object objM19376a = c9844y2.f35925c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9844y2.f35927e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            Objects.toString(list);
            C3918f.a aVar = new C3918f.a();
            C3916d c3916d = new C3916d();
            c3916d.f13312a.setRestrictExplicitLyrics(!C19404U.m25731c());
            aVar.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
            aVar.f13343b = new C3922j(500);
            aVar.f13346e = c3916d;
            aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
            aVar.f13347f = true;
            aVar.f13321n = true;
            aVar.f13344c = InterfaceC3919g.a.None;
            if (z10) {
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g = mediaLibrary.mo15084g(new C3918f(aVar));
            c9844y2.f35923a = list;
            c9844y2.f35924b = this;
            c9844y2.f35927e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15084g, c9844y2);
            if (objM19376a != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            return objM19376a;
        }
        this = c9844y2.f35924b;
        list = c9844y2.f35923a;
        C8541r.m11034b(objM19376a);
        C9797B c9797b = this;
        List list2 = list;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        c9844y2.f35923a = null;
        c9844y2.f35924b = null;
        c9844y2.f35927e = 2;
        Serializable serializableM14115d = c9797b.m14115d((AbstractC10525l) objM19376a, null, 1, list2, c9844y2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final Object m14128q(List list, AbstractC18775c abstractC18775c) {
        C9845z c9845z;
        if (abstractC18775c instanceof C9845z) {
            c9845z = (C9845z) abstractC18775c;
            int i10 = c9845z.f35932e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9845z.f35932e = i10 - Integer.MIN_VALUE;
            } else {
                c9845z = new C9845z(this, abstractC18775c);
            }
        } else {
            c9845z = new C9845z(this, abstractC18775c);
        }
        C9845z c9845z2 = c9845z;
        Object objM19376a = c9845z2.f35930c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9845z2.f35932e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return new ArrayList();
            }
            String[] strArr = (String[]) new C1723n("-").m2941h(2, (CharSequence) C10083v.m14456l0(list)).toArray(new String[0]);
            String str = strArr[0];
            String str2 = strArr[1];
            C3921i.a aVar = new C3921i.a();
            if (C19981l.m26521c(str, "non_catalog_library_playlists")) {
                LinkedHashMap linkedHashMap = C9821b.f35790g;
                R rM32291d = ((C10503a) mediaLibraryM15114d0).mo15063C(C9821b.a.m14157b(str2, str), aVar.mo5990a()).m32293h(C9796A.f35657a).m32291d();
                C19981l.m26523e(rM32291d, "null cannot be cast to non-null type kotlin.Long");
                aVar.f13361m = ((Long) rM32291d).longValue();
            } else {
                aVar.f13361m = Long.parseLong(str2);
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R = ((C10503a) mediaLibraryM15114d0).mo15076R(aVar.mo5990a());
            c9845z2.f35928a = list;
            c9845z2.f35929b = this;
            c9845z2.f35932e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mMo15076R, c9845z2);
            if (objM19376a != enumC18475a) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19376a);
            return objM19376a;
        }
        this = c9845z2.f35929b;
        list = c9845z2.f35928a;
        C8541r.m11034b(objM19376a);
        C9797B c9797b = this;
        List list2 = list;
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        c9845z2.f35928a = null;
        c9845z2.f35929b = null;
        c9845z2.f35932e = 2;
        Serializable serializableM14115d = c9797b.m14115d((AbstractC10525l) objM19376a, null, 1, list2, c9845z2);
        return serializableM14115d == enumC18475a ? enumC18475a : serializableM14115d;
    }
}
