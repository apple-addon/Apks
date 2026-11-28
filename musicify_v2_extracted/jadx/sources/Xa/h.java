package Xa;

import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.social.SocialBadgeResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26124a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2505d f26125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static J0 f26126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static J0 f26127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Hh.f f26128e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Xa.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0271a extends p108ei.a implements D {
            @Override // Nj.D
            public final void handleException(p108ei.e eVar, Throwable th2) {
                a aVar = h.f26124a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.social.SocialHelperExt$Companion$updateProfile$2", f = "SocialHelperExt.kt", l = {47, 53}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26129a;

            /* JADX INFO: renamed from: Xa.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0272a<T> implements Dh.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0272a<T> f26130a = new C0272a<>();

                @Override // Dh.e
                public final void accept(Object obj) {
                    SocialBadgeResponse it = (SocialBadgeResponse) obj;
                    kotlin.jvm.internal.l.g(it, "it");
                }
            }

            /* JADX INFO: renamed from: Xa.h$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0273b<T> implements Dh.e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0273b<T> f26131a = new C0273b<>();

                @Override // Dh.e
                public final void accept(Object obj) {
                    Throwable e10 = (Throwable) obj;
                    kotlin.jvm.internal.l.g(e10, "e");
                    a aVar = h.f26124a;
                }
            }

            public b() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
            
                if (r7 == r0) goto L22;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r6.f26129a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r7)
                    goto L5e
                L10:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L18:
                    p020ai.r.b(r7)
                    goto L37
                L1c:
                    p020ai.r.b(r7)
                    D1.v.e()
                    lb.b r7 = D1.v.e()
                    com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()
                    long r4 = r7.dsid()
                    r6.f26129a = r3
                    java.lang.Object r7 = p516zb.q.a(r4, r6)
                    if (r7 != r0) goto L37
                    goto L5d
                L37:
                    com.apple.android.music.storeapi.model.UserProfile r7 = (com.apple.android.music.storeapi.model.UserProfile) r7
                    Xa.q.a(r7)
                    if (r7 == 0) goto L78
                    boolean r7 = r7.getIsOnBoarded()
                    if (r7 != r3) goto L78
                    Hh.f r7 = Xa.h.f26128e
                    if (r7 == 0) goto L4b
                    Eh.b.a(r7)
                L4b:
                    ja.T0 r7 = p202ja.T0.f60558a
                    r6.f26129a = r2
                    ja.E0 r7 = p202ja.T0.e()
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60569m
                    java.lang.Object r7 = r7.e(r2, r1, r6)
                    if (r7 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r6 = r7.booleanValue()
                    kb.v r7 = new kb.v
                    r7.<init>(r6)
                    Mh.a r6 = new Mh.a
                    r6.<init>(r7)
                    Xa.h$a$b$a<T> r7 = Xa.h.a.b.C0272a.f26130a
                    Xa.h$a$b$b<T> r0 = Xa.h.a.b.C0273b.f26131a
                    Hh.f r6 = r6.j(r7, r0)
                    Xa.h.f26128e = r6
                L78:
                    r6 = 0
                    Xa.h.f26126c = r6
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: Xa.h.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public static void c() {
            J0 j10 = h.f26126c;
            if (j10 != null) {
                j10.a(null);
            }
            h.f26126c = C1699g.c(h.f26125b, new C0271a(D.a.f13561a), null, new b(2, null), 2);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Serializable a(List list, p150gi.c cVar) {
            d dVar;
            MediaEntity[] data;
            if (cVar instanceof d) {
                dVar = (d) cVar;
                int i10 = dVar.f26110c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    dVar.f26110c = i10 - Integer.MIN_VALUE;
                } else {
                    dVar = new d(this, cVar);
                }
            } else {
                dVar = new d(this, cVar);
            }
            Object objI = dVar.f26108a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = dVar.f26110c;
            if (i11 == 0) {
                p020ai.r.b(objI);
                a aVar2 = h.f26124a;
                list.size();
                dVar.f26110c = 1;
                list.size();
                objI = MediaApiRepositoryHolder.INSTANCE.getMediaApi().i(p042bi.v.R0(list), D1.v.e().d().storeFrontLanguageOrDefault(), dVar);
                if (objI == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objI);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objI;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return p042bi.y.f36259a;
            }
            ArrayList<MediaEntity> arrayList = new ArrayList();
            for (MediaEntity mediaEntity : data) {
                if (mediaEntity.getId() != null) {
                    arrayList.add(mediaEntity);
                }
            }
            int iN = p042bi.G.n(p042bi.p.A(arrayList, 10));
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            for (MediaEntity mediaEntity2 : arrayList) {
                String id2 = mediaEntity2.getId();
                kotlin.jvm.internal.l.d(id2);
                Pair pair = new Pair(id2, mediaEntity2);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Serializable b(ArrayList arrayList, p150gi.c cVar) {
            e eVar;
            MediaEntity[] data;
            if (cVar instanceof e) {
                eVar = (e) cVar;
                int i10 = eVar.f26113c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    eVar.f26113c = i10 - Integer.MIN_VALUE;
                } else {
                    eVar = new e(this, cVar);
                }
            } else {
                eVar = new e(this, cVar);
            }
            Object objI = eVar.f26111a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = eVar.f26113c;
            if (i11 == 0) {
                p020ai.r.b(objI);
                a aVar2 = h.f26124a;
                arrayList.size();
                eVar.f26113c = 1;
                arrayList.size();
                objI = MediaApiRepositoryHolder.INSTANCE.getMediaApi().i(p042bi.v.R0(arrayList), D1.v.e().d().storeFrontLanguageOrDefault(), eVar);
                if (objI == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objI);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objI;
            if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
                return p042bi.y.f36259a;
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
            int iN = p042bi.G.n(p042bi.p.A(arrayList2, 10));
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            for (MediaEntity mediaEntity2 : arrayList2) {
                String id2 = mediaEntity2.getId();
                kotlin.jvm.internal.l.d(id2);
                Attributes attributes2 = mediaEntity2.getAttributes();
                Artwork artwork = attributes2 != null ? attributes2.getArtwork() : null;
                kotlin.jvm.internal.l.d(artwork);
                Pair pair = new Pair(id2, artwork);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    }

    static {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        f26125b = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b));
    }
}
