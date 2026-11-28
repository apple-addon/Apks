package p487Xa;

import ai.C8541r;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.social.SocialBadgeResponse;
import com.apple.android.music.storeapi.model.UserProfile;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p105Eh.EnumC1101b;
import p149Gj.C1725p;
import p167Hh.C1973f;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19403T0;
import p734kb.C19908v;
import p803oi.InterfaceC21237p;
import p994zb.C25789q;

/* JADX INFO: renamed from: Xa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7759h extends C7754c {

    /* JADX INFO: renamed from: a */
    public static final a f26473a = new a();

    /* JADX INFO: renamed from: b */
    public static final C6877d f26474b;

    /* JADX INFO: renamed from: c */
    public static C4059J0 f26475c;

    /* JADX INFO: renamed from: d */
    public static C4059J0 f26476d;

    /* JADX INFO: renamed from: e */
    public static C1973f f26477e;

    /* JADX INFO: renamed from: Xa.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Xa.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26060a extends AbstractC18306a implements InterfaceC4046D {
            @Override // p292Nj.InterfaceC4046D
            public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
                a aVar = C7759h.f26473a;
            }
        }

        /* JADX INFO: renamed from: Xa.h$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialHelperExt$Companion$updateProfile$2", m24904f = "SocialHelperExt.kt", m24905l = {47, 53}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f26478a;

            /* JADX INFO: renamed from: Xa.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26061a<T> implements InterfaceC0873e {

                /* JADX INFO: renamed from: a */
                public static final C26061a<T> f26479a = new C26061a<>();

                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    SocialBadgeResponse it = (SocialBadgeResponse) obj;
                    C19981l.m26525g(it, "it");
                }
            }

            /* JADX INFO: renamed from: Xa.h$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C26062b<T> implements InterfaceC0873e {

                /* JADX INFO: renamed from: a */
                public static final C26062b<T> f26480a = new C26062b<>();

                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    Throwable e10 = (Throwable) obj;
                    C19981l.m26525g(e10, "e");
                    a aVar = C7759h.f26473a;
                }
            }

            public b() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
            
                if (r7 == r0) goto L22;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f26478a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    long jDsid = C0767v.m1394e().m26791a().dsid();
                    this.f26478a = 1;
                    obj = C25789q.m32202a(jDsid, this);
                    if (obj != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C7759h.f26477e = new C3747a(new C19908v(((Boolean) obj).booleanValue())).m32295j(C26061a.f26479a, C26062b.f26480a);
                C7759h.f26475c = null;
                return Unit.f64582a;
                UserProfile userProfile = (UserProfile) obj;
                C7768q.m10244a(userProfile);
                if (userProfile != null && userProfile.getIsOnBoarded()) {
                    C1973f c1973f = C7759h.f26477e;
                    if (c1973f != null) {
                        EnumC1101b.m1809a(c1973f);
                    }
                    C19403T0 c19403t0 = C19403T0.f62133a;
                    this.f26478a = 2;
                    obj = C19403T0.m25717e().m25680e(C19403T0.f62145m, Boolean.TRUE, this);
                }
                C7759h.f26475c = null;
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m10240c() {
            C4059J0 c4059j0 = C7759h.f26475c;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            C7759h.f26475c = C4101g.m6221c(C7759h.f26474b, new C26060a(InterfaceC4046D.a.f13735a), null, new b(2, null), 2);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX INFO: renamed from: a */
        public final Serializable m10241a(List list, AbstractC18775c abstractC18775c) {
            C7755d c7755d;
            MediaEntity[] data;
            if (abstractC18775c instanceof C7755d) {
                c7755d = (C7755d) abstractC18775c;
                int i10 = c7755d.f26459c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c7755d.f26459c = i10 - Integer.MIN_VALUE;
                } else {
                    c7755d = new C7755d(this, abstractC18775c);
                }
            } else {
                c7755d = new C7755d(this, abstractC18775c);
            }
            Object objMo30614i = c7755d.f26457a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c7755d.f26459c;
            if (i11 == 0) {
                C8541r.m11034b(objMo30614i);
                a aVar = C7759h.f26473a;
                list.size();
                c7755d.f26459c = 1;
                list.size();
                objMo30614i = MediaApiRepositoryHolder.INSTANCE.getMediaApi().mo30614i(C10083v.m14433R0(list), C0767v.m1394e().m26792d().storeFrontLanguageOrDefault(), c7755d);
                if (objMo30614i == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objMo30614i);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30614i;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return C10086y.f36820a;
            }
            ArrayList<MediaEntity> arrayList = new ArrayList();
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity.getId() != null) {
                    arrayList.add(mediaEntity);
                }
            }
            int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList, 10));
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            for (MediaEntity mediaEntity2 : arrayList) {
                String id2 = mediaEntity2.getId();
                C19981l.m26522d(id2);
                Pair pair = new Pair(id2, mediaEntity2);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX INFO: renamed from: b */
        public final Serializable m10242b(ArrayList arrayList, AbstractC18775c abstractC18775c) {
            C7756e c7756e;
            MediaEntity[] data;
            if (abstractC18775c instanceof C7756e) {
                c7756e = (C7756e) abstractC18775c;
                int i10 = c7756e.f26462c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c7756e.f26462c = i10 - Integer.MIN_VALUE;
                } else {
                    c7756e = new C7756e(this, abstractC18775c);
                }
            } else {
                c7756e = new C7756e(this, abstractC18775c);
            }
            Object objMo30614i = c7756e.f26460a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c7756e.f26462c;
            if (i11 == 0) {
                C8541r.m11034b(objMo30614i);
                a aVar = C7759h.f26473a;
                arrayList.size();
                c7756e.f26462c = 1;
                arrayList.size();
                objMo30614i = MediaApiRepositoryHolder.INSTANCE.getMediaApi().mo30614i(C10083v.m14433R0(arrayList), C0767v.m1394e().m26792d().storeFrontLanguageOrDefault(), c7756e);
                if (objMo30614i == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objMo30614i);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30614i;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return C10086y.f36820a;
            }
            ArrayList<MediaEntity> arrayList2 = new ArrayList();
            int length = data.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                MediaEntity mediaEntity = data[i12];
                if (mediaEntity.getId() != null) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if ((attributes != null ? attributes.getArtwork() : null) != null) {
                        arrayList2.add(mediaEntity);
                    }
                }
                i12++;
            }
            int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList2, 10));
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            for (MediaEntity mediaEntity2 : arrayList2) {
                String id2 = mediaEntity2.getId();
                C19981l.m26522d(id2);
                Attributes attributes2 = mediaEntity2.getAttributes();
                Artwork artwork = attributes2 != null ? attributes2.getArtwork() : null;
                C19981l.m26522d(artwork);
                Pair pair = new Pair(id2, artwork);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    }

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        f26474b = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
    }
}
