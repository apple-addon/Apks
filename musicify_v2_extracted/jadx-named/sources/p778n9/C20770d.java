package p778n9;

import ai.C8541r;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.AudioAnalysis;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p660gk.C18823r;
import p794o9.C21141d;
import p794o9.C21143f;
import p794o9.EnumC21144g;
import p794o9.InterfaceC21138a;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;
import p950x9.C25000a2;

/* JADX INFO: renamed from: n9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20770d {

    /* JADX INFO: renamed from: d */
    public static C20770d f67450d;

    /* JADX INFO: renamed from: a */
    public final String f67451a = C20770d.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final MutableLiveData<C20767a> f67452b = new MutableLiveData<>();

    /* JADX INFO: renamed from: c */
    public final C6877d f67453c;

    /* JADX INFO: renamed from: n9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder$fetchAudioAnalysisNoScope$1", m24904f = "AudioAnalysisHolder.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f67454a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List<String> f67456c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EnumC21144g f67457d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, EnumC21144g enumC21144g, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f67456c = list;
            this.f67457d = enumC21144g;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C20770d.this.new a(this.f67456c, this.f67457d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f67454a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f67454a = 1;
                if (C20770d.this.m27364b(this.f67456c, this.f67457d, false, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C20770d() {
        C7858c c7858c = C4087Y.f13770a;
        this.f67453c = C4054H.m6142a(ExecutorC7857b.f26834b);
    }

    /* JADX INFO: renamed from: a */
    public static void m27362a(CollectionItemView item) {
        C19981l.m26525g(item, "item");
        InterfaceC21138a interfaceC21138aMo16861b = C21141d.m27856a().mo16861b();
        String id2 = item.getId();
        C21143f c21143fMo27855d = id2 != null ? interfaceC21138aMo16861b.mo27855d(id2) : null;
        if (c21143fMo27855d == null || C1708A.m2860Q(c21143fMo27855d.f68781b)) {
            item.getTitle();
        } else {
            interfaceC21138aMo16861b.mo27854c(c21143fMo27855d);
        }
    }

    /* JADX INFO: renamed from: e */
    public static AudioAnalysis m27363e(String id2) {
        C19981l.m26525g(id2, "id");
        C21143f c21143fMo27855d = C21141d.m27856a().mo16861b().mo27855d(id2);
        if (c21143fMo27855d == null) {
            return null;
        }
        C18823r c18823r = C25000a2.f85223a;
        c18823r.getClass();
        return (AudioAnalysis) c18823r.m25051b(AudioAnalysis.INSTANCE.serializer(), c21143fMo27855d.f68781b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m27364b(List list, EnumC21144g enumC21144g, boolean z10, AbstractC18775c abstractC18775c) {
        C20768b c20768b;
        Iterator it;
        if (abstractC18775c instanceof C20768b) {
            c20768b = (C20768b) abstractC18775c;
            int i10 = c20768b.f67440g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20768b.f67440g = i10 - Integer.MIN_VALUE;
            } else {
                c20768b = new C20768b(this, abstractC18775c);
            }
        } else {
            c20768b = new C20768b(this, abstractC18775c);
        }
        Object obj = c20768b.f67438e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20768b.f67440g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (!list.isEmpty()) {
                it = C10083v.m14434S(list, 50).iterator();
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z11 = c20768b.f67437d;
        it = c20768b.f67436c;
        enumC21144g = c20768b.f67435b;
        C20770d c20770d = c20768b.f67434a;
        C8541r.m11034b(obj);
        z10 = z11;
        this = c20770d;
        while (it.hasNext()) {
            List list2 = (List) it.next();
            c20768b.f67434a = this;
            c20768b.f67435b = enumC21144g;
            c20768b.f67436c = it;
            c20768b.f67437d = z10;
            c20768b.f67440g = 1;
            if (this.m27365c(list2, enumC21144g, z10, c20768b) == enumC18475a) {
                return enumC18475a;
            }
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: c */
    public final Object m27365c(List list, EnumC21144g enumC21144g, boolean z10, AbstractC18775c abstractC18775c) {
        C20769c c20769c;
        ArrayList arrayList;
        ArrayList<String> arrayListM14444Z;
        InterfaceC21138a interfaceC21138a;
        MediaApiResponse mediaApiResponse;
        AudioAnalysis audioAnalysis;
        MediaEntity[] entities;
        C20770d c20770d = this;
        EnumC21144g enumC21144g2 = enumC21144g;
        boolean z11 = z10;
        if (abstractC18775c instanceof C20769c) {
            c20769c = (C20769c) abstractC18775c;
            int i10 = c20769c.f67449j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20769c.f67449j = i10 - Integer.MIN_VALUE;
            } else {
                c20769c = new C20769c(c20770d, abstractC18775c);
            }
        } else {
            c20769c = new C20769c(c20770d, abstractC18775c);
        }
        C20769c c20769c2 = c20769c;
        Object obj = c20769c2.f67447g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20769c2.f67449j;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(list);
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            InterfaceC21138a interfaceC21138aMo16861b = C21141d.m27856a().mo16861b();
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                throw new RuntimeException("This cannot run in the UI Thread");
            }
            Objects.toString(Thread.currentThread());
            arrayList = new ArrayList();
            arrayListM14444Z = C10083v.m14444Z(list);
            if (z11) {
                arrayList.addAll(arrayListM14444Z);
            } else {
                for (String str : arrayListM14444Z) {
                    if (!C19981l.m26521c(str, "0") && m27363e(str) == null) {
                        arrayList.add(str);
                    }
                }
            }
            boolean zIsEmpty = arrayListM14444Z.isEmpty();
            MutableLiveData<C20767a> mutableLiveData = c20770d.f67452b;
            if (zIsEmpty) {
                mutableLiveData.postValue(new C20767a(C20767a.a.ERROR));
                return Unit.f64582a;
            }
            if (arrayList.isEmpty()) {
                mutableLiveData.postValue(new C20767a(C20767a.a.COMPLETE));
                return Unit.f64582a;
            }
            if (arrayListM14444Z.size() == 1 && arrayList.size() == 1) {
                String str2 = (String) C10083v.m14446b0(arrayList);
                Map mapM14324s = C10056H.m14324s(new Pair("include", Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "loudnessCurve,fades"));
                c20769c2.f67441a = c20770d;
                c20769c2.f67442b = enumC21144g2;
                c20769c2.f67443c = interfaceC21138aMo16861b;
                c20769c2.f67444d = arrayList;
                c20769c2.f67445e = arrayListM14444Z;
                c20769c2.f67446f = z11;
                c20769c2.f67449j = 1;
                Object objMo30608f = mediaApi.mo30608f("songs", str2, Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY, mapM14324s, c20769c2);
                if (objMo30608f != enumC18475a) {
                    interfaceC21138a = interfaceC21138aMo16861b;
                    obj = objMo30608f;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            } else {
                Map mapM14324s2 = C10056H.m14324s(new Pair("include", Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "loudnessCurve,fades"));
                c20769c2.f67441a = c20770d;
                c20769c2.f67442b = enumC21144g2;
                c20769c2.f67443c = interfaceC21138aMo16861b;
                c20769c2.f67444d = arrayList;
                c20769c2.f67445e = arrayListM14444Z;
                c20769c2.f67446f = z11;
                c20769c2.f67449j = 2;
                Object objMo30573H = mediaApi.mo30573H("songs", arrayList, mapM14324s2, c20769c2);
                if (objMo30573H != enumC18475a) {
                    interfaceC21138a = interfaceC21138aMo16861b;
                    obj = objMo30573H;
                    mediaApiResponse = (MediaApiResponse) obj;
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            boolean z12 = c20769c2.f67446f;
            ArrayList arrayList2 = c20769c2.f67445e;
            ArrayList arrayList3 = c20769c2.f67444d;
            interfaceC21138a = c20769c2.f67443c;
            EnumC21144g enumC21144g3 = c20769c2.f67442b;
            C20770d c20770d2 = c20769c2.f67441a;
            C8541r.m11034b(obj);
            arrayListM14444Z = arrayList2;
            arrayList = arrayList3;
            enumC21144g2 = enumC21144g3;
            z11 = z12;
            c20770d = c20770d2;
            mediaApiResponse = (MediaApiResponse) obj;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z13 = c20769c2.f67446f;
            ArrayList arrayList4 = c20769c2.f67445e;
            ArrayList arrayList5 = c20769c2.f67444d;
            interfaceC21138a = c20769c2.f67443c;
            EnumC21144g enumC21144g4 = c20769c2.f67442b;
            C20770d c20770d3 = c20769c2.f67441a;
            C8541r.m11034b(obj);
            arrayListM14444Z = arrayList4;
            arrayList = arrayList5;
            enumC21144g2 = enumC21144g4;
            z11 = z13;
            c20770d = c20770d3;
            mediaApiResponse = (MediaApiResponse) obj;
        }
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        String str3 = c20770d.f67451a;
        arrayList.size();
        if (data != null) {
            new Integer(data.length);
        }
        Thread.currentThread().getName();
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                if (arrayListM14444Z.size() > 1) {
                    Map<String, Relationship> relationships = mediaEntity.getRelationships();
                    Relationship relationship = relationships != null ? relationships.get(Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY) : null;
                    MediaEntity[] entities2 = relationship != null ? relationship.getEntities() : null;
                    audioAnalysis = (entities2 == null || entities2.length == 0) ? null : (AudioAnalysis) ((relationship == null || (entities = relationship.getEntities()) == null) ? null : entities[0]);
                } else {
                    audioAnalysis = (AudioAnalysis) mediaEntity;
                }
                if (audioAnalysis != null) {
                    C18823r c18823r = C25000a2.f85223a;
                    c18823r.getClass();
                    String strM25053d = c18823r.m25053d(AudioAnalysis.INSTANCE.serializer(), audioAnalysis);
                    String id2 = audioAnalysis.getId();
                    if (id2 != null && !C1708A.m2860Q(id2)) {
                        Fades fades = audioAnalysis.getFades();
                        int i12 = ((fades != null ? fades.getFadeIn() : null) == null || fades.getFadeOut() == null) ? 0 : 1;
                        int iOrdinal = enumC21144g2.ordinal();
                        if (z11) {
                            String id3 = audioAnalysis.getId();
                            C19981l.m26522d(id3);
                            C21143f c21143fMo27855d = interfaceC21138a.mo27855d(id3);
                            if ((c21143fMo27855d != null ? new Integer(c21143fMo27855d.f68782c) : null) != null) {
                                iOrdinal = c21143fMo27855d.f68782c;
                            }
                        }
                        String id4 = audioAnalysis.getId();
                        C19981l.m26522d(id4);
                        interfaceC21138a.mo27852a(new C21143f(id4, strM25053d, iOrdinal, System.currentTimeMillis(), i12));
                        MutableLiveData<C20767a> mutableLiveData2 = c20770d.f67452b;
                        C19981l.m26522d(audioAnalysis.getId());
                        mutableLiveData2.postValue(new C20767a(C20767a.a.COMPLETE));
                        audioAnalysis.getId();
                    }
                } else {
                    Objects.toString(audioAnalysis);
                }
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public final void m27366d(List<String> idsList, EnumC21144g source) {
        C19981l.m26525g(idsList, "idsList");
        C19981l.m26525g(source, "source");
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(this.f67453c, ExecutorC7857b.f26834b, null, new a(idsList, source, null), 2);
    }
}
