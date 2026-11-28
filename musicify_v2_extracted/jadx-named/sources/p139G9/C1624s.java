package p139G9;

import ai.C8541r;
import bi.C10055G;
import bi.C10077p;
import bi.C10085x;
import bi.C10086y;
import ci.C10360c;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.AnthemRequest;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import com.apple.android.music.mediaapi.models.anthem.Edit;
import com.apple.android.music.mediaapi.models.anthem.Edits;
import com.apple.android.music.mediaapi.models.anthem.Form;
import com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem;
import com.apple.android.music.mediaapi.models.anthem.Link;
import com.apple.android.music.mediaapi.models.anthem.Operation;
import com.apple.android.music.mediaapi.models.anthem.Results;
import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.mediaapi.models.anthem.Safety;
import com.apple.android.music.mediaapi.models.anthem.Session;
import com.apple.android.music.mediaapi.models.anthem.SuggestedEdits;
import com.apple.android.music.mediaapi.models.anthem.With;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p149Gj.C1708A;
import p222K9.EnumC3244a;
import p660gk.AbstractC18808c;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19602w;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: G9.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1624s {

    /* JADX INFO: renamed from: a */
    public final String f5258a = C1624s.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final AtomicReference<String> f5259b = new AtomicReference<>();

    /* JADX INFO: renamed from: c */
    public final AtomicReference<String> f5260c = new AtomicReference<>();

    /* JADX INFO: renamed from: d */
    public static void m2710d(AnthemResponse anthemResponse) {
        Error[] errors;
        Results results;
        Safety safety;
        ArrayList<Link> links;
        Link link;
        Results results2;
        Safety safety2;
        Results results3;
        Edit edit;
        ArrayList<Operation> operations;
        Results results4;
        With with;
        SuggestedEdits suggestedEdits;
        ArrayList<Edits> edits;
        Results results5;
        Results results6;
        Edit edit2;
        Revision revision;
        ArrayList<Operation> operations2;
        Operation operation;
        Results results7;
        Edit edit3;
        Revision revision2 = (anthemResponse == null || (results7 = anthemResponse.getResults()) == null || (edit3 = results7.getEdit()) == null) ? null : edit3.getRevision();
        if (anthemResponse != null && (results6 = anthemResponse.getResults()) != null && (edit2 = results6.getEdit()) != null && (revision = edit2.getRevision()) != null && (operations2 = revision.getOperations()) != null && (operation = operations2.get(0)) != null) {
            operation.getAction();
        }
        Session session = (anthemResponse == null || (results5 = anthemResponse.getResults()) == null) ? null : results5.getSession();
        Edits edits2 = (anthemResponse == null || (results4 = anthemResponse.getResults()) == null || (with = results4.getWith()) == null || (suggestedEdits = with.getSuggestedEdits()) == null || (edits = suggestedEdits.getEdits()) == null) ? null : edits.get(0);
        Objects.toString(anthemResponse);
        Objects.toString(anthemResponse != null ? anthemResponse.getResults() : null);
        if (revision2 != null) {
            revision2.getId();
        }
        if (revision2 != null && (operations = revision2.getOperations()) != null) {
            operations.size();
        }
        if (session != null) {
            session.getId();
        }
        if (edits2 != null) {
            edits2.getDisplayText();
        }
        if (anthemResponse != null && (results3 = anthemResponse.getResults()) != null && (edit = results3.getEdit()) != null) {
            edit.getRationale();
        }
        if (anthemResponse != null) {
            anthemResponse.getErrors();
        }
        if (anthemResponse != null && (results2 = anthemResponse.getResults()) != null && (safety2 = results2.getSafety()) != null) {
            safety2.getText();
        }
        if (anthemResponse != null && (results = anthemResponse.getResults()) != null && (safety = results.getSafety()) != null && (links = safety.getLinks()) != null && (link = links.get(0)) != null) {
            link.getText();
        }
        if (anthemResponse == null || (errors = anthemResponse.getErrors()) == null) {
            return;
        }
        for (Error error : errors) {
            error.getStatus();
            error.getCode();
            error.getTitle();
            error.getDetail();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m2711a(List list, AbstractC18775c abstractC18775c) {
        C1620o c1620o;
        MediaEntity[] data;
        MediaEntity[] data2;
        if (abstractC18775c instanceof C1620o) {
            c1620o = (C1620o) abstractC18775c;
            int i10 = c1620o.f5246d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1620o.f5246d = i10 - Integer.MIN_VALUE;
            } else {
                c1620o = new C1620o(this, abstractC18775c);
            }
        } else {
            c1620o = new C1620o(this, abstractC18775c);
        }
        Object objMo30573H = c1620o.f5244b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1620o.f5246d;
        C10086y c10086y = C10086y.f36820a;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            list.size();
            Thread.currentThread().getName();
            InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            c1620o.f5243a = this;
            c1620o.f5246d = 1;
            objMo30573H = mediaApi.mo30573H("songs", list, c10086y, c1620o);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c1620o.f5243a;
            C8541r.m11034b(objMo30573H);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
        String str = this.f5258a;
        if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
            new Integer(data2.length);
        }
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            data = new MediaEntity[0];
        }
        Map<String, Set<Integer>> idsToIndex = mediaApiResponse != null ? mediaApiResponse.getIdsToIndex() : null;
        if (idsToIndex != null) {
            new Integer(idsToIndex.size());
        }
        if (data.length == 0) {
            return c10086y;
        }
        ArrayList arrayList = new ArrayList();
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
        for (Object obj : arrayList) {
            String id2 = ((MediaEntity) obj).getId();
            C19981l.m26522d(id2);
            linkedHashMap.put(id2, obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2712b(AbstractC18775c abstractC18775c) {
        C1621p c1621p;
        if (abstractC18775c instanceof C1621p) {
            c1621p = (C1621p) abstractC18775c;
            int i10 = c1621p.f5249c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1621p.f5249c = i10 - Integer.MIN_VALUE;
            } else {
                c1621p = new C1621p(this, abstractC18775c);
            }
        } else {
            c1621p = new C1621p(this, abstractC18775c);
        }
        Object objM30560A0 = c1621p.f5247a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1621p.f5249c;
        if (i11 == 0) {
            C8541r.m11034b(objM30560A0);
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            c1621p.f5249c = 1;
            objM30560A0 = ((C24445Q) interfaceC24474aM1576h).m30560A0(C10086y.f36820a, c1621p);
            if (objM30560A0 == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM30560A0);
        }
        return (AnthemResponse) objM30560A0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m2713c(String str, String str2, String str3, ArrayList arrayList, AbstractC18775c abstractC18775c) {
        C1622q c1622q;
        if (abstractC18775c instanceof C1622q) {
            c1622q = (C1622q) abstractC18775c;
            int i10 = c1622q.f5253d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1622q.f5253d = i10 - Integer.MIN_VALUE;
            } else {
                c1622q = new C1622q(this, abstractC18775c);
            }
        } else {
            c1622q = new C1622q(this, abstractC18775c);
        }
        Object objM30574H0 = c1622q.f5251b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1622q.f5253d;
        if (i11 == 0) {
            C8541r.m11034b(objM30574H0);
            Thread.currentThread().getName();
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            Collection collection = arrayList;
            if (arrayList == null) {
                collection = C10085x.f36819a;
            }
            AnthemRequest anthemRequest = new AnthemRequest(new InitializeActionAnthem(str2, new ArrayList(collection), str3), (Form) null, (List) null, (String) null, 14, (C19976g) null);
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            String strM25053d = aVar.m25053d(AnthemRequest.INSTANCE.serializer(), anthemRequest);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM25053d, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
            c1622q.f5250a = this;
            c1622q.f5253d = 1;
            objM30574H0 = ((C24445Q) interfaceC24474aM1576h).m30574H0(c19573bM25972b, c1622q);
            if (objM30574H0 == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c1622q.f5250a;
            C8541r.m11034b(objM30574H0);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objM30574H0;
        if (anthemResponse != null) {
            this.m2715f(anthemResponse);
        }
        this.getClass();
        m2710d(anthemResponse);
        return anthemResponse;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: e */
    public final Object m2714e(String str, EnumC3244a enumC3244a, String str2, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, String str6, AbstractC18775c abstractC18775c) {
        C1623r c1623r;
        Edit edit;
        Revision revision;
        if (abstractC18775c instanceof C1623r) {
            c1623r = (C1623r) abstractC18775c;
            int i10 = c1623r.f5257d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1623r.f5257d = i10 - Integer.MIN_VALUE;
            } else {
                c1623r = new C1623r(this, abstractC18775c);
            }
        } else {
            c1623r = new C1623r(this, abstractC18775c);
        }
        Object objM30578J0 = c1623r.f5255b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1623r.f5257d;
        if (i11 == 0) {
            C8541r.m11034b(objM30578J0);
            Thread.currentThread().getName();
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            AnthemRequest anthemRequest = new AnthemRequest(new InitializeActionAnthem(str2, new ArrayList(arrayList == null ? C10085x.f36819a : arrayList), str3), new Form(str4, str5), arrayList2, (String) null, 8, (C19976g) null);
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            String strM25053d = aVar.m25053d(AnthemRequest.INSTANCE.serializer(), anthemRequest);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM25053d, C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson));
            C10360c c10360c = new C10360c();
            if (str6 != null) {
            }
            String str7 = this.f5259b.get();
            if (str7 != null) {
                c10360c.put("session", str7);
            }
            C10360c c10360cM14842b = c10360c.m14842b();
            String title = enumC3244a.getTitle();
            c1623r.f5254a = this;
            c1623r.f5257d = 1;
            objM30578J0 = ((C24445Q) interfaceC24474aM1576h).m30578J0(title, c10360cM14842b, c19573bM25972b, c1623r);
            if (objM30578J0 == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c1623r.f5254a;
            C8541r.m11034b(objM30578J0);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objM30578J0;
        String str8 = this.f5258a;
        Thread.currentThread().getName();
        if (anthemResponse != null) {
            Thread.currentThread().getName();
            this.m2715f(anthemResponse);
            Results results = anthemResponse.getResults();
            String id2 = (results == null || (edit = results.getEdit()) == null || (revision = edit.getRevision()) == null) ? null : revision.getId();
            AtomicReference<String> atomicReference = this.f5260c;
            if (id2 != null && !C1708A.m2860Q(id2)) {
                atomicReference.set(id2);
            }
            String str9 = this.f5259b.get();
            String str10 = atomicReference.get();
            Objects.toString(str9);
            Objects.toString(str10);
        }
        m2710d(anthemResponse);
        return anthemResponse;
    }

    /* JADX INFO: renamed from: f */
    public final void m2715f(AnthemResponse anthemResponse) {
        Session session;
        Results results = anthemResponse.getResults();
        String id2 = (results == null || (session = results.getSession()) == null) ? null : session.getId();
        if (id2 == null || C1708A.m2860Q(id2)) {
            return;
        }
        AtomicReference<String> atomicReference = this.f5259b;
        while (!atomicReference.compareAndSet(null, id2)) {
            if (atomicReference.get() != null) {
                String str = atomicReference.get();
                if (str == null || C1708A.m2860Q(str)) {
                    while (!atomicReference.compareAndSet(str, id2) && atomicReference.get() == str) {
                    }
                    return;
                }
                return;
            }
        }
    }
}
