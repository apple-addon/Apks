package G9;

import Gj.A;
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
import gk.AbstractC5005c;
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
import jk.B;
import jk.C;
import jk.w;
import kotlin.jvm.internal.C5263g;
import p042bi.G;
import p042bi.x;
import p042bi.y;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5220a = s.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<String> f5221b = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<String> f5222c = new AtomicReference<>();

    public static void d(AnthemResponse anthemResponse) {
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
    public final Serializable a(List list, p150gi.c cVar) {
        o oVar;
        MediaEntity[] data;
        MediaEntity[] data2;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f5208d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f5208d = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objH = oVar.f5206b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f5208d;
        y yVar = y.f36259a;
        if (i11 == 0) {
            p020ai.r.b(objH);
            list.size();
            Thread.currentThread().getName();
            InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            oVar.f5205a = this;
            oVar.f5208d = 1;
            objH = mediaApi.H("songs", list, yVar, oVar);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = oVar.f5205a;
            p020ai.r.b(objH);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objH;
        String str = this.f5220a;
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
            return yVar;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : data) {
            if (mediaEntity.getId() != null) {
                arrayList.add(mediaEntity);
            }
        }
        int iN = G.n(p042bi.p.A(arrayList, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Object obj : arrayList) {
            String id2 = ((MediaEntity) obj).getId();
            kotlin.jvm.internal.l.d(id2);
            linkedHashMap.put(id2, obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p150gi.c cVar) {
        p pVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f5211c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f5211c = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object objA0 = pVar.f5209a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = pVar.f5211c;
        if (i11 == 0) {
            p020ai.r.b(objA0);
            InterfaceC6589a interfaceC6589aH = E.a.h();
            pVar.f5211c = 1;
            objA0 = ((Q) interfaceC6589aH).A0(y.f36259a, pVar);
            if (objA0 == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA0);
        }
        return (AnthemResponse) objA0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, String str3, ArrayList arrayList, p150gi.c cVar) {
        q qVar;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f5215d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f5215d = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object objH0 = qVar.f5213b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = qVar.f5215d;
        if (i11 == 0) {
            p020ai.r.b(objH0);
            Thread.currentThread().getName();
            InterfaceC6589a interfaceC6589aH = E.a.h();
            Collection collection = arrayList;
            if (arrayList == null) {
                collection = x.f36258a;
            }
            AnthemRequest anthemRequest = new AnthemRequest(new InitializeActionAnthem(str2, new ArrayList(collection), str3), (Form) null, (List) null, (String) null, 14, (C5263g) null);
            AbstractC5005c.a aVar2 = AbstractC5005c.f58899d;
            aVar2.getClass();
            String strD = aVar2.d(AnthemRequest.INSTANCE.serializer(), anthemRequest);
            Pattern pattern = w.f61470e;
            B b10 = C.a.b(strD, w.a.b(AppleHeaderName.ContentTypeApplicationJson));
            qVar.f5212a = this;
            qVar.f5215d = 1;
            objH0 = ((Q) interfaceC6589aH).H0(b10, qVar);
            if (objH0 == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = qVar.f5212a;
            p020ai.r.b(objH0);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objH0;
        if (anthemResponse != null) {
            this.f(anthemResponse);
        }
        this.getClass();
        d(anthemResponse);
        return anthemResponse;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(String str, K9.a aVar, String str2, String str3, ArrayList arrayList, String str4, String str5, ArrayList arrayList2, String str6, p150gi.c cVar) {
        r rVar;
        Edit edit;
        Revision revision;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f5219d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f5219d = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar);
            }
        } else {
            rVar = new r(this, cVar);
        }
        Object objJ0 = rVar.f5217b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f5219d;
        if (i11 == 0) {
            p020ai.r.b(objJ0);
            Thread.currentThread().getName();
            InterfaceC6589a interfaceC6589aH = E.a.h();
            AnthemRequest anthemRequest = new AnthemRequest(new InitializeActionAnthem(str2, new ArrayList(arrayList == null ? x.f36258a : arrayList), str3), new Form(str4, str5), arrayList2, (String) null, 8, (C5263g) null);
            AbstractC5005c.a aVar3 = AbstractC5005c.f58899d;
            aVar3.getClass();
            String strD = aVar3.d(AnthemRequest.INSTANCE.serializer(), anthemRequest);
            Pattern pattern = w.f61470e;
            B b10 = C.a.b(strD, w.a.b(AppleHeaderName.ContentTypeApplicationJson));
            p064ci.c cVar2 = new p064ci.c();
            if (str6 != null) {
            }
            String str7 = this.f5221b.get();
            if (str7 != null) {
                cVar2.put("session", str7);
            }
            p064ci.c cVarB = cVar2.b();
            String title = aVar.getTitle();
            rVar.f5216a = this;
            rVar.f5219d = 1;
            objJ0 = ((Q) interfaceC6589aH).J0(title, cVarB, b10, rVar);
            if (objJ0 == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = rVar.f5216a;
            p020ai.r.b(objJ0);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objJ0;
        String str8 = this.f5220a;
        Thread.currentThread().getName();
        if (anthemResponse != null) {
            Thread.currentThread().getName();
            this.f(anthemResponse);
            Results results = anthemResponse.getResults();
            String id2 = (results == null || (edit = results.getEdit()) == null || (revision = edit.getRevision()) == null) ? null : revision.getId();
            AtomicReference<String> atomicReference = this.f5222c;
            if (id2 != null && !A.Q(id2)) {
                atomicReference.set(id2);
            }
            String str9 = this.f5221b.get();
            String str10 = atomicReference.get();
            Objects.toString(str9);
            Objects.toString(str10);
        }
        d(anthemResponse);
        return anthemResponse;
    }

    public final void f(AnthemResponse anthemResponse) {
        Session session;
        Results results = anthemResponse.getResults();
        String id2 = (results == null || (session = results.getSession()) == null) ? null : session.getId();
        if (id2 == null || A.Q(id2)) {
            return;
        }
        AtomicReference<String> atomicReference = this.f5221b;
        while (!atomicReference.compareAndSet(null, id2)) {
            if (atomicReference.get() != null) {
                String str = atomicReference.get();
                if (str == null || A.Q(str)) {
                    while (!atomicReference.compareAndSet(str, id2) && atomicReference.get() == str) {
                    }
                    return;
                }
                return;
            }
        }
    }
}
