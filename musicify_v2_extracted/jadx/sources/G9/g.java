package G9;

import C9.G;
import F7.C1126e;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import com.apple.android.music.mediaapi.models.anthem.AnthemTrack;
import com.apple.android.music.mediaapi.models.anthem.Edit;
import com.apple.android.music.mediaapi.models.anthem.Idea;
import com.apple.android.music.mediaapi.models.anthem.Link;
import com.apple.android.music.mediaapi.models.anthem.MoveOperation;
import com.apple.android.music.mediaapi.models.anthem.Operation;
import com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation;
import com.apple.android.music.mediaapi.models.anthem.RemoveOperation;
import com.apple.android.music.mediaapi.models.anthem.Results;
import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.mediaapi.models.anthem.Safety;
import com.apple.android.music.mediaapi.models.anthem.UpdateOperation;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.P0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5158a = g.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f5159b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5160c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f5161d = new s();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5162a;

        static {
            int[] iArr = new int[K9.a.values().length];
            try {
                iArr[K9.a.QUERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K9.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[K9.a.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[K9.a.REORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[K9.a.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[K9.a.INIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5162a = iArr;
        }
    }

    public static f b(AnthemResponse anthemResponse) {
        Results results;
        Safety safety;
        String label;
        Link link;
        String url;
        Link link2;
        if (anthemResponse == null || (results = anthemResponse.getResults()) == null || (safety = results.getSafety()) == null) {
            return null;
        }
        String text = safety.getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        ArrayList<Link> links = safety.getLinks();
        if (links == null || (link2 = (Link) v.e0(0, links)) == null || (label = link2.getLabel()) == null) {
            label = "";
        }
        ArrayList<Link> links2 = safety.getLinks();
        if (links2 != null && (link = (Link) v.e0(0, links2)) != null && (url = link.getUrl()) != null) {
            str = url;
        }
        return new f(text, label, str);
    }

    public static b c(K9.a aVar, AnthemResponse anthemResponse) {
        K6.a aVar2;
        Error error;
        if (anthemResponse == null) {
            return new b(K6.a.ANTHEM_NETWORK, "Timeout");
        }
        switch (a.f5162a[aVar.ordinal()]) {
            case 1:
                aVar2 = K6.a.ANTHEM_QUERY;
                break;
            case 2:
                aVar2 = K6.a.ANTHEM_QUICK_ACTION_ADD;
                break;
            case 3:
                aVar2 = K6.a.ANTHEM_QUICK_ACTION_REFRESH;
                break;
            case 4:
                aVar2 = K6.a.ANTHEM_QUICK_ACTION_REORDER;
                break;
            case 5:
                aVar2 = K6.a.ANTHEM_QUICK_ACTION_TITLE;
                break;
            case 6:
                aVar2 = K6.a.ANTHEM_INIT;
                break;
            default:
                throw new p020ai.n();
        }
        Error[] errors = anthemResponse.getErrors();
        if (errors == null || (error = (Error) p042bi.n.W(0, errors)) == null) {
            return null;
        }
        error.toString();
        p080dc.c.c(new Exception("ErrorType:" + aVar2 + " , action = " + aVar + " ,  Message=" + error));
        return new b(aVar2, error.toString());
    }

    /* JADX WARN: Code duplicated, block: B:77:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x007c A[SYNTHETIC] */
    public final Object a(AnthemResponse anthemResponse, p150gi.c cVar) throws Exception {
        h hVar;
        Results results;
        Edit edit;
        Revision revision;
        Object obj;
        Object fVar;
        Object cVar2;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f5167e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f5167e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objI = hVar.f5165c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f5167e;
        if (i11 == 0) {
            p020ai.r.b(objI);
            if (anthemResponse == null || (results = anthemResponse.getResults()) == null || (edit = results.getEdit()) == null || (revision = edit.getRevision()) == null) {
                return null;
            }
            hVar.f5163a = this;
            hVar.f5164b = revision;
            hVar.f5167e = 1;
            objI = i(revision, hVar);
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Revision revision2 = hVar.f5164b;
            g gVar = hVar.f5163a;
            p020ai.r.b(objI);
            revision = revision2;
            this = gVar;
        }
        Map map = (Map) objI;
        this.getClass();
        revision.getId();
        revision.getOperations().size();
        C1126e c1126e = new C1126e(this, map);
        ArrayList<Operation> operations = revision.getOperations();
        ArrayList arrayList = new ArrayList();
        for (Operation anthemOp : operations) {
            if (anthemOp instanceof AddOperation) {
                Object objInvoke = c1126e.invoke(anthemOp);
                if (objInvoke == null) {
                    fVar = null;
                } else {
                    obj = objInvoke;
                }
                if (fVar != null) {
                    arrayList.add(fVar);
                }
            } else {
                obj = null;
            }
            kotlin.jvm.internal.l.g(anthemOp, "anthemOp");
            if (!(anthemOp instanceof AddOperation)) {
                if (anthemOp instanceof RemoveOperation) {
                    cVar2 = new o8.a.d(14, (Object) null, ((RemoveOperation) anthemOp).getItemUUID(), (String) null);
                } else if (anthemOp instanceof MoveOperation) {
                    MoveOperation moveOperation = (MoveOperation) anthemOp;
                    cVar2 = new o8.a.c(moveOperation.getItemUUID(), moveOperation.getPositionUUID(), d.a(moveOperation.getPositionType(), moveOperation.getInsertUUID()), null, null);
                } else if (anthemOp instanceof RemoveAllOperation) {
                    List<String> idsList = ((RemoveAllOperation) anthemOp).getIdsList();
                    ArrayList arrayList2 = new ArrayList(p042bi.p.A(idsList, 10));
                    Iterator<T> it = idsList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new o8.a.d(14, (Object) null, (String) it.next(), (String) null));
                    }
                    fVar = new o8.a.e(arrayList2);
                } else {
                    if (!(anthemOp instanceof UpdateOperation)) {
                        throw new p020ai.n();
                    }
                    p064ci.c cVar3 = new p064ci.c();
                    String name = ((UpdateOperation) anthemOp).getName();
                    if (name != null) {
                        cVar3.put("playlist_name_key", name);
                    }
                    fVar = new o8.a.f(cVar3.b());
                }
                fVar = cVar2;
            } else {
                if (obj == null) {
                    throw new IllegalArgumentException("value must be provided for AddOperation");
                }
                AddOperation addOperation = (AddOperation) anthemOp;
                String itemUUID = addOperation.getItemUUID();
                if (itemUUID == null) {
                    throw new IllegalStateException("AddOperation.itemUUID must not be null");
                }
                String positionUUID = addOperation.getPositionUUID();
                if (positionUUID == null) {
                    throw new IllegalStateException("AddOperation.positionUUID must not be null");
                }
                fVar = new p298o8.a.C0786a(itemUUID, positionUUID, obj, d.a(addOperation.getPositionType(), addOperation.getInsertUUID()), null);
            }
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        String id2 = revision.getId();
        p298o8.h hVar2 = new p298o8.h(id2, arrayList);
        this.f5159b.put(id2, hVar2);
        return new e(hVar2, map);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(p150gi.c cVar) {
        i iVar;
        ArrayList<Idea> playlistIdeas;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f5170c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f5170c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objB = iVar.f5168a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f5170c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            iVar.f5170c = 1;
            objB = this.f5161d.b(iVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objB);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objB;
        if (anthemResponse == null || (playlistIdeas = anthemResponse.getPlaylistIdeas()) == null) {
            return x.f36258a;
        }
        ArrayList arrayList = new ArrayList(p042bi.p.A(playlistIdeas, 10));
        for (Idea idea : playlistIdeas) {
            arrayList.add(new c(idea.getDisplayText(), idea.getQueryText()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object e(String str, String str2, String str3, List list, p150gi.c cVar) {
        j jVar;
        ArrayList arrayList;
        Results results;
        Edit edit;
        String rationale;
        g gVar = this;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f5174d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f5174d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(gVar, cVar);
            }
        } else {
            jVar = new j(gVar, cVar);
        }
        j jVar2 = jVar;
        Object objC = jVar2.f5172b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar2.f5174d;
        if (i11 == 0) {
            p020ai.r.b(objC);
            if (list != null) {
                List<K9.g> list2 = list;
                arrayList = new ArrayList(p042bi.p.A(list2, 10));
                for (K9.g playlistEditItem : list2) {
                    kotlin.jvm.internal.l.g(playlistEditItem, "playlistEditItem");
                    String id2 = playlistEditItem.f10721e.getId();
                    if (id2 == null) {
                        id2 = "";
                    }
                    arrayList.add(new AnthemTrack(id2, (String) null, playlistEditItem.f10717a, playlistEditItem.f10718b, 2, (C5263g) null));
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            jVar2.f5171a = gVar;
            jVar2.f5174d = 1;
            objC = gVar.f5161d.c(str, str2, str3, arrayList2, jVar2);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = jVar2.f5171a;
            p020ai.r.b(objC);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objC;
        if (anthemResponse != null && (results = anthemResponse.getResults()) != null && (edit = results.getEdit()) != null && (rationale = edit.getRationale()) != null) {
            gVar.f5160c.add(rationale);
        }
        K9.a aVar2 = K9.a.INIT;
        gVar.getClass();
        return new G9.a(c(aVar2, anthemResponse), b(anthemResponse), 4);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.util.ArrayList] */
    public final Object f(K9.a aVar, String str, String str2, String str3, String str4, String str5, List list, String str6, List list2, p150gi.c cVar) throws Exception {
        k kVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        Object obj;
        K9.a aVar2;
        char c10;
        Object updateOperation;
        ?? U10;
        AddOperation addOperationB;
        K9.a aVar3;
        AnthemResponse anthemResponse;
        b bVar;
        g gVar;
        f fVar;
        Results results;
        Edit edit;
        String rationale;
        e eVar;
        K6.a aVar4;
        g gVar2 = this;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f5182h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                kVar.f5182h = i11 - Integer.MIN_VALUE;
            } else {
                kVar = new k(gVar2, cVar);
            }
        } else {
            kVar = new k(gVar2, cVar);
        }
        k kVar2 = kVar;
        Object objA = kVar2.f5180f;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = kVar2.f5182h;
        if (i12 != 0) {
            if (i12 == 1) {
                K9.a aVar6 = kVar2.f5176b;
                g gVar3 = kVar2.f5175a;
                p020ai.r.b(objA);
                aVar2 = aVar6;
                gVar2 = gVar3;
                obj = objA;
                i10 = 2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = kVar2.f5179e;
                bVar = kVar2.f5178d;
                anthemResponse = kVar2.f5177c;
                aVar3 = kVar2.f5176b;
                gVar = kVar2.f5175a;
                p020ai.r.b(objA);
            }
            eVar = (e) objA;
            if (bVar == null || fVar != null || eVar != null) {
                return new G9.a(bVar, fVar, eVar);
            }
            gVar.getClass();
            Results results2 = anthemResponse != null ? anthemResponse.getResults() : null;
            Objects.toString(aVar3);
            Objects.toString(results2);
            switch (a.f5162a[aVar3.ordinal()]) {
                case 1:
                    aVar4 = K6.a.ANTHEM_QUERY;
                    break;
                case 2:
                    aVar4 = K6.a.ANTHEM_QUICK_ACTION_ADD;
                    break;
                case 3:
                    aVar4 = K6.a.ANTHEM_QUICK_ACTION_REFRESH;
                    break;
                case 4:
                    aVar4 = K6.a.ANTHEM_QUICK_ACTION_REORDER;
                    break;
                case 5:
                    aVar4 = K6.a.ANTHEM_QUICK_ACTION_TITLE;
                    break;
                case 6:
                    aVar4 = K6.a.ANTHEM_INIT;
                    break;
                default:
                    throw new p020ai.n();
            }
            return new G9.a(new b(aVar4, ""), (f) null, 6);
        }
        p020ai.r.b(objA);
        kVar2.f5175a = gVar2;
        kVar2.f5176b = aVar;
        kVar2.f5182h = 1;
        char c11 = '\n';
        if (list != null) {
            List<K9.g> list3 = list;
            ArrayList arrayList3 = new ArrayList(p042bi.p.A(list3, 10));
            for (K9.g playlistEditItem : list3) {
                kotlin.jvm.internal.l.g(playlistEditItem, "playlistEditItem");
                String id2 = playlistEditItem.f10721e.getId();
                arrayList3.add(new AnthemTrack(id2 == null ? "" : id2, (String) null, playlistEditItem.f10717a, playlistEditItem.f10718b, 2, (C5263g) null));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (list2 != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                p298o8.h crdtRevision = (p298o8.h) it.next();
                kotlin.jvm.internal.l.g(crdtRevision, "crdtRevision");
                Iterable<p298o8.a> iterable = crdtRevision.f67094b;
                ArrayList arrayList5 = new ArrayList();
                for (p298o8.a op : iterable) {
                    if (op instanceof o8.a.b) {
                        o8.a.b op2 = (o8.a.b) op;
                        kotlin.jvm.internal.l.g(op2, "op");
                        Iterable<o8.a.d> iterable2 = op2.f67063a;
                        U10 = new ArrayList();
                        for (o8.a.d dVar : iterable2) {
                            String str7 = dVar.f67071c;
                            if (str7 == null) {
                                addOperationB = null;
                            } else {
                                Object obj2 = dVar.f67070b;
                                if (((K9.g) obj2) == null) {
                                    addOperationB = null;
                                } else {
                                    String str8 = dVar.f67072d;
                                    addOperationB = d.b(new p298o8.a.C0786a(dVar.f67069a, str7, obj2, str8 != null ? new o8.f.a(str8) : o8.f.c.f67086a, null));
                                }
                            }
                            if (addOperationB != null) {
                                U10.add(addOperationB);
                            }
                            c11 = '\n';
                        }
                        c10 = c11;
                    } else {
                        kotlin.jvm.internal.l.g(op, "op");
                        if (op instanceof p298o8.a.C0786a) {
                            updateOperation = d.b((p298o8.a.C0786a) op);
                        } else if (op instanceof o8.a.d) {
                            updateOperation = new RemoveOperation(((o8.a.d) op).f67069a, null, 0, 6, null);
                        } else {
                            if (op instanceof o8.a.c) {
                                o8.a.c cVar2 = (o8.a.c) op;
                                Pair pairC = d.c(cVar2.f67066c);
                                updateOperation = new MoveOperation(cVar2.f67064a, cVar2.f67065b, ((Number) pairC.component1()).intValue(), (String) pairC.component2());
                            } else if (op instanceof o8.a.e) {
                                Iterable iterable3 = ((o8.a.e) op).f67073a;
                                c10 = '\n';
                                ArrayList arrayList6 = new ArrayList(p042bi.p.A(iterable3, 10));
                                Iterator it2 = iterable3.iterator();
                                while (it2.hasNext()) {
                                    arrayList6.add(((o8.a.d) it2.next()).f67069a);
                                }
                                updateOperation = new RemoveAllOperation(arrayList6);
                            } else {
                                c10 = '\n';
                                if (!(op instanceof o8.a.f)) {
                                    throw new IllegalArgumentException("Unsupported Operation");
                                }
                                String str9 = (String) ((o8.a.f) op).f67074a.get("playlist_name_key");
                                updateOperation = str9 == null ? null : new UpdateOperation(str9, null, null, null, null, null, null, null, BR.isShowOffYourPlaylistMode, null);
                            }
                            U10 = p042bi.o.u(updateOperation);
                        }
                        c10 = '\n';
                        U10 = p042bi.o.u(updateOperation);
                    }
                    p042bi.s.D((Iterable) U10, arrayList5);
                    c11 = c10;
                }
                char c12 = c11;
                ArrayList arrayList7 = new ArrayList(arrayList5);
                Revision revision = arrayList7.isEmpty() ? null : new Revision(crdtRevision.f67093a, arrayList7, null, null, null, null, null, false, false, 508, null);
                if (revision != null) {
                    arrayList4.add(revision);
                }
                c11 = c12;
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        i10 = 2;
        Object objE = gVar2.f5161d.e(str3, aVar, str4, str5, arrayList, str, str2, arrayList2, str6, kVar2);
        if (objE != aVar5) {
            obj = objE;
            aVar2 = aVar;
        }
        return aVar5;
        AnthemResponse anthemResponse2 = (AnthemResponse) obj;
        if (anthemResponse2 != null && (results = anthemResponse2.getResults()) != null && (edit = results.getEdit()) != null && (rationale = edit.getRationale()) != null) {
            gVar2.f5160c.add(rationale);
        }
        gVar2.getClass();
        b bVarC = c(aVar2, anthemResponse2);
        f fVarB = b(anthemResponse2);
        kVar2.f5175a = gVar2;
        kVar2.f5176b = aVar2;
        kVar2.f5177c = anthemResponse2;
        kVar2.f5178d = bVarC;
        kVar2.f5179e = fVarB;
        kVar2.f5182h = i10;
        objA = gVar2.a(anthemResponse2, kVar2);
        if (objA != aVar5) {
            aVar3 = aVar2;
            anthemResponse = anthemResponse2;
            bVar = bVarC;
            gVar = gVar2;
            fVar = fVarB;
            eVar = (e) objA;
            if (bVar == null) {
            }
            return new G9.a(bVar, fVar, eVar);
        }
        return aVar5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable g(ArrayList arrayList, ArrayList arrayList2, p150gi.c cVar) throws Exception {
        l lVar;
        List list;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f5187e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f5187e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object objA = lVar.f5185c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f5187e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            ArrayList arrayList3 = new ArrayList();
            N6.f.a aVar2 = new N6.f.a();
            aVar2.f13181f = false;
            aVar2.b(N6.g.c.MediaTypeSong);
            aVar2.b(N6.g.c.MediaTypeMusicVideo);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Long lR = Gj.v.r((String) it.next());
                    if (lR != null) {
                        arrayList3.add(new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_STORE_ID, lR.longValue()));
                    }
                }
            }
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Long lR2 = Gj.v.r((String) it2.next());
                    if (lR2 != null) {
                        arrayList3.add(new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_SAGA_ID, lR2.longValue()));
                    }
                }
            }
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                throw new IllegalStateException(this.f5158a.concat(" : queryIds: MediaLibrary is null").toString());
            }
            p522zh.m<com.apple.android.medialibrary.results.l> mVarJ0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j0(arrayList3, new N6.f(aVar2));
            lVar.f5183a = this;
            lVar.f5184b = arrayList;
            lVar.f5187e = 1;
            objA = P0.a(mVarJ0, lVar);
            list = arrayList;
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = lVar.f5184b;
            this = lVar.f5183a;
            p020ai.r.b(objA);
            list = list2;
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        com.apple.android.medialibrary.results.l lVar2 = (com.apple.android.medialibrary.results.l) objA;
        String str = this.f5158a;
        lVar2.getItemCount();
        if (list != null) {
            new Integer(list.size());
        }
        lVar2.j();
        return lVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable h(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap, p150gi.c cVar) throws Exception {
        m mVar;
        HashSet hashSet;
        Object objG;
        Map map;
        List list;
        List list2;
        MediaEntity[] data;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f5195h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f5195h = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f5193f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f5195h;
        if (i11 == 0) {
            p020ai.r.b(obj);
            hashSet = new HashSet();
            mVar.f5188a = this;
            mVar.f5189b = arrayList;
            mVar.f5190c = arrayList2;
            mVar.f5191d = linkedHashMap;
            mVar.f5192e = hashSet;
            mVar.f5195h = 1;
            objG = g(arrayList, arrayList2, mVar);
            list2 = arrayList;
            list = arrayList2;
            map = linkedHashMap;
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HashSet hashSet2 = mVar.f5192e;
            Map map2 = mVar.f5191d;
            List list3 = mVar.f5190c;
            List list4 = mVar.f5189b;
            g gVar = mVar.f5188a;
            p020ai.r.b(obj);
            hashSet = hashSet2;
            this = gVar;
            objG = obj;
            list2 = list4;
            list = list3;
            map = map2;
        }
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objG;
        String str = this.f5158a;
        list2.size();
        list.size();
        lVar.getItemCount();
        if (lVar.getItemCount() > 0) {
            MediaApiResponse mediaApiResponseO = G.o(lVar, true, new MediaApiPage(0, lVar.getItemCount()));
            if (mediaApiResponseO != null && (data = mediaApiResponseO.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    String id2 = mediaEntity.getId();
                    if (id2 != null) {
                        map.put(id2, mediaEntity);
                        hashSet.add(id2);
                    }
                }
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final Object i(Revision revision, p150gi.c cVar) throws Exception {
        n nVar;
        ArrayList<AddOperation> arrayList;
        LinkedHashMap linkedHashMap;
        List list;
        ?? r10;
        List list2;
        g gVar;
        Revision revision2;
        Map map;
        List list3;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f5204j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f5204j = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object objA = nVar.f5202g;
        Serializable serializable = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = nVar.f5204j;
        if (i11 != 0) {
            if (i11 == 1) {
                LinkedHashMap linkedHashMap2 = nVar.f5201f;
                ArrayList arrayList2 = nVar.f5200e;
                List list4 = (List) nVar.f5199d;
                list = nVar.f5198c;
                Revision revision3 = nVar.f5197b;
                g gVar2 = nVar.f5196a;
                p020ai.r.b(objA);
                linkedHashMap = linkedHashMap2;
                r10 = gVar2;
                arrayList = arrayList2;
                revision = revision3;
                list2 = list4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) nVar.f5199d;
                list3 = nVar.f5198c;
                revision2 = nVar.f5197b;
                g gVar3 = nVar.f5196a;
                p020ai.r.b(objA);
                gVar = gVar3;
            }
            map.putAll((Map) objA);
            String str = gVar.f5158a;
            revision2.getId();
            list3.size();
            map.size();
            return map;
        }
        p020ai.r.b(objA);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList<Operation> operations = revision.getOperations();
        arrayList = new ArrayList();
        for (Object obj : operations) {
            if (obj instanceof AddOperation) {
                arrayList.add(obj);
            }
        }
        for (AddOperation addOperation : arrayList) {
            String catalogId = addOperation.getCatalogId();
            if (catalogId != null) {
                arrayList3.add(catalogId);
            }
            String cloudID = addOperation.getCloudID();
            if (cloudID != null) {
                arrayList4.add(cloudID);
            }
        }
        revision.getId();
        arrayList.size();
        linkedHashMap = new LinkedHashMap();
        nVar.f5196a = this;
        nVar.f5197b = revision;
        nVar.f5198c = arrayList3;
        nVar.f5199d = arrayList4;
        nVar.f5200e = arrayList;
        nVar.f5201f = linkedHashMap;
        nVar.f5204j = 1;
        Serializable serializableH = h(arrayList3, arrayList4, linkedHashMap, nVar);
        if (serializableH != serializable) {
            list = arrayList3;
            objA = serializableH;
            list2 = arrayList4;
            this = this;
        }
        return serializable;
        Set set = (Set) objA;
        Set set2 = set;
        List listR0 = v.r0(list, set2);
        List listR1 = v.r0(list2, set2);
        String str2 = r10.f5158a;
        revision.getId();
        arrayList.size();
        set.size();
        linkedHashMap.size();
        listR0.toString();
        listR1.toString();
        if (listR0.isEmpty()) {
            return linkedHashMap;
        }
        nVar.f5196a = r10;
        nVar.f5197b = revision;
        nVar.f5198c = arrayList;
        nVar.f5199d = linkedHashMap;
        nVar.f5200e = null;
        nVar.f5201f = null;
        nVar.f5204j = 2;
        objA = r10.f5161d.a(listR0, nVar);
        if (objA != serializable) {
            gVar = r10;
            revision2 = revision;
            map = linkedHashMap;
            list3 = arrayList;
            map.putAll((Map) objA);
            String str3 = gVar.f5158a;
            revision2.getId();
            list3.size();
            map.size();
            return map;
        }
        return serializable;
    }
}
