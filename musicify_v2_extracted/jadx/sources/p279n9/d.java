package p279n9;

import Gj.A;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.AudioAnalysis;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p299o9.f;
import p299o9.g;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static d f65794d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65795a = d.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<p279n9.a> f65796b = new MutableLiveData<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2505d f65797c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder$fetchAudioAnalysisNoScope$1", f = "AudioAnalysisHolder.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65798a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f65800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ g f65801d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65800c = list;
            this.f65801d = gVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.f65800c, this.f65801d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f65798a;
            if (i10 == 0) {
                r.b(obj);
                this.f65798a = 1;
                if (d.this.b(this.f65800c, this.f65801d, false, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public d() {
        c cVar = Y.f13596a;
        this.f65797c = H.a(b.f26480b);
    }

    public static void a(CollectionItemView item) {
        l.g(item, "item");
        p299o9.a aVarB = p299o9.d.a().b();
        String id2 = item.getId();
        f fVarD = id2 != null ? aVarB.d(id2) : null;
        if (fVarD == null || A.Q(fVarD.f67107b)) {
            item.getTitle();
        } else {
            aVarB.c(fVarD);
        }
    }

    public static AudioAnalysis e(String id2) {
        l.g(id2, "id");
        f fVarD = p299o9.d.a().b().d(id2);
        if (fVarD == null) {
            return null;
        }
        gk.r rVar = a2.f83369a;
        rVar.getClass();
        return (AudioAnalysis) rVar.b(AudioAnalysis.INSTANCE.serializer(), fVarD.f67107b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, g gVar, boolean z10, p150gi.c cVar) {
        b bVar;
        Iterator it;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f65784g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f65784g = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object obj = bVar.f65782e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f65784g;
        if (i11 == 0) {
            r.b(obj);
            if (!list.isEmpty()) {
                it = v.S(list, 50).iterator();
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z11 = bVar.f65781d;
        it = bVar.f65780c;
        gVar = bVar.f65779b;
        d dVar = bVar.f65778a;
        r.b(obj);
        z10 = z11;
        this = dVar;
        while (it.hasNext()) {
            List list2 = (List) it.next();
            bVar.f65778a = this;
            bVar.f65779b = gVar;
            bVar.f65780c = it;
            bVar.f65781d = z10;
            bVar.f65784g = 1;
            if (this.c(list2, gVar, z10, bVar) == aVar) {
                return aVar;
            }
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object c(List list, g gVar, boolean z10, p150gi.c cVar) {
        c cVar2;
        ArrayList arrayList;
        ArrayList<String> arrayListZ;
        p299o9.a aVar;
        MediaApiResponse mediaApiResponse;
        AudioAnalysis audioAnalysis;
        MediaEntity[] entities;
        d dVar = this;
        g gVar2 = gVar;
        boolean z11 = z10;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f65793j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f65793j = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(dVar, cVar);
            }
        } else {
            cVar2 = new c(dVar, cVar);
        }
        c cVar3 = cVar2;
        Object obj = cVar3.f65791g;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar3.f65793j;
        if (i11 == 0) {
            r.b(obj);
            Objects.toString(list);
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            p299o9.a aVarB = p299o9.d.a().b();
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                throw new RuntimeException("This cannot run in the UI Thread");
            }
            Objects.toString(Thread.currentThread());
            arrayList = new ArrayList();
            arrayListZ = v.Z(list);
            if (z11) {
                arrayList.addAll(arrayListZ);
            } else {
                for (String str : arrayListZ) {
                    if (!l.c(str, "0") && e(str) == null) {
                        arrayList.add(str);
                    }
                }
            }
            boolean zIsEmpty = arrayListZ.isEmpty();
            MutableLiveData<p279n9.a> mutableLiveData = dVar.f65796b;
            if (zIsEmpty) {
                mutableLiveData.postValue(new p279n9.a(p279n9.a.EnumC0777a.ERROR));
                return Unit.f62964a;
            }
            if (arrayList.isEmpty()) {
                mutableLiveData.postValue(new p279n9.a(p279n9.a.EnumC0777a.COMPLETE));
                return Unit.f62964a;
            }
            if (arrayListZ.size() == 1 && arrayList.size() == 1) {
                String str2 = (String) v.b0(arrayList);
                Map mapS = p042bi.H.s(new Pair("include", Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "loudnessCurve,fades"));
                cVar3.f65785a = dVar;
                cVar3.f65786b = gVar2;
                cVar3.f65787c = aVarB;
                cVar3.f65788d = arrayList;
                cVar3.f65789e = arrayListZ;
                cVar3.f65790f = z11;
                cVar3.f65793j = 1;
                Object objF = mediaApi.f("songs", str2, Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY, mapS, cVar3);
                if (objF != aVar2) {
                    aVar = aVarB;
                    obj = objF;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            } else {
                Map mapS2 = p042bi.H.s(new Pair("include", Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "loudnessCurve,fades"));
                cVar3.f65785a = dVar;
                cVar3.f65786b = gVar2;
                cVar3.f65787c = aVarB;
                cVar3.f65788d = arrayList;
                cVar3.f65789e = arrayListZ;
                cVar3.f65790f = z11;
                cVar3.f65793j = 2;
                Object objH = mediaApi.H("songs", arrayList, mapS2, cVar3);
                if (objH != aVar2) {
                    aVar = aVarB;
                    obj = objH;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            }
            return aVar2;
        }
        if (i11 == 1) {
            boolean z12 = cVar3.f65790f;
            ArrayList arrayList2 = cVar3.f65789e;
            ArrayList arrayList3 = cVar3.f65788d;
            aVar = cVar3.f65787c;
            g gVar3 = cVar3.f65786b;
            d dVar2 = cVar3.f65785a;
            r.b(obj);
            arrayListZ = arrayList2;
            arrayList = arrayList3;
            gVar2 = gVar3;
            z11 = z12;
            dVar = dVar2;
            mediaApiResponse = (MediaApiResponse) obj;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z13 = cVar3.f65790f;
            ArrayList arrayList4 = cVar3.f65789e;
            ArrayList arrayList5 = cVar3.f65788d;
            aVar = cVar3.f65787c;
            g gVar4 = cVar3.f65786b;
            d dVar3 = cVar3.f65785a;
            r.b(obj);
            arrayListZ = arrayList4;
            arrayList = arrayList5;
            gVar2 = gVar4;
            z11 = z13;
            dVar = dVar3;
            mediaApiResponse = (MediaApiResponse) obj;
        }
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        String str3 = dVar.f65795a;
        arrayList.size();
        if (data != null) {
            new Integer(data.length);
        }
        Thread.currentThread().getName();
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                if (arrayListZ.size() > 1) {
                    Map<String, Relationship> relationships = mediaEntity.getRelationships();
                    Relationship relationship = relationships != null ? relationships.get(Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY) : null;
                    MediaEntity[] entities2 = relationship != null ? relationship.getEntities() : null;
                    audioAnalysis = (entities2 == null || entities2.length == 0) ? null : (AudioAnalysis) ((relationship == null || (entities = relationship.getEntities()) == null) ? null : entities[0]);
                } else {
                    audioAnalysis = (AudioAnalysis) mediaEntity;
                }
                if (audioAnalysis != null) {
                    gk.r rVar = a2.f83369a;
                    rVar.getClass();
                    String strD = rVar.d(AudioAnalysis.INSTANCE.serializer(), audioAnalysis);
                    String id2 = audioAnalysis.getId();
                    if (id2 != null && !A.Q(id2)) {
                        Fades fades = audioAnalysis.getFades();
                        int i12 = ((fades != null ? fades.getFadeIn() : null) == null || fades.getFadeOut() == null) ? 0 : 1;
                        int iOrdinal = gVar2.ordinal();
                        if (z11) {
                            String id3 = audioAnalysis.getId();
                            l.d(id3);
                            f fVarD = aVar.d(id3);
                            if ((fVarD != null ? new Integer(fVarD.f67108c) : null) != null) {
                                iOrdinal = fVarD.f67108c;
                            }
                        }
                        String id4 = audioAnalysis.getId();
                        l.d(id4);
                        aVar.a(new f(id4, strD, iOrdinal, System.currentTimeMillis(), i12));
                        MutableLiveData<p279n9.a> mutableLiveData2 = dVar.f65796b;
                        l.d(audioAnalysis.getId());
                        mutableLiveData2.postValue(new p279n9.a(p279n9.a.EnumC0777a.COMPLETE));
                        audioAnalysis.getId();
                    }
                } else {
                    Objects.toString(audioAnalysis);
                }
            }
        }
        return Unit.f62964a;
    }

    public final void d(List<String> idsList, g source) {
        l.g(idsList, "idsList");
        l.g(source, "source");
        c cVar = Y.f13596a;
        C1699g.c(this.f65797c, b.f26480b, null, new a(idsList, source, null), 2);
    }
}
